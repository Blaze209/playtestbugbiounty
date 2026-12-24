package com.google.android.gms.auth.api.signin;

import M7.C0860j;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class GoogleSignInOptions extends N7.a implements L7.a.d, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final GoogleSignInOptions f26408E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final GoogleSignInOptions f26409F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Scope f26410G = new Scope("profile");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Scope f26411H = new Scope("email");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final Scope f26412I = new Scope("openid");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Scope f26413J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final Scope f26414K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final Comparator f26415L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f26416A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ArrayList f26417B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f26418C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Map f26419D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26420q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayList f26421u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Account f26422v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f26423w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f26424x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f26425y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f26426z;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f26413J = scope;
        f26414K = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.b();
        aVar.c();
        f26408E = aVar.a();
        a aVar2 = new a();
        aVar2.d(scope, new Scope[0]);
        f26409F = aVar2.a();
        CREATOR = new e();
        f26415L = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map K(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.auth.api.signin.internal.a aVar = (com.google.android.gms.auth.api.signin.internal.a) it.next();
                map.put(Integer.valueOf(aVar.i()), aVar);
            }
        }
        return map;
    }

    public static GoogleSignInOptions z(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    public final String D() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f26421u, f26415L);
            Iterator it = this.f26421u.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Scope) it.next()).i());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.f26422v;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.f26423w);
            jSONObject.put("forceCodeForRefreshToken", this.f26425y);
            jSONObject.put("serverAuthRequested", this.f26424x);
            if (!TextUtils.isEmpty(this.f26426z)) {
                jSONObject.put("serverClientId", this.f26426z);
            }
            if (!TextUtils.isEmpty(this.f26416A)) {
                jSONObject.put("hostedDomain", this.f26416A);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.f26417B.isEmpty() && googleSignInOptions.f26417B.isEmpty() && this.f26421u.size() == googleSignInOptions.r().size() && this.f26421u.containsAll(googleSignInOptions.r())) {
                Account account = this.f26422v;
                if (account == null) {
                    if (googleSignInOptions.g() == null) {
                        if (TextUtils.isEmpty(this.f26426z)) {
                            if (TextUtils.isEmpty(googleSignInOptions.s())) {
                                if (this.f26425y != googleSignInOptions.t() && this.f26423w == googleSignInOptions.w() && this.f26424x == googleSignInOptions.x() && TextUtils.equals(this.f26418C, googleSignInOptions.p())) {
                                    return true;
                                }
                            }
                        } else if (!this.f26426z.equals(googleSignInOptions.s())) {
                            if (this.f26425y != googleSignInOptions.t()) {
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.g())) {
                    if (TextUtils.isEmpty(this.f26426z)) {
                        if (TextUtils.isEmpty(googleSignInOptions.s())) {
                            if (this.f26425y != googleSignInOptions.t()) {
                            }
                        }
                    } else if (!this.f26426z.equals(googleSignInOptions.s())) {
                        if (this.f26425y != googleSignInOptions.t()) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public Account g() {
        return this.f26422v;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f26421u;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Scope) arrayList2.get(i10)).i());
        }
        Collections.sort(arrayList);
        com.google.android.gms.auth.api.signin.internal.b bVar = new com.google.android.gms.auth.api.signin.internal.b();
        bVar.a(arrayList);
        bVar.a(this.f26422v);
        bVar.a(this.f26426z);
        bVar.c(this.f26425y);
        bVar.c(this.f26423w);
        bVar.c(this.f26424x);
        bVar.a(this.f26418C);
        return bVar.b();
    }

    public ArrayList<com.google.android.gms.auth.api.signin.internal.a> i() {
        return this.f26417B;
    }

    public String p() {
        return this.f26418C;
    }

    public ArrayList<Scope> r() {
        return new ArrayList<>(this.f26421u);
    }

    public String s() {
        return this.f26426z;
    }

    public boolean t() {
        return this.f26425y;
    }

    public boolean w() {
        return this.f26423w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26420q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.w(parcel, 2, r(), false);
        N7.c.q(parcel, 3, g(), i10, false);
        N7.c.c(parcel, 4, w());
        N7.c.c(parcel, 5, x());
        N7.c.c(parcel, 6, t());
        N7.c.s(parcel, 7, s(), false);
        N7.c.s(parcel, 8, this.f26416A, false);
        N7.c.w(parcel, 9, i(), false);
        N7.c.s(parcel, 10, p(), false);
        N7.c.b(parcel, iA);
    }

    public boolean x() {
        return this.f26424x;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Set f26427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f26429c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26430d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26431e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Account f26432f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f26433g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Map f26434h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f26435i;

        public a() {
            this.f26427a = new HashSet();
            this.f26434h = new HashMap();
        }

        public GoogleSignInOptions a() {
            if (this.f26427a.contains(GoogleSignInOptions.f26414K)) {
                Set set = this.f26427a;
                Scope scope = GoogleSignInOptions.f26413J;
                if (set.contains(scope)) {
                    this.f26427a.remove(scope);
                }
            }
            if (this.f26430d && (this.f26432f == null || !this.f26427a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.f26427a), this.f26432f, this.f26430d, this.f26428b, this.f26429c, this.f26431e, this.f26433g, this.f26434h, this.f26435i);
        }

        public a b() {
            this.f26427a.add(GoogleSignInOptions.f26412I);
            return this;
        }

        public a c() {
            this.f26427a.add(GoogleSignInOptions.f26410G);
            return this;
        }

        public a d(Scope scope, Scope... scopeArr) {
            this.f26427a.add(scope);
            this.f26427a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public a e(String str) {
            this.f26435i = str;
            return this;
        }

        public a(GoogleSignInOptions googleSignInOptions) {
            this.f26427a = new HashSet();
            this.f26434h = new HashMap();
            C0860j.l(googleSignInOptions);
            this.f26427a = new HashSet(googleSignInOptions.f26421u);
            this.f26428b = googleSignInOptions.f26424x;
            this.f26429c = googleSignInOptions.f26425y;
            this.f26430d = googleSignInOptions.f26423w;
            this.f26431e = googleSignInOptions.f26426z;
            this.f26432f = googleSignInOptions.f26422v;
            this.f26433g = googleSignInOptions.f26416A;
            this.f26434h = GoogleSignInOptions.K(googleSignInOptions.f26417B);
            this.f26435i = googleSignInOptions.f26418C;
        }
    }

    GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, ArrayList arrayList2, String str3) {
        this(i10, arrayList, account, z10, z11, z12, str, str2, K(arrayList2), str3);
    }

    private GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, Map map, String str3) {
        this.f26420q = i10;
        this.f26421u = arrayList;
        this.f26422v = account;
        this.f26423w = z10;
        this.f26424x = z11;
        this.f26425y = z12;
        this.f26426z = str;
        this.f26416A = str2;
        this.f26417B = new ArrayList(map.values());
        this.f26419D = map;
        this.f26418C = str3;
    }
}
