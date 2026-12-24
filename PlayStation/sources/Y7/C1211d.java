package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1211d extends N7.a {
    public static final Parcelable.Creator<C1211d> CREATOR = new i0();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final L f11164A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1223p f11165B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final N f11166C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1222o f11167q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final v0 f11168u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final B f11169v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final B0 f11170w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final G f11171x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final I f11172y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final x0 f11173z;

    /* JADX INFO: renamed from: Y7.d$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C1222o f11174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private B f11175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private v0 f11176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private B0 f11177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private G f11178e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private I f11179f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private x0 f11180g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private L f11181h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private C1223p f11182i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private N f11183j;

        public C1211d a() {
            return new C1211d(this.f11174a, this.f11176c, this.f11175b, this.f11177d, this.f11178e, this.f11179f, this.f11180g, this.f11181h, this.f11182i, this.f11183j);
        }

        public a b(C1222o c1222o) {
            this.f11174a = c1222o;
            return this;
        }

        public a c(C1223p c1223p) {
            this.f11182i = c1223p;
            return this;
        }

        public a d(B b10) {
            this.f11175b = b10;
            return this;
        }
    }

    C1211d(C1222o c1222o, v0 v0Var, B b10, B0 b11, G g10, I i10, x0 x0Var, L l10, C1223p c1223p, N n10) {
        this.f11167q = c1222o;
        this.f11169v = b10;
        this.f11168u = v0Var;
        this.f11170w = b11;
        this.f11171x = g10;
        this.f11172y = i10;
        this.f11173z = x0Var;
        this.f11164A = l10;
        this.f11165B = c1223p;
        this.f11166C = n10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1211d)) {
            return false;
        }
        C1211d c1211d = (C1211d) obj;
        return C0858h.b(this.f11167q, c1211d.f11167q) && C0858h.b(this.f11168u, c1211d.f11168u) && C0858h.b(this.f11169v, c1211d.f11169v) && C0858h.b(this.f11170w, c1211d.f11170w) && C0858h.b(this.f11171x, c1211d.f11171x) && C0858h.b(this.f11172y, c1211d.f11172y) && C0858h.b(this.f11173z, c1211d.f11173z) && C0858h.b(this.f11164A, c1211d.f11164A) && C0858h.b(this.f11165B, c1211d.f11165B) && C0858h.b(this.f11166C, c1211d.f11166C);
    }

    public int hashCode() {
        return C0858h.c(this.f11167q, this.f11168u, this.f11169v, this.f11170w, this.f11171x, this.f11172y, this.f11173z, this.f11164A, this.f11165B, this.f11166C);
    }

    public C1222o i() {
        return this.f11167q;
    }

    public B p() {
        return this.f11169v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 2, i(), i10, false);
        N7.c.q(parcel, 3, this.f11168u, i10, false);
        N7.c.q(parcel, 4, p(), i10, false);
        N7.c.q(parcel, 5, this.f11170w, i10, false);
        N7.c.q(parcel, 6, this.f11171x, i10, false);
        N7.c.q(parcel, 7, this.f11172y, i10, false);
        N7.c.q(parcel, 8, this.f11173z, i10, false);
        N7.c.q(parcel, 9, this.f11164A, i10, false);
        N7.c.q(parcel, 10, this.f11165B, i10, false);
        N7.c.q(parcel, 11, this.f11166C, i10, false);
        N7.c.b(parcel, iA);
    }
}
