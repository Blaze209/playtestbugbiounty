package K4;

import L4.k;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: compiled from: FileUtils.java */
    public static class a extends IOException {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str);
            initCause(th);
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    public static class b extends IOException {
        public b(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: K4.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileUtils.java */
    public static class C0064c extends FileNotFoundException {
        public C0064c(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    public static class d extends IOException {
        public d(String str, Throwable th) {
            super(str);
            initCause(th);
        }
    }

    public static void a(File file) throws a {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                throw new a(file.getAbsolutePath(), new b(file.getAbsolutePath()));
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new a(file.getAbsolutePath());
        }
    }

    public static void b(File file, File file2) throws d {
        Throwable bVar;
        k.g(file);
        k.g(file2);
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        if (file2.exists()) {
            bVar = new b(file2.getAbsolutePath());
        } else if (file.getParentFile().exists()) {
            bVar = !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null;
        } else {
            bVar = new C0064c(file.getAbsolutePath());
        }
        throw new d("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath(), bVar);
    }
}
