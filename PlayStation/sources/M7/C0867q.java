package M7;

import android.os.Bundle;

/* JADX INFO: renamed from: M7.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0867q implements L7.a.d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0867q f5974u = a().a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f5975q;

    /* JADX INFO: renamed from: M7.q$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5976a;

        /* synthetic */ a(C0868s c0868s) {
        }

        public C0867q a() {
            return new C0867q(this.f5976a, null);
        }

        public a b(String str) {
            this.f5976a = str;
            return this;
        }
    }

    /* synthetic */ C0867q(String str, t tVar) {
        this.f5975q = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f5975q;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0867q) {
            return C0858h.b(this.f5975q, ((C0867q) obj).f5975q);
        }
        return false;
    }

    public final int hashCode() {
        return C0858h.c(this.f5975q);
    }
}
