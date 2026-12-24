package O5;

import android.graphics.ColorSpace;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: EncodedImage.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements Closeable {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static boolean f6592G;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f6593A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f6594B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private J5.b f6595C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ColorSpace f6596D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f6597E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f6598F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final P4.a<O4.h> f6599q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final L4.n<FileInputStream> f6600u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private B5.c f6601v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6602w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6603x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6604y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6605z;

    public j(P4.a<O4.h> aVar) {
        this.f6601v = B5.c.f970d;
        this.f6602w = -1;
        this.f6603x = 0;
        this.f6604y = -1;
        this.f6605z = -1;
        this.f6593A = 1;
        this.f6594B = -1;
        L4.k.b(Boolean.valueOf(P4.a.L0(aVar)));
        this.f6599q = aVar.clone();
        this.f6600u = null;
    }

    private void B0() {
        B5.c cVarD = B5.e.d(b0());
        this.f6601v = cVarD;
        p262qc.n<Integer, Integer> nVarT1 = B5.b.b(cVarD) ? t1() : n1().b();
        if (cVarD == B5.b.JPEG && this.f6602w == -1) {
            if (nVarT1 != null) {
                int iB = Z5.f.b(b0());
                this.f6603x = iB;
                this.f6602w = Z5.f.a(iB);
                return;
            }
            return;
        }
        if (cVarD == B5.b.HEIF && this.f6602w == -1) {
            int iA = Z5.d.a(b0());
            this.f6603x = iA;
            this.f6602w = Z5.f.a(iA);
        } else if (this.f6602w == -1) {
            this.f6602w = 0;
        }
    }

    public static boolean T0(j jVar) {
        return jVar.f6602w >= 0 && jVar.f6604y >= 0 && jVar.f6605z >= 0;
    }

    public static boolean Y0(j jVar) {
        return jVar != null && jVar.V0();
    }

    public static j c(j jVar) {
        if (jVar != null) {
            return jVar.b();
        }
        return null;
    }

    private void d1() {
        if (this.f6604y < 0 || this.f6605z < 0) {
            b1();
        }
    }

    private Z5.e n1() throws Throwable {
        InputStream inputStreamB0;
        try {
            inputStreamB0 = b0();
            try {
                Z5.e eVarE = Z5.c.e(inputStreamB0);
                this.f6596D = eVarE.getColorSpace();
                p262qc.n<Integer, Integer> nVarB = eVarE.b();
                if (nVarB != null) {
                    this.f6604y = nVarB.a().intValue();
                    this.f6605z = nVarB.b().intValue();
                }
                if (inputStreamB0 != null) {
                    try {
                        inputStreamB0.close();
                    } catch (IOException unused) {
                    }
                }
                return eVarE;
            } catch (Throwable th) {
                th = th;
                if (inputStreamB0 != null) {
                    try {
                        inputStreamB0.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamB0 = null;
        }
    }

    public static void p(j jVar) {
        if (jVar != null) {
            jVar.close();
        }
    }

    private p262qc.n<Integer, Integer> t1() {
        InputStream inputStreamB0 = b0();
        if (inputStreamB0 == null) {
            return null;
        }
        p262qc.n<Integer, Integer> nVarF = Z5.i.f(inputStreamB0);
        if (nVarF != null) {
            this.f6604y = nVarF.a().intValue();
            this.f6605z = nVarF.b().intValue();
        }
        return nVarF;
    }

    public P4.a<O4.h> A() {
        return P4.a.b0(this.f6599q);
    }

    public J5.b D() {
        return this.f6595C;
    }

    public ColorSpace I() {
        d1();
        return this.f6596D;
    }

    public int I1() {
        d1();
        return this.f6603x;
    }

    public void J1(int i10) {
        this.f6605z = i10;
    }

    public void K1(B5.c cVar) {
        this.f6601v = cVar;
    }

    public boolean L0(int i10) {
        B5.c cVar = this.f6601v;
        if ((cVar != B5.b.JPEG && cVar != B5.b.DNG) || this.f6600u != null) {
            return true;
        }
        L4.k.g(this.f6599q);
        O4.h hVarM0 = this.f6599q.m0();
        if (i10 < 2) {
            return false;
        }
        return hVarM0.i(i10 + (-2)) == -1 && hVarM0.i(i10 - 1) == -39;
    }

    public void L1(int i10) {
        this.f6602w = i10;
    }

    public void M1(int i10) {
        this.f6593A = i10;
    }

    public void N1(String str) {
        this.f6597E = str;
    }

    public void O1(int i10) {
        this.f6604y = i10;
    }

    public String S(int i10) {
        P4.a<O4.h> aVarA = A();
        if (aVarA == null) {
            return "";
        }
        int iMin = Math.min(j0(), i10);
        byte[] bArr = new byte[iMin];
        try {
            O4.h hVarM0 = aVarA.m0();
            if (hVarM0 == null) {
                aVarA.close();
                return "";
            }
            hVarM0.k(0, bArr, 0, iMin);
            aVarA.close();
            StringBuilder sb2 = new StringBuilder(iMin * 2);
            for (int i11 = 0; i11 < iMin; i11++) {
                sb2.append(String.format("%02X", Byte.valueOf(bArr[i11])));
            }
            return sb2.toString();
        } catch (Throwable th) {
            aVarA.close();
            throw th;
        }
    }

    public B5.c T() {
        d1();
        return this.f6601v;
    }

    public synchronized boolean V0() {
        return P4.a.L0(this.f6599q) || this.f6600u != null;
    }

    public int Z() {
        d1();
        return this.f6602w;
    }

    public j b() {
        j jVar;
        L4.n<FileInputStream> nVar = this.f6600u;
        if (nVar != null) {
            jVar = new j(nVar, this.f6594B);
        } else {
            P4.a aVarB0 = P4.a.b0(this.f6599q);
            if (aVarB0 == null) {
                jVar = null;
            } else {
                try {
                    jVar = new j((P4.a<O4.h>) aVarB0);
                } catch (Throwable th) {
                    P4.a.i0(aVarB0);
                    throw th;
                }
            }
            P4.a.i0(aVarB0);
        }
        if (jVar != null) {
            jVar.t(this);
        }
        return jVar;
    }

    public InputStream b0() {
        L4.n<FileInputStream> nVar = this.f6600u;
        if (nVar != null) {
            return nVar.get();
        }
        P4.a aVarB0 = P4.a.b0(this.f6599q);
        if (aVarB0 == null) {
            return null;
        }
        try {
            return new O4.j((O4.h) aVarB0.m0());
        } finally {
            P4.a.i0(aVarB0);
        }
    }

    public void b1() {
        if (!f6592G) {
            B0();
        } else {
            if (this.f6598F) {
                return;
            }
            B0();
            this.f6598F = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        P4.a.i0(this.f6599q);
    }

    public InputStream e0() {
        return (InputStream) L4.k.g(b0());
    }

    public int getHeight() {
        d1();
        return this.f6605z;
    }

    public int getWidth() {
        d1();
        return this.f6604y;
    }

    public int i0() {
        return this.f6593A;
    }

    public int j0() {
        P4.a<O4.h> aVar = this.f6599q;
        return (aVar == null || aVar.m0() == null) ? this.f6594B : this.f6599q.m0().size();
    }

    public String m0() {
        return this.f6597E;
    }

    public void t(j jVar) {
        this.f6601v = jVar.T();
        this.f6604y = jVar.getWidth();
        this.f6605z = jVar.getHeight();
        this.f6602w = jVar.Z();
        this.f6603x = jVar.I1();
        this.f6593A = jVar.i0();
        this.f6594B = jVar.j0();
        this.f6595C = jVar.D();
        this.f6596D = jVar.I();
        this.f6598F = jVar.v0();
    }

    public void u1(J5.b bVar) {
        this.f6595C = bVar;
    }

    protected boolean v0() {
        return this.f6598F;
    }

    public void w1(int i10) {
        this.f6603x = i10;
    }

    public j(L4.n<FileInputStream> nVar) {
        this.f6601v = B5.c.f970d;
        this.f6602w = -1;
        this.f6603x = 0;
        this.f6604y = -1;
        this.f6605z = -1;
        this.f6593A = 1;
        this.f6594B = -1;
        L4.k.g(nVar);
        this.f6599q = null;
        this.f6600u = nVar;
    }

    public j(L4.n<FileInputStream> nVar, int i10) {
        this(nVar);
        this.f6594B = i10;
    }
}
