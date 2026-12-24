package androidx.media3.session;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: compiled from: MediaLibraryService.java */
/* JADX INFO: loaded from: classes.dex */
public final class J2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f18424e = p037c1.S.L0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f18425f = p037c1.S.L0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f18426g = p037c1.S.L0(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f18427h = p037c1.S.L0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f18428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18431d;

    /* JADX INFO: compiled from: MediaLibraryService.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f18432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f18434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bundle f18435d = Bundle.EMPTY;

        public J2 a() {
            return new J2(this.f18435d, this.f18432a, this.f18433b, this.f18434c);
        }

        public a b(Bundle bundle) {
            this.f18435d = (Bundle) C1774a.f(bundle);
            return this;
        }

        public a c(boolean z10) {
            this.f18433b = z10;
            return this;
        }

        public a d(boolean z10) {
            this.f18432a = z10;
            return this;
        }

        public a e(boolean z10) {
            this.f18434c = z10;
            return this;
        }
    }

    public static J2 a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f18424e);
        boolean z10 = bundle.getBoolean(f18425f, false);
        boolean z11 = bundle.getBoolean(f18426g, false);
        boolean z12 = bundle.getBoolean(f18427h, false);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new J2(bundle2, z10, z11, z12);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f18424e, this.f18428a);
        bundle.putBoolean(f18425f, this.f18429b);
        bundle.putBoolean(f18426g, this.f18430c);
        bundle.putBoolean(f18427h, this.f18431d);
        return bundle;
    }

    private J2(Bundle bundle, boolean z10, boolean z11, boolean z12) {
        this.f18428a = new Bundle(bundle);
        this.f18429b = z10;
        this.f18430c = z11;
        this.f18431d = z12;
    }
}
