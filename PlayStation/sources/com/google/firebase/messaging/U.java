package com.google.firebase.messaging;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class U extends N7.a {
    public static final Parcelable.Creator<U> CREATOR = new V();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Bundle f28703q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Map<String, String> f28704u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f28705v;

    /* JADX INFO: compiled from: RemoteMessage.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f28706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, String> f28707b;

        public b(String str) {
            Bundle bundle = new Bundle();
            this.f28706a = bundle;
            this.f28707b = new p145j0.a();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("google.to", str);
                return;
            }
            throw new IllegalArgumentException("Invalid to: " + str);
        }

        public b a(String str, String str2) {
            this.f28707b.put(str, str2);
            return this;
        }

        public U b() {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : this.f28707b.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            bundle.putAll(this.f28706a);
            this.f28706a.remove("from");
            return new U(bundle);
        }

        public b c(String str) {
            this.f28706a.putString("collapse_key", str);
            return this;
        }

        public b d(String str) {
            this.f28706a.putString("google.message_id", str);
            return this;
        }

        public b e(String str) {
            this.f28706a.putString("message_type", str);
            return this;
        }

        public b f(int i10) {
            this.f28706a.putString("google.ttl", String.valueOf(i10));
            return this;
        }
    }

    /* JADX INFO: compiled from: RemoteMessage.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f28710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f28711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f28712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f28713f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f28714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f28715h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f28716i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f28717j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f28718k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f28719l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f28720m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Uri f28721n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final String f28722o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Integer f28723p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Integer f28724q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Integer f28725r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int[] f28726s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Long f28727t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f28728u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f28729v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f28730w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f28731x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f28732y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final long[] f28733z;

        private static String[] j(L l10, String str) {
            Object[] objArrG = l10.g(str);
            if (objArrG == null) {
                return null;
            }
            String[] strArr = new String[objArrG.length];
            for (int i10 = 0; i10 < objArrG.length; i10++) {
                strArr[i10] = String.valueOf(objArrG[i10]);
            }
            return strArr;
        }

        public String a() {
            return this.f28711d;
        }

        public String[] b() {
            return this.f28713f;
        }

        public String c() {
            return this.f28712e;
        }

        public String d() {
            return this.f28720m;
        }

        public String e() {
            return this.f28719l;
        }

        public String f() {
            return this.f28718k;
        }

        public String g() {
            return this.f28714g;
        }

        public Uri h() {
            String str = this.f28715h;
            if (str != null) {
                return Uri.parse(str);
            }
            return null;
        }

        public Uri i() {
            return this.f28721n;
        }

        public Integer k() {
            return this.f28725r;
        }

        public Integer l() {
            return this.f28723p;
        }

        public String m() {
            return this.f28716i;
        }

        public String n() {
            return this.f28722o;
        }

        public String o() {
            return this.f28708a;
        }

        public String[] p() {
            return this.f28710c;
        }

        public String q() {
            return this.f28709b;
        }

        public Integer r() {
            return this.f28724q;
        }

        private c(L l10) {
            this.f28708a = l10.p("gcm.n.title");
            this.f28709b = l10.h("gcm.n.title");
            this.f28710c = j(l10, "gcm.n.title");
            this.f28711d = l10.p("gcm.n.body");
            this.f28712e = l10.h("gcm.n.body");
            this.f28713f = j(l10, "gcm.n.body");
            this.f28714g = l10.p("gcm.n.icon");
            this.f28716i = l10.o();
            this.f28717j = l10.p("gcm.n.tag");
            this.f28718k = l10.p("gcm.n.color");
            this.f28719l = l10.p("gcm.n.click_action");
            this.f28720m = l10.p("gcm.n.android_channel_id");
            this.f28721n = l10.f();
            this.f28715h = l10.p("gcm.n.image");
            this.f28722o = l10.p("gcm.n.ticker");
            this.f28723p = l10.b("gcm.n.notification_priority");
            this.f28724q = l10.b("gcm.n.visibility");
            this.f28725r = l10.b("gcm.n.notification_count");
            this.f28728u = l10.a("gcm.n.sticky");
            this.f28729v = l10.a("gcm.n.local_only");
            this.f28730w = l10.a("gcm.n.default_sound");
            this.f28731x = l10.a("gcm.n.default_vibrate_timings");
            this.f28732y = l10.a("gcm.n.default_light_settings");
            this.f28727t = l10.j("gcm.n.event_time");
            this.f28726s = l10.e();
            this.f28733z = l10.q();
        }
    }

    public U(Bundle bundle) {
        this.f28703q = bundle;
    }

    void A(Intent intent) {
        intent.putExtras(this.f28703q);
    }

    public String i() {
        return this.f28703q.getString("collapse_key");
    }

    public Map<String, String> p() {
        if (this.f28704u == null) {
            this.f28704u = C2050d.a.a(this.f28703q);
        }
        return this.f28704u;
    }

    public String r() {
        return this.f28703q.getString("from");
    }

    public String s() {
        String string = this.f28703q.getString("google.message_id");
        return string == null ? this.f28703q.getString("message_id") : string;
    }

    public String t() {
        return this.f28703q.getString("message_type");
    }

    public c w() {
        if (this.f28705v == null && L.t(this.f28703q)) {
            this.f28705v = new c(new L(this.f28703q));
        }
        return this.f28705v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        V.c(this, parcel, i10);
    }

    public long x() {
        Object obj = this.f28703q.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid sent time: " + obj);
            return 0L;
        }
    }

    public String y() {
        return this.f28703q.getString("google.to");
    }

    public int z() {
        Object obj = this.f28703q.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }
}
