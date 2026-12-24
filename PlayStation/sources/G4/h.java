package G4;

import L4.n;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: DynamicDefaultDiskStorage.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class<?> f3190f = h.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<File> f3192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F4.a f3194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile a f3195e = new a(null, null);

    /* JADX INFO: compiled from: DynamicDefaultDiskStorage.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f3196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final File f3197b;

        a(File file, f fVar) {
            this.f3196a = fVar;
            this.f3197b = file;
        }
    }

    public h(int i10, n<File> nVar, String str, F4.a aVar) {
        this.f3191a = i10;
        this.f3194d = aVar;
        this.f3192b = nVar;
        this.f3193c = str;
    }

    private void j() throws K4.c.a {
        File file = new File(this.f3192b.get(), this.f3193c);
        i(file);
        this.f3195e = new a(file, new G4.a(file, this.f3191a, this.f3194d));
    }

    private boolean m() {
        File file;
        a aVar = this.f3195e;
        return aVar.f3196a == null || (file = aVar.f3197b) == null || !file.exists();
    }

    @Override // G4.f
    public void a() {
        l().a();
    }

    @Override // G4.f
    public void b() {
        try {
            l().b();
        } catch (IOException e10) {
            M4.a.j(f3190f, "purgeUnexpectedResources", e10);
        }
    }

    @Override // G4.f
    public f.b c(String str, Object obj) {
        return l().c(str, obj);
    }

    @Override // G4.f
    public boolean d(String str, Object obj) {
        return l().d(str, obj);
    }

    @Override // G4.f
    public long e(f.a aVar) {
        return l().e(aVar);
    }

    @Override // G4.f
    public boolean f(String str, Object obj) {
        return l().f(str, obj);
    }

    @Override // G4.f
    public E4.a g(String str, Object obj) {
        return l().g(str, obj);
    }

    @Override // G4.f
    public Collection<f.a> h() {
        return l().h();
    }

    void i(File file) throws K4.c.a {
        try {
            K4.c.a(file);
            M4.a.a(f3190f, "Created cache directory %s", file.getAbsolutePath());
        } catch (K4.c.a e10) {
            this.f3194d.a(F4.a.EnumC0035a.WRITE_CREATE_DIR, f3190f, "createRootDirectoryIfNecessary", e10);
            throw e10;
        }
    }

    @Override // G4.f
    public boolean isExternal() {
        try {
            return l().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    void k() {
        if (this.f3195e.f3196a == null || this.f3195e.f3197b == null) {
            return;
        }
        K4.a.b(this.f3195e.f3197b);
    }

    synchronized f l() {
        try {
            if (m()) {
                k();
                j();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (f) L4.k.g(this.f3195e.f3196a);
    }

    @Override // G4.f
    public long remove(String str) {
        return l().remove(str);
    }
}
