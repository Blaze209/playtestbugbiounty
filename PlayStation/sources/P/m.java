package P;

import A.EnumC0638s;
import A.EnumC0640t;
import A.EnumC0642u;
import A.EnumC0644v;
import A.EnumC0646w;
import A.EnumC0648x;
import A.EnumC0650y;
import A.InterfaceC0652z;
import A.i1;

/* JADX INFO: compiled from: VirtualCameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements InterfaceC0652z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0652z f6882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i1 f6883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6884c;

    public m(i1 i1Var, InterfaceC0652z interfaceC0652z) {
        this(interfaceC0652z, i1Var, -1L);
    }

    @Override // A.InterfaceC0652z
    public long b() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        if (interfaceC0652z != null) {
            return interfaceC0652z.b();
        }
        long j10 = this.f6884c;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // A.InterfaceC0652z
    public i1 c() {
        return this.f6883b;
    }

    @Override // A.InterfaceC0652z
    public EnumC0648x e() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        return interfaceC0652z != null ? interfaceC0652z.e() : EnumC0648x.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0650y f() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        return interfaceC0652z != null ? interfaceC0652z.f() : EnumC0650y.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0646w g() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        return interfaceC0652z != null ? interfaceC0652z.g() : EnumC0646w.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0642u h() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        return interfaceC0652z != null ? interfaceC0652z.h() : EnumC0642u.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0640t i() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        return interfaceC0652z != null ? interfaceC0652z.i() : EnumC0640t.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0638s k() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        return interfaceC0652z != null ? interfaceC0652z.k() : EnumC0638s.UNKNOWN;
    }

    @Override // A.InterfaceC0652z
    public EnumC0644v l() {
        InterfaceC0652z interfaceC0652z = this.f6882a;
        return interfaceC0652z != null ? interfaceC0652z.l() : EnumC0644v.UNKNOWN;
    }

    public m(i1 i1Var, long j10) {
        this(null, i1Var, j10);
    }

    private m(InterfaceC0652z interfaceC0652z, i1 i1Var, long j10) {
        this.f6882a = interfaceC0652z;
        this.f6883b = i1Var;
        this.f6884c = j10;
    }
}
