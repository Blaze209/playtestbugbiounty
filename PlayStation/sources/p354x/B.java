package p354x;

import p340w0.c;

/* JADX INFO: compiled from: CompositionSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B f48420d = new b().b(1.0f).c(0.0f, 0.0f).d(1.0f, 1.0f).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f48421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<Float, Float> f48422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c<Float, Float> f48423c;

    /* JADX INFO: compiled from: CompositionSettings.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f48424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c<Float, Float> f48425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c<Float, Float> f48426c;

        public b() {
            Float fValueOf = Float.valueOf(1.0f);
            this.f48424a = 1.0f;
            Float fValueOf2 = Float.valueOf(0.0f);
            this.f48425b = c.a(fValueOf2, fValueOf2);
            this.f48426c = c.a(fValueOf, fValueOf);
        }

        public B a() {
            return new B(this.f48424a, this.f48425b, this.f48426c);
        }

        public b b(float f10) {
            this.f48424a = f10;
            return this;
        }

        public b c(float f10, float f11) {
            this.f48425b = c.a(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }

        public b d(float f10, float f11) {
            this.f48426c = c.a(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }
    }

    public float a() {
        return this.f48421a;
    }

    public c<Float, Float> b() {
        return this.f48422b;
    }

    public c<Float, Float> c() {
        return this.f48423c;
    }

    private B(float f10, c<Float, Float> cVar, c<Float, Float> cVar2) {
        this.f48421a = f10;
        this.f48422b = cVar;
        this.f48423c = cVar2;
    }
}
