package androidx.media3.session;

import T8.AbstractC1093y;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.session.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommandButton.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1483b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19062i = p037c1.S.L0(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f19063j = p037c1.S.L0(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19064k = p037c1.S.L0(2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f19065l = p037c1.S.L0(3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f19066m = p037c1.S.L0(4);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f19067n = p037c1.S.L0(5);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19068o = p037c1.S.L0(6);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19069p = p037c1.S.L0(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W6 f19070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f19074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f19075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f19076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19077h;

    /* JADX INFO: renamed from: androidx.media3.session.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CommandButton.java */
    public static final class C0236b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private W6 f19078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f19081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Uri f19082e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f19083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f19084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f19085h;

        public C0236b() {
            this(0);
        }

        public C1483b a() {
            C1774a.i((this.f19078a == null) != (this.f19079b == -1), "Exactly one of sessionCommand and playerCommand should be set");
            return new C1483b(this.f19078a, this.f19079b, this.f19080c, this.f19081d, this.f19082e, this.f19083f, this.f19084g, this.f19085h);
        }

        public C0236b b(int i10) {
            this.f19081d = i10;
            return this;
        }

        public C0236b c(CharSequence charSequence) {
            this.f19083f = charSequence;
            return this;
        }

        public C0236b d(boolean z10) {
            this.f19085h = z10;
            return this;
        }

        public C0236b e(Bundle bundle) {
            this.f19084g = new Bundle(bundle);
            return this;
        }

        public C0236b f(int i10) {
            return b(i10);
        }

        public C0236b g(Uri uri) {
            this.f19082e = uri;
            return this;
        }

        public C0236b h(int i10) {
            C1774a.b(this.f19078a == null, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.");
            this.f19079b = i10;
            return this;
        }

        public C0236b i(W6 w10) {
            C1774a.g(w10, "sessionCommand should not be null.");
            C1774a.b(this.f19079b == -1, "playerCommands is already set. Only one of sessionCommand and playerCommand should be set.");
            this.f19078a = w10;
            return this;
        }

        public C0236b(int i10) {
            this(i10, C1483b.d(i10));
        }

        C0236b(int i10, int i11) {
            this.f19080c = i10;
            this.f19081d = i11;
            this.f19083f = "";
            this.f19084g = Bundle.EMPTY;
            this.f19079b = -1;
            this.f19085h = true;
        }
    }

    static AbstractC1093y<C1483b> b(List<C1483b> list, X6 x10, Z0.N.b bVar) {
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C1483b c1483b = list.get(i10);
            if (e(c1483b, x10, bVar)) {
                aVar.a(c1483b);
            } else {
                aVar.a(c1483b.a(false));
            }
        }
        return aVar.k();
    }

    public static C1483b c(Bundle bundle, int i10) {
        Bundle bundle2 = bundle.getBundle(f19062i);
        W6 w6A = bundle2 == null ? null : W6.a(bundle2);
        int i11 = bundle.getInt(f19063j, -1);
        int i12 = bundle.getInt(f19064k, 0);
        CharSequence charSequence = bundle.getCharSequence(f19065l, "");
        Bundle bundle3 = bundle.getBundle(f19066m);
        boolean z10 = true;
        if (i10 >= 3 && !bundle.getBoolean(f19067n, true)) {
            z10 = false;
        }
        Uri uri = (Uri) bundle.getParcelable(f19068o);
        C0236b c0236b = new C0236b(bundle.getInt(f19069p, 0), i12);
        if (w6A != null) {
            c0236b.i(w6A);
        }
        if (i11 != -1) {
            c0236b.h(i11);
        }
        if (uri != null) {
            c0236b.g(uri);
        }
        C0236b c0236bC = c0236b.c(charSequence);
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        return c0236bC.e(bundle3).d(z10).a();
    }

    public static int d(int i10) {
        switch (i10) {
            case 57369:
                return P6.f18674a;
            case 57370:
                return P6.f18676b;
            case 57372:
                return P6.f18690i;
            case 57375:
                return P6.f18694k;
            case 57376:
                return P6.f18666S;
            case 57396:
                return P6.f18714u;
            case 57399:
                return P6.f18716v;
            case 57403:
                return P6.f18652E;
            case 57408:
                return P6.f18663P;
            case 57409:
                return P6.f18665R;
            case 57410:
                return P6.f18673Z;
            case 57411:
                return P6.f18670W;
            case 57412:
                return P6.f18712t;
            case 57413:
                return P6.f18657J;
            case 57415:
                return P6.f18697l0;
            case 57416:
                return P6.f18699m0;
            case 57421:
                return P6.f18713t0;
            case 57423:
                return P6.f18715u0;
            case 57424:
                return P6.f18717v0;
            case 57430:
                return P6.f18685f0;
            case 57431:
                return P6.f18689h0;
            case 57432:
                return P6.f18691i0;
            case 57433:
                return P6.f18675a0;
            case 57434:
                return P6.f18679c0;
            case 57435:
                return P6.f18681d0;
            case 57436:
                return P6.f18659L;
            case 57446:
                return P6.f18660M;
            case 57447:
                return P6.f18661N;
            case 57448:
                return P6.f18718w;
            case 57573:
                return P6.f18696l;
            case 57669:
                return P6.f18654G;
            case 57671:
                return P6.f18656I;
            case 57675:
                return P6.f18678c;
            case 57683:
                return P6.f18700n;
            case 57691:
                return P6.f18706q;
            case 58409:
                return P6.f18658K;
            case 58654:
                return P6.f18662O;
            case 58919:
                return P6.f18703o0;
            case 59405:
                return P6.f18668U;
            case 59448:
                return P6.f18695k0;
            case 59494:
                return P6.f18682e;
            case 59500:
                return P6.f18686g;
            case 59517:
                return P6.f18704p;
            case 59576:
                return P6.f18667T;
            case 59611:
                return P6.f18707q0;
            case 59612:
                return P6.f18711s0;
            case 60288:
                return P6.f18653F;
            case 61298:
                return P6.f18701n0;
            case 61389:
                return P6.f18722z;
            case 61512:
                return P6.f18672Y;
            case 61916:
                return P6.f18692j;
            case 62688:
                return P6.f18649B;
            case 62689:
                return P6.f18648A;
            case 62690:
                return P6.f18720x;
            case 62699:
                return P6.f18651D;
            case 63220:
                return P6.f18683e0;
            case 1040448:
                return P6.f18664Q;
            case 1040451:
                return P6.f18671X;
            case 1040452:
                return P6.f18669V;
            case 1040470:
                return P6.f18687g0;
            case 1040473:
                return P6.f18677b0;
            case 1040711:
                return P6.f18655H;
            case 1040712:
                return P6.f18708r;
            case 1040713:
                return P6.f18710s;
            case 1040723:
                return P6.f18698m;
            case 1042488:
                return P6.f18693j0;
            case 1042534:
                return P6.f18680d;
            case 1042540:
                return P6.f18684f;
            case 1042557:
                return P6.f18702o;
            case 1042651:
                return P6.f18705p0;
            case 1042652:
                return P6.f18709r0;
            case 1045728:
                return P6.f18650C;
            case 1045730:
                return P6.f18721y;
            default:
                return 0;
        }
    }

    static boolean e(C1483b c1483b, X6 x10, Z0.N.b bVar) {
        int i10;
        W6 w10 = c1483b.f19070a;
        return (w10 != null && x10.c(w10)) || ((i10 = c1483b.f19071b) != -1 && bVar.c(i10));
    }

    C1483b a(boolean z10) {
        return this.f19077h == z10 ? this : new C1483b(this.f19070a, this.f19071b, this.f19072c, this.f19073d, this.f19074e, this.f19075f, new Bundle(this.f19076g), z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1483b)) {
            return false;
        }
        C1483b c1483b = (C1483b) obj;
        return S8.j.a(this.f19070a, c1483b.f19070a) && this.f19071b == c1483b.f19071b && this.f19072c == c1483b.f19072c && this.f19073d == c1483b.f19073d && S8.j.a(this.f19074e, c1483b.f19074e) && TextUtils.equals(this.f19075f, c1483b.f19075f) && this.f19077h == c1483b.f19077h;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        W6 w10 = this.f19070a;
        if (w10 != null) {
            bundle.putBundle(f19062i, w10.b());
        }
        int i10 = this.f19071b;
        if (i10 != -1) {
            bundle.putInt(f19063j, i10);
        }
        int i11 = this.f19072c;
        if (i11 != 0) {
            bundle.putInt(f19069p, i11);
        }
        int i12 = this.f19073d;
        if (i12 != 0) {
            bundle.putInt(f19064k, i12);
        }
        CharSequence charSequence = this.f19075f;
        if (charSequence != "") {
            bundle.putCharSequence(f19065l, charSequence);
        }
        if (!this.f19076g.isEmpty()) {
            bundle.putBundle(f19066m, this.f19076g);
        }
        Uri uri = this.f19074e;
        if (uri != null) {
            bundle.putParcelable(f19068o, uri);
        }
        boolean z10 = this.f19077h;
        if (!z10) {
            bundle.putBoolean(f19067n, z10);
        }
        return bundle;
    }

    public int hashCode() {
        return S8.j.b(this.f19070a, Integer.valueOf(this.f19071b), Integer.valueOf(this.f19072c), Integer.valueOf(this.f19073d), this.f19075f, Boolean.valueOf(this.f19077h), this.f19074e);
    }

    private C1483b(W6 w10, int i10, int i11, int i12, Uri uri, CharSequence charSequence, Bundle bundle, boolean z10) {
        this.f19070a = w10;
        this.f19071b = i10;
        this.f19072c = i11;
        this.f19073d = i12;
        this.f19074e = uri;
        this.f19075f = charSequence;
        this.f19076g = new Bundle(bundle);
        this.f19077h = z10;
    }
}
