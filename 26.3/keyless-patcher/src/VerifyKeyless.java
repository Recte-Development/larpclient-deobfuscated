import java.net.*;
import java.nio.file.*;
import java.lang.reflect.*;

public final class VerifyKeyless {
    public static void main(String[] args) throws Exception {
        URL jar = Paths.get(args[0]).toUri().toURL();
        try (URLClassLoader cl = new URLClassLoader(new URL[]{jar}, ClassLoader.getSystemClassLoader().getParent())) {
            Class<?> v = Class.forName("com.larpclient.auth.v", true, cl);
            Method I = v.getMethod("I");
            Object r = I.invoke(null);
            System.out.println("v.I()=" + r);
            Method h = v.getMethod("h");
            System.out.println("v.h()=" + h.invoke(null));
            Method j = v.getMethod("j");
            System.out.println("v.j()=" + j.invoke(null));
            if (!Boolean.TRUE.equals(r)) throw new AssertionError("v.I() did not return true");
            if (!Boolean.FALSE.equals(h.invoke(null))) throw new AssertionError("v.h() did not return false");
            if (!"Keyless".equals(j.invoke(null))) throw new AssertionError("v.j() did not return Keyless");
            System.out.println("VERIFY_OK");
        }
    }
}
