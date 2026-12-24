package G;

import A.InterfaceC0652z;
import A.i1;
import android.graphics.Matrix;
import p354x.Z;

/* JADX INFO: compiled from: CameraCaptureResultImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0652z f2627a;

    public c(InterfaceC0652z interfaceC0652z) {
        this.f2627a = interfaceC0652z;
    }

    @Override // p354x.Z
    public int a() {
        return 0;
    }

    @Override // p354x.Z
    public long b() {
        return this.f2627a.b();
    }

    @Override // p354x.Z
    public i1 c() {
        return this.f2627a.c();
    }

    @Override // p354x.Z
    public void d(D.i.b bVar) {
        this.f2627a.d(bVar);
    }

    @Override // p354x.Z
    public Matrix e() {
        return new Matrix();
    }

    public InterfaceC0652z f() {
        return this.f2627a;
    }
}
