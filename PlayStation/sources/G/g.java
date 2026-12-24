package G;

import p354x.M0;

/* JADX INFO: compiled from: ImmutableZoomState.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements M0 {
    public static M0 e(float f10, float f11, float f12, float f13) {
        return new b(f10, f11, f12, f13);
    }

    public static M0 f(M0 m10) {
        return new b(m10.c(), m10.a(), m10.b(), m10.d());
    }

    @Override // p354x.M0
    public abstract float a();

    @Override // p354x.M0
    public abstract float b();

    @Override // p354x.M0
    public abstract float c();

    @Override // p354x.M0
    public abstract float d();
}
