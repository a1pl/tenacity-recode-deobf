import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Sink for recovered plaintext. Lives on the bootstrap classpath so the
 * instrumented decryptor stubs can call into it from any classloader.
 *
 * Touches only java.* so it is safe to load from bootstrap.
 */
public final class SkidLogger {

    private SkidLogger() {}

    private static BufferedWriter writer;
    private static boolean stacks;
    private static final Set<String> DEDUPE = ConcurrentHashMap.newKeySet();
    private static final AtomicLong COUNT = new AtomicLong();
    private static final Object LOCK = new Object();

    public static void init(String out, boolean withStacks) {
        stacks = withStacks;
        try {
            writer = new BufferedWriter(new FileWriter(out, false));
            writer.write("# Skidfuscator recovered strings\n");
            writer.write("# format: [key] owner.method -> \"plaintext\"\n\n");
        } catch (IOException e) {
            System.err.println("[skid] cannot open output: " + e);
        }
    }

    /**
     * Called from instrumented bytecode on each decryptor return.
     * Must never throw - an exception here would propagate into the sample.
     */
    public static void record(String plaintext, String owner, String method, int key) {
        try {
            if (plaintext == null) return;
            String dedupeKey = owner + '#' + key + '#' + plaintext;
            if (!DEDUPE.add(dedupeKey)) return;

            StringBuilder sb = new StringBuilder(plaintext.length() + 96);
            sb.append('[').append(key).append("] ")
              .append(owner.replace('/', '.')).append('.').append(method)
              .append(" -> \"").append(escape(plaintext)).append('"');

            if (stacks) {
                StackTraceElement[] st = new Throwable().getStackTrace();
                // frame 0 is this method, frame 1 is the decryptor stub itself.
                for (int i = 2; i < Math.min(st.length, 6); i++) {
                    sb.append("\n      at ").append(st[i]);
                }
            }
            sb.append('\n');

            synchronized (LOCK) {
                if (writer != null) {
                    writer.write(sb.toString());
                    if (COUNT.incrementAndGet() % 64 == 0) writer.flush();
                }
            }
        } catch (Throwable ignored) {
            // Swallow: instrumentation must stay invisible to the sample.
        }
    }

    public static void note(String msg) {
        System.err.println("[skid] " + msg);
    }

    public static void flush() {
        synchronized (LOCK) {
            try {
                if (writer != null) {
                    writer.write("\n# total unique strings: " + COUNT.get() + "\n");
                    writer.flush();
                    writer.close();
                    writer = null;
                }
            } catch (IOException ignored) {
            }
        }
        System.err.println("[skid] recovered " + COUNT.get() + " unique strings");
    }

    private static String escape(String s) {
        StringBuilder sb = new StringBuilder(s.length() + 16);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20 || c == 0x7f) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        return sb.toString();
    }
}
