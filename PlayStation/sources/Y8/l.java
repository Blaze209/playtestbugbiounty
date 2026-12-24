package Y8;

import M7.C0858h;
import M7.C0860j;
import M7.C0863m;
import T7.n;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f11338g;

    /* JADX INFO: compiled from: FirebaseOptions.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f11339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f11340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f11342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f11343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f11344f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f11345g;

        public l a() {
            return new l(this.f11340b, this.f11339a, this.f11341c, this.f11342d, this.f11343e, this.f11344f, this.f11345g);
        }

        public b b(String str) {
            this.f11339a = C0860j.g(str, "ApiKey must be set.");
            return this;
        }

        public b c(String str) {
            this.f11340b = C0860j.g(str, "ApplicationId must be set.");
            return this;
        }

        public b d(String str) {
            this.f11341c = str;
            return this;
        }

        public b e(String str) {
            this.f11342d = str;
            return this;
        }

        public b f(String str) {
            this.f11343e = str;
            return this;
        }

        public b g(String str) {
            this.f11345g = str;
            return this;
        }

        public b h(String str) {
            this.f11344f = str;
            return this;
        }
    }

    public static l a(Context context) {
        C0863m c0863m = new C0863m(context);
        String strA = c0863m.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new l(strA, c0863m.a("google_api_key"), c0863m.a("firebase_database_url"), c0863m.a("ga_trackingId"), c0863m.a("gcm_defaultSenderId"), c0863m.a("google_storage_bucket"), c0863m.a("project_id"));
    }

    public String b() {
        return this.f11332a;
    }

    public String c() {
        return this.f11333b;
    }

    public String d() {
        return this.f11334c;
    }

    public String e() {
        return this.f11335d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return C0858h.b(this.f11333b, lVar.f11333b) && C0858h.b(this.f11332a, lVar.f11332a) && C0858h.b(this.f11334c, lVar.f11334c) && C0858h.b(this.f11335d, lVar.f11335d) && C0858h.b(this.f11336e, lVar.f11336e) && C0858h.b(this.f11337f, lVar.f11337f) && C0858h.b(this.f11338g, lVar.f11338g);
    }

    public String f() {
        return this.f11336e;
    }

    public String g() {
        return this.f11338g;
    }

    public String h() {
        return this.f11337f;
    }

    public int hashCode() {
        return C0858h.c(this.f11333b, this.f11332a, this.f11334c, this.f11335d, this.f11336e, this.f11337f, this.f11338g);
    }

    public String toString() {
        return C0858h.d(this).a("applicationId", this.f11333b).a("apiKey", this.f11332a).a("databaseUrl", this.f11334c).a("gcmSenderId", this.f11336e).a("storageBucket", this.f11337f).a("projectId", this.f11338g).toString();
    }

    private l(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C0860j.p(!n.b(str), "ApplicationId must be set.");
        this.f11333b = str;
        this.f11332a = str2;
        this.f11334c = str3;
        this.f11335d = str4;
        this.f11336e = str5;
        this.f11337f = str6;
        this.f11338g = str7;
    }
}
