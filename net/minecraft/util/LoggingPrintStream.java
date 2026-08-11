package net.minecraft.util;

import java.io.OutputStream;
import java.io.PrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggingPrintStream extends PrintStream {
    private static final Logger LOGGER = LogManager.getLogger();
    private final String domain;

    public LoggingPrintStream(String par0, OutputStream par1) {
        super(par1);
        this.domain = par0;
    }

    @Override
    public void println(String par0) {
        this.logString(par0);
    }

    @Override
    public void println(Object par0) {
        this.logString(String.valueOf(par0));
    }

    private void logString(String par0) {
        StackTraceElement[] var2 = Thread.currentThread().getStackTrace();
        StackTraceElement var3 = var2[Math.min(3, var2.length)];
        LOGGER.info("[{}]@.({}:{}): {}", new Object[]{this.domain, var3.getFileName(), var3.getLineNumber(), par0});
    }
}
