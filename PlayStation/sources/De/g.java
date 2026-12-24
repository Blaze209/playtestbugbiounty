package De;

import java.io.PrintStream;
import java.util.logging.Level;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes3.dex */
public interface g {

    /* JADX INFO: compiled from: Logger.java */
    public static class a {
        public static g a() {
            return Ee.a.a() ? Ee.a.b().f2104a : new b();
        }
    }

    /* JADX INFO: compiled from: Logger.java */
    public static class b implements g {
        @Override // De.g
        public void a(Level level, String str) {
            System.out.println("[" + level + "] " + str);
        }

        @Override // De.g
        public void b(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(printStream);
        }
    }

    void a(Level level, String str);

    void b(Level level, String str, Throwable th);
}
