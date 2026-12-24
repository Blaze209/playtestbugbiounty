package p354x;

import android.util.Rational;
import p340w0.f;

/* JADX INFO: compiled from: ViewPort.java */
/* JADX INFO: loaded from: classes.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rational f48511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48513d;

    /* JADX INFO: compiled from: ViewPort.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rational f48515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f48516c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f48514a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f48517d = 0;

        public a(Rational rational, int i10) {
            this.f48515b = rational;
            this.f48516c = i10;
        }

        public L0 a() {
            f.h(this.f48515b, "The crop aspect ratio must be set.");
            return new L0(this.f48514a, this.f48515b, this.f48516c, this.f48517d);
        }

        public a b(int i10) {
            this.f48517d = i10;
            return this;
        }

        public a c(int i10) {
            this.f48514a = i10;
            return this;
        }
    }

    L0(int i10, Rational rational, int i11, int i12) {
        this.f48510a = i10;
        this.f48511b = rational;
        this.f48512c = i11;
        this.f48513d = i12;
    }

    public Rational a() {
        return this.f48511b;
    }

    public int b() {
        return this.f48513d;
    }

    public int c() {
        return this.f48512c;
    }

    public int d() {
        return this.f48510a;
    }
}
