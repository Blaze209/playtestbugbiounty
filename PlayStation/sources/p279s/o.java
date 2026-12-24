package p279s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import p340w0.f;

/* JADX INFO: compiled from: OutputConfigurationCompatApi33Impl.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends n {
    o(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    static o m(OutputConfiguration outputConfiguration) {
        return new o(outputConfiguration);
    }

    @Override // p279s.l, p279s.p, s.k.a
    public /* bridge */ /* synthetic */ Surface a() {
        return super.a();
    }

    @Override // p279s.p, s.k.a
    public void b(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) i()).setStreamUseCase(j10);
    }

    @Override // p279s.m, p279s.p, s.k.a
    public /* bridge */ /* synthetic */ void c(Surface surface) {
        super.c(surface);
    }

    @Override // p279s.n, p279s.m, p279s.p, s.k.a
    public void d(long j10) {
        ((OutputConfiguration) i()).setDynamicRangeProfile(j10);
    }

    @Override // p279s.n, p279s.m, p279s.p, s.k.a
    public /* bridge */ /* synthetic */ String e() {
        return super.e();
    }

    @Override // p279s.p
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p279s.m, p279s.p, s.k.a
    public /* bridge */ /* synthetic */ void f() {
        super.f();
    }

    @Override // p279s.n, p279s.m, p279s.p, s.k.a
    public /* bridge */ /* synthetic */ void g(String str) {
        super.g(str);
    }

    @Override // p279s.p, s.k.a
    public void h(int i10) {
        ((OutputConfiguration) i()).setMirrorMode(i10);
    }

    @Override // p279s.p
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // p279s.n, p279s.m, p279s.l, p279s.p, s.k.a
    public Object i() {
        f.a(this.f45905a instanceof OutputConfiguration);
        return this.f45905a;
    }

    o(Object obj) {
        super(obj);
    }
}
