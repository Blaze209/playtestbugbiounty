package P;

import A.C0634p0;
import A.I;
import D.t;
import java.util.UUID;

/* JADX INFO: compiled from: VirtualCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends C0634p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6891c;

    r(I i10) {
        super(i10);
        this.f6890b = "virtual-" + i10.e() + "-" + UUID.randomUUID().toString();
    }

    @Override // A.C0634p0, p354x.InterfaceC3250o
    public int a() {
        return p(0);
    }

    @Override // A.C0634p0, A.I
    public String e() {
        return this.f6890b;
    }

    @Override // A.C0634p0, p354x.InterfaceC3250o
    public int p(int i10) {
        return t.v(super.p(i10) - this.f6891c);
    }

    void y(int i10) {
        this.f6891c = i10;
    }
}
