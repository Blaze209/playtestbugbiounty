package I1;

import G1.InterfaceC0716q;
import G1.J;
import G1.K;
import G1.O;
import java.util.Arrays;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: ChunkReader.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f3613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f3623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f3624l;

    public e(int i10, int i11, long j10, int i12, O o10) {
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        C1774a.a(z10);
        this.f3616d = j10;
        this.f3617e = i12;
        this.f3613a = o10;
        this.f3614b = d(i10, i11 == 2 ? 1667497984 : 1651965952);
        this.f3615c = i11 == 2 ? d(i10, 1650720768) : -1;
        this.f3623k = new long[512];
        this.f3624l = new int[512];
    }

    private static int d(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private long e(int i10) {
        return (this.f3616d * ((long) i10)) / ((long) this.f3617e);
    }

    private K h(int i10) {
        return new K(((long) this.f3624l[i10]) * g(), this.f3623k[i10]);
    }

    public void a() {
        this.f3620h++;
    }

    public void b(long j10) {
        if (this.f3622j == this.f3624l.length) {
            long[] jArr = this.f3623k;
            this.f3623k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f3624l;
            this.f3624l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f3623k;
        int i10 = this.f3622j;
        jArr2[i10] = j10;
        this.f3624l[i10] = this.f3621i;
        this.f3622j = i10 + 1;
    }

    public void c() {
        this.f3623k = Arrays.copyOf(this.f3623k, this.f3622j);
        this.f3624l = Arrays.copyOf(this.f3624l, this.f3622j);
    }

    public long f() {
        return e(this.f3620h);
    }

    public long g() {
        return e(1);
    }

    public J.a i(long j10) {
        int iG = (int) (j10 / g());
        int iJ = S.j(this.f3624l, iG, true, true);
        if (this.f3624l[iJ] == iG) {
            return new J.a(h(iJ));
        }
        K kH = h(iJ);
        int i10 = iJ + 1;
        return i10 < this.f3623k.length ? new J.a(kH, h(i10)) : new J.a(kH);
    }

    public boolean j(int i10) {
        return this.f3614b == i10 || this.f3615c == i10;
    }

    public void k() {
        this.f3621i++;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f3624l, this.f3620h) >= 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean m(InterfaceC0716q interfaceC0716q) {
        int i10 = this.f3619g;
        int iD = i10 - this.f3613a.d(interfaceC0716q, i10, false);
        this.f3619g = iD;
        boolean z10 = iD == 0;
        if (z10) {
            if (this.f3618f > 0) {
                this.f3613a.a(f(), l() ? 1 : 0, this.f3618f, 0, null);
            }
            a();
        }
        return z10;
    }

    public void n(int i10) {
        this.f3618f = i10;
        this.f3619g = i10;
    }

    public void o(long j10) {
        if (this.f3622j == 0) {
            this.f3620h = 0;
        } else {
            this.f3620h = this.f3624l[S.k(this.f3623k, j10, true, true)];
        }
    }
}
