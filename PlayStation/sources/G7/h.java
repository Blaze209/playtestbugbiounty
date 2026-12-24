package G7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class h extends N7.a {
    public static final Parcelable.Creator<h> CREATOR = new w();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l f3289q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f3290u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f3291v;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l f3292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3294c;

        public h a() {
            return new h(this.f3292a, this.f3293b, this.f3294c);
        }

        public a b(l lVar) {
            this.f3292a = lVar;
            return this;
        }

        public final a c(String str) {
            this.f3293b = str;
            return this;
        }

        public final a d(int i10) {
            this.f3294c = i10;
            return this;
        }
    }

    h(l lVar, String str, int i10) {
        this.f3289q = (l) C0860j.l(lVar);
        this.f3290u = str;
        this.f3291v = i10;
    }

    public static a i() {
        return new a();
    }

    public static a r(h hVar) {
        C0860j.l(hVar);
        a aVarI = i();
        aVarI.b(hVar.p());
        aVarI.d(hVar.f3291v);
        String str = hVar.f3290u;
        if (str != null) {
            aVarI.c(str);
        }
        return aVarI;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return C0858h.b(this.f3289q, hVar.f3289q) && C0858h.b(this.f3290u, hVar.f3290u) && this.f3291v == hVar.f3291v;
    }

    public int hashCode() {
        return C0858h.c(this.f3289q, this.f3290u);
    }

    public l p() {
        return this.f3289q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 1, p(), i10, false);
        N7.c.s(parcel, 2, this.f3290u, false);
        N7.c.k(parcel, 3, this.f3291v);
        N7.c.b(parcel, iA);
    }
}
