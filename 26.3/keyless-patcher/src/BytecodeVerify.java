import org.objectweb.asm.*;
import org.objectweb.asm.util.*;
import java.io.*;
import java.util.jar.*;
import java.util.zip.*;
import java.nio.file.*;

public final class BytecodeVerify {
    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        String[] targets = { "com/larpclient/auth/v.class",
                             "com/larpclient/auth/ThinBootstrap.class",
                             "com/larpclient/loader/u6$x.class" };
        try (var jf = new JarFile(jar.toFile())) {
            for (String t : targets) {
                JarEntry e = jf.getJarEntry(t);
                byte[] b = jf.getInputStream(e).readAllBytes();
                ClassReader cr = new ClassReader(b);
                StringWriter sw = new StringWriter();
                CheckClassAdapter.verify(cr, false, new PrintWriter(sw));
                String out = sw.toString();
                if (out.isEmpty()) System.out.println(t + ": OK");
                else { System.out.println(t + ": FAIL\n" + out); System.exit(1); }
            }
        }
    }
}
