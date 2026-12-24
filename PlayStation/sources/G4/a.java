package G4;

import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DefaultDiskStorage.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements G4.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class<?> f3117f = a.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f3118g = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f3119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f3121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F4.a f3122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S4.a f3123e;

    /* JADX INFO: renamed from: G4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private class C0045a implements K4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<G4.f.a> f3124a;

        @Override // K4.b
        public void a(File file) {
            c cVarU = a.this.u(file);
            if (cVarU == null || cVarU.f3130a != ".cnt") {
                return;
            }
            this.f3124a.add(new b(cVarU.f3131b, file));
        }

        public List<G4.f.a> d() {
            return Collections.unmodifiableList(this.f3124a);
        }

        private C0045a() {
            this.f3124a = new ArrayList();
        }

        @Override // K4.b
        public void b(File file) {
        }

        @Override // K4.b
        public void c(File file) {
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    static class b implements G4.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final E4.b f3127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f3128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f3129d;

        @Override // G4.f.a
        public long a() {
            if (this.f3128c < 0) {
                this.f3128c = this.f3127b.size();
            }
            return this.f3128c;
        }

        @Override // G4.f.a
        public long b() {
            if (this.f3129d < 0) {
                this.f3129d = this.f3127b.getFile().lastModified();
            }
            return this.f3129d;
        }

        public E4.b c() {
            return this.f3127b;
        }

        @Override // G4.f.a
        public String getId() {
            return this.f3126a;
        }

        private b(String str, File file) {
            L4.k.g(file);
            this.f3126a = (String) L4.k.g(str);
            this.f3127b = E4.b.b(file);
            this.f3128c = -1L;
            this.f3129d = -1L;
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3131b;

        public static c b(File file) {
            String strS;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf <= 0 || (strS = a.s(name.substring(iLastIndexOf))) == null) {
                return null;
            }
            String strSubstring = name.substring(0, iLastIndexOf);
            if (strS.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return null;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            return new c(strS, strSubstring);
        }

        public File a(File file) {
            return File.createTempFile(this.f3131b + ".", ".tmp", file);
        }

        public String c(String str) {
            return str + File.separator + this.f3131b + this.f3130a;
        }

        public String toString() {
            return this.f3130a + "(" + this.f3131b + ")";
        }

        private c(String str, String str2) {
            this.f3130a = str;
            this.f3131b = str2;
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private static class d extends IOException {
        public d(long j10, long j11) {
            super("File was not written completely. Expected: " + j10 + ", found: " + j11);
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    class e implements G4.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final File f3133b;

        public e(String str, File file) {
            this.f3132a = str;
            this.f3133b = file;
        }

        public E4.a a(Object obj, long j10) throws K4.c.d {
            F4.a.EnumC0035a enumC0035a;
            File fileQ = a.this.q(this.f3132a);
            try {
                K4.c.b(this.f3133b, fileQ);
                if (fileQ.exists()) {
                    fileQ.setLastModified(j10);
                }
                return E4.b.b(fileQ);
            } catch (K4.c.d e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    enumC0035a = F4.a.EnumC0035a.WRITE_RENAME_FILE_OTHER;
                } else if (cause instanceof K4.c.C0064c) {
                    enumC0035a = F4.a.EnumC0035a.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND;
                } else {
                    enumC0035a = cause instanceof FileNotFoundException ? F4.a.EnumC0035a.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND : F4.a.EnumC0035a.WRITE_RENAME_FILE_OTHER;
                }
                a.this.f3122d.a(enumC0035a, a.f3117f, "commit", e10);
                throw e10;
            }
        }

        @Override // G4.f.b
        public boolean g() {
            return !this.f3133b.exists() || this.f3133b.delete();
        }

        @Override // G4.f.b
        public E4.a h(Object obj) {
            return a(obj, a.this.f3123e.now());
        }

        @Override // G4.f.b
        public void i(F4.j jVar, Object obj) throws IOException {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f3133b);
                try {
                    L4.c cVar = new L4.c(fileOutputStream);
                    jVar.a(cVar);
                    cVar.flush();
                    long jB = cVar.b();
                    fileOutputStream.close();
                    if (this.f3133b.length() != jB) {
                        throw new d(jB, this.f3133b.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                a.this.f3122d.a(F4.a.EnumC0035a.WRITE_UPDATE_FILE_NOT_FOUND, a.f3117f, "updateResource", e10);
                throw e10;
            }
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private class f implements K4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3135a;

        private boolean d(File file) {
            c cVarU = a.this.u(file);
            if (cVarU == null) {
                return false;
            }
            String str = cVarU.f3130a;
            if (str == ".tmp") {
                return e(file);
            }
            L4.k.i(str == ".cnt");
            return true;
        }

        private boolean e(File file) {
            return file.lastModified() > a.this.f3123e.now() - a.f3118g;
        }

        @Override // K4.b
        public void a(File file) {
            if (this.f3135a && d(file)) {
                return;
            }
            file.delete();
        }

        @Override // K4.b
        public void b(File file) {
            if (this.f3135a || !file.equals(a.this.f3121c)) {
                return;
            }
            this.f3135a = true;
        }

        @Override // K4.b
        public void c(File file) {
            if (!a.this.f3119a.equals(file) && !this.f3135a) {
                file.delete();
            }
            if (this.f3135a && file.equals(a.this.f3121c)) {
                this.f3135a = false;
            }
        }

        private f() {
        }
    }

    public a(File file, int i10, F4.a aVar) {
        L4.k.g(file);
        this.f3119a = file;
        this.f3120b = y(file, aVar);
        this.f3121c = new File(file, x(i10));
        this.f3122d = aVar;
        B();
        this.f3123e = S4.d.a();
    }

    private boolean A(String str, boolean z10) {
        File fileQ = q(str);
        boolean zExists = fileQ.exists();
        if (z10 && zExists) {
            fileQ.setLastModified(this.f3123e.now());
        }
        return zExists;
    }

    private void B() {
        if (this.f3119a.exists()) {
            if (this.f3121c.exists()) {
                return;
            } else {
                K4.a.b(this.f3119a);
            }
        }
        try {
            K4.c.a(this.f3121c);
        } catch (K4.c.a unused) {
            this.f3122d.a(F4.a.EnumC0035a.WRITE_CREATE_DIR, f3117f, "version directory could not be created: " + this.f3121c, null);
        }
    }

    private long p(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(String str) {
        if (".cnt".equals(str)) {
            return ".cnt";
        }
        if (".tmp".equals(str)) {
            return ".tmp";
        }
        return null;
    }

    private String t(String str) {
        c cVar = new c(".cnt", str);
        return cVar.c(w(cVar.f3131b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c u(File file) {
        c cVarB = c.b(file);
        if (cVarB != null && v(cVarB.f3131b).equals(file.getParentFile())) {
            return cVarB;
        }
        return null;
    }

    private File v(String str) {
        return new File(w(str));
    }

    private String w(String str) {
        return this.f3121c + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    static String x(int i10) {
        return String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i10));
    }

    private static boolean y(File file, F4.a aVar) {
        String canonicalPath;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return false;
            }
            String string = externalStorageDirectory.toString();
            try {
                canonicalPath = file.getCanonicalPath();
                try {
                    return canonicalPath.contains(string);
                } catch (IOException e10) {
                    e = e10;
                    aVar.a(F4.a.EnumC0035a.OTHER, f3117f, "failed to read folder to check if external: " + canonicalPath, e);
                    return false;
                }
            } catch (IOException e11) {
                e = e11;
                canonicalPath = null;
            }
        } catch (Exception e12) {
            aVar.a(F4.a.EnumC0035a.OTHER, f3117f, "failed to get the external storage directory!", e12);
            return false;
        }
    }

    private void z(File file, String str) throws K4.c.a {
        try {
            K4.c.a(file);
        } catch (K4.c.a e10) {
            this.f3122d.a(F4.a.EnumC0035a.WRITE_CREATE_DIR, f3117f, str, e10);
            throw e10;
        }
    }

    @Override // G4.f
    public void a() {
        K4.a.a(this.f3119a);
    }

    @Override // G4.f
    public void b() {
        K4.a.c(this.f3119a, new f());
    }

    @Override // G4.f
    public G4.f.b c(String str, Object obj) throws IOException {
        c cVar = new c(".tmp", str);
        File fileV = v(cVar.f3131b);
        if (!fileV.exists()) {
            z(fileV, "insert");
        }
        try {
            return new e(str, cVar.a(fileV));
        } catch (IOException e10) {
            this.f3122d.a(F4.a.EnumC0035a.WRITE_CREATE_TEMPFILE, f3117f, "insert", e10);
            throw e10;
        }
    }

    @Override // G4.f
    public boolean d(String str, Object obj) {
        return A(str, true);
    }

    @Override // G4.f
    public long e(G4.f.a aVar) {
        return p(((b) aVar).c().getFile());
    }

    @Override // G4.f
    public boolean f(String str, Object obj) {
        return A(str, false);
    }

    @Override // G4.f
    public E4.a g(String str, Object obj) {
        File fileQ = q(str);
        if (!fileQ.exists()) {
            return null;
        }
        fileQ.setLastModified(this.f3123e.now());
        return E4.b.c(fileQ);
    }

    @Override // G4.f
    public boolean isExternal() {
        return this.f3120b;
    }

    File q(String str) {
        return new File(t(str));
    }

    @Override // G4.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List<G4.f.a> h() {
        C0045a c0045a = new C0045a();
        K4.a.c(this.f3121c, c0045a);
        return c0045a.d();
    }

    @Override // G4.f
    public long remove(String str) {
        return p(q(str));
    }
}
