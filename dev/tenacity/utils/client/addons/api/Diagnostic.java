package dev.tenacity.utils.client.addons.api;


import javax.tools.DiagnosticListener;
import javax.tools.JavaFileObject;
import java.util.Locale;

public class Diagnostic implements DiagnosticListener<JavaFileObject> {

    @Override
    public void report(final javax.tools.Diagnostic<? extends JavaFileObject> diagnostic) {
        final String message = diagnostic.getMessage(null);

        if (diagnostic.getSource() != null) {
            DebugUtil.log("§cError loading script §b" + ((ClassObject) diagnostic.getSource()).name);
        }

        final JavaFileObject javaFileObject = diagnostic.getSource();
        if (javaFileObject != null) {
            int indentIndex = message.indexOf("\n");
            String error = diagnostic.getMessage(Locale.getDefault());
            DebugUtil.log(" §7err: §c" + (indentIndex == -1 ? error : error.substring(0, indentIndex)));
            DebugUtil.log(" §7line: §c" + (diagnostic.getLineNumber() - ((ClassObject) diagnostic.getSource()).extraLines));

            String sourceContent = ((ClassObject) diagnostic.getSource()).getCharContent(true).toString();
            int startPos = (int) diagnostic.getStartPosition();
            int endPos = (int) diagnostic.getEndPosition();
            int srcIndentIndex = sourceContent.indexOf("\n", startPos);

            if (srcIndentIndex != -1) {
                DebugUtil.log(" §7src: §c" + sourceContent.substring(startPos, srcIndentIndex));
            } else {
                DebugUtil.log(" §7src: §c" + sourceContent.substring(startPos, endPos));
            }
        }
    }
}
