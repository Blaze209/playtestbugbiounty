package com.google.android.gms.auth.api.signin;

import M7.C0860j;
import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class GoogleSignInAccount extends N7.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final T7.d f26394G = T7.f.a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final long f26395A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final String f26396B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final List f26397C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final String f26398D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final String f26399E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Set f26400F = new HashSet();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f26401q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f26402u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f26403v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f26404w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f26405x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Uri f26406y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f26407z;

    GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f26401q = i10;
        this.f26402u = str;
        this.f26403v = str2;
        this.f26404w = str3;
        this.f26405x = str4;
        this.f26406y = uri;
        this.f26407z = str5;
        this.f26395A = j10;
        this.f26396B = str6;
        this.f26397C = list;
        this.f26398D = str7;
        this.f26399E = str8;
    }

    public static GoogleSignInAccount A(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), C0860j.f(str7), new ArrayList((Collection) C0860j.l(set)), str5, str6);
    }

    public static GoogleSignInAccount B(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccountA = A(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j10), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountA.f26407z = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountA;
    }

    public final String C() {
        return this.f26396B;
    }

    public final String D() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (t() != null) {
                jSONObject.put("id", t());
            }
            if (w() != null) {
                jSONObject.put("tokenId", w());
            }
            if (p() != null) {
                jSONObject.put("email", p());
            }
            if (i() != null) {
                jSONObject.put("displayName", i());
            }
            if (s() != null) {
                jSONObject.put("givenName", s());
            }
            if (r() != null) {
                jSONObject.put("familyName", r());
            }
            Uri uriX = x();
            if (uriX != null) {
                jSONObject.put("photoUrl", uriX.toString());
            }
            if (z() != null) {
                jSONObject.put("serverAuthCode", z());
            }
            jSONObject.put("expirationTime", this.f26395A);
            jSONObject.put("obfuscatedIdentifier", this.f26396B);
            JSONArray jSONArray = new JSONArray();
            List list = this.f26397C;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: I7.c
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).i().compareTo(((Scope) obj2).i());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.i());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f26396B.equals(this.f26396B) && googleSignInAccount.y().equals(y());
    }

    public Account g() {
        String str = this.f26404w;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public int hashCode() {
        return ((this.f26396B.hashCode() + 527) * 31) + y().hashCode();
    }

    public String i() {
        return this.f26405x;
    }

    public String p() {
        return this.f26404w;
    }

    public String r() {
        return this.f26399E;
    }

    public String s() {
        return this.f26398D;
    }

    public String t() {
        return this.f26402u;
    }

    public String w() {
        return this.f26403v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f26401q);
        N7.c.s(parcel, 2, t(), false);
        N7.c.s(parcel, 3, w(), false);
        N7.c.s(parcel, 4, p(), false);
        N7.c.s(parcel, 5, i(), false);
        N7.c.q(parcel, 6, x(), i10, false);
        N7.c.s(parcel, 7, z(), false);
        N7.c.n(parcel, 8, this.f26395A);
        N7.c.s(parcel, 9, this.f26396B, false);
        N7.c.w(parcel, 10, this.f26397C, false);
        N7.c.s(parcel, 11, s(), false);
        N7.c.s(parcel, 12, r(), false);
        N7.c.b(parcel, iA);
    }

    public Uri x() {
        return this.f26406y;
    }

    public Set<Scope> y() {
        HashSet hashSet = new HashSet(this.f26397C);
        hashSet.addAll(this.f26400F);
        return hashSet;
    }

    public String z() {
        return this.f26407z;
    }
}
