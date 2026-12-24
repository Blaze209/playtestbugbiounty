package Lb;

import Ob.o;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Date;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VersaUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f5654a = {"sub", "account_id"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SecureRandom f5655b = new SecureRandom();

    public static Uri A(String str) {
        return Uri.parse(String.format("https://ca.%saccount.sony.com/", h(str)));
    }

    public static Uri B(String str) {
        return Uri.parse(String.format("https://auth.api.%ssonyentertainmentnetwork.com/", h(str)));
    }

    public static Uri C(String str) {
        return Uri.parse(String.format("https://auth.api.%ssonyentertainmentnetwork.com/2.0/ssocookie", h(str)));
    }

    public static boolean D(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("server_error") || str.equals("temporarily_unavailable");
    }

    public static void E(Pb.f fVar, Uri uri) {
        fVar.e(uri, "npsso=invalid-token; max-age=0");
        fVar.e(uri, "dars=invalid-token; max-age=0");
    }

    public static String F(String str, Jb.b bVar, d dVar, String str2, SSLSocketFactory sSLSocketFactory) {
        Gb.b bVarP = null;
        try {
            try {
                Gb.f fVarA = f.a(w(str), bVar, dVar, str2);
                bVarP = Gb.b.p("com.sony.snei.np.android.sso.share.oauth.versa.USER_AGENT");
                bVarP.q(false);
                if (sSLSocketFactory != null) {
                    bVarP.r(sSLSocketFactory);
                }
                String str3 = (String) bVarP.k(fVarA, new a(bVar.c(), dVar));
                bVarP.j();
                return str3;
            } catch (Exception e10) {
                throw d(e10);
            }
        } catch (Throwable th) {
            if (bVarP != null) {
                bVarP.j();
            }
            throw th;
        }
    }

    public static Jb.h G(String str, String str2, SSLSocketFactory sSLSocketFactory) {
        Gb.b bVarP = null;
        try {
            try {
                Gb.f fVarB = f.b(C(str));
                fVarB.c("Cookie", "npsso=" + str2);
                fVarB.c("Accept", "application/json");
                bVarP = Gb.b.p("com.sony.snei.np.android.sso.share.oauth.versa.USER_AGENT");
                bVarP.q(false);
                if (sSLSocketFactory != null) {
                    bVarP.r(sSLSocketFactory);
                }
                Jb.h hVar = (Jb.h) bVarP.k(fVarB, new Gb.h() { // from class: Lb.j
                    @Override // Gb.h
                    public final Object a(Gb.g gVar) {
                        return k.c(gVar);
                    }
                });
                bVarP.j();
                return hVar;
            } catch (Exception e10) {
                o.r("VersaOAuthUtils", "retrieveExpiresByCookie", e10);
                throw d(e10);
            }
        } catch (Throwable th) {
            if (bVarP != null) {
                bVarP.j();
            }
            throw th;
        }
    }

    public static Jb.h H(String str, Jb.b bVar, d dVar, String str2, SSLSocketFactory sSLSocketFactory) {
        Gb.b bVarP = null;
        try {
            try {
                Gb.f fVarC = f.c(v(str), bVar, dVar, str2);
                bVarP = Gb.b.p("com.sony.snei.np.android.sso.share.oauth.versa.USER_AGENT");
                if (sSLSocketFactory != null) {
                    bVarP.r(sSLSocketFactory);
                }
                Jb.h hVar = (Jb.h) bVarP.k(fVarC, new b(bVar.c(), dVar));
                bVarP.j();
                return hVar;
            } catch (Exception e10) {
                o.r("VersaOAuthUtils", "retrieveTokenByGrantCode", e10);
                throw d(e10);
            }
        } catch (Throwable th) {
            if (bVarP != null) {
                bVarP.j();
            }
            throw th;
        }
    }

    public static Jb.h I(String str, Jb.b bVar, d dVar, String str2, String str3, SSLSocketFactory sSLSocketFactory) {
        Gb.b bVarP = null;
        try {
            try {
                Gb.f fVarD = f.d(v(str), bVar, dVar, str2, str3);
                bVarP = Gb.b.p("com.sony.snei.np.android.sso.share.oauth.versa.USER_AGENT");
                if (sSLSocketFactory != null) {
                    bVarP.r(sSLSocketFactory);
                }
                Jb.h hVar = (Jb.h) bVarP.k(fVarD, new b(bVar.c(), dVar));
                bVarP.j();
                return hVar;
            } catch (Exception e10) {
                o.r("VersaOAuthUtils", "retrieveTokenByGrantSsoCookie", e10);
                throw d(e10);
            }
        } catch (Throwable th) {
            if (bVarP != null) {
                bVarP.j();
            }
            throw th;
        }
    }

    public static Jb.h J(String str, Jb.b bVar, d dVar, String str2, SSLSocketFactory sSLSocketFactory) {
        Gb.b bVarP = null;
        try {
            try {
                Gb.f fVarE = f.e(v(str), bVar, dVar, str2);
                bVarP = Gb.b.p("com.sony.snei.np.android.sso.share.oauth.versa.USER_AGENT");
                bVarP.q(false);
                if (sSLSocketFactory != null) {
                    bVarP.r(sSLSocketFactory);
                }
                Jb.h hVar = (Jb.h) bVarP.k(fVarE, new b(bVar.c(), dVar));
                bVarP.j();
                return hVar;
            } catch (Exception e10) {
                o.r("VersaOAuthUtils", "retrieveTokenByRefreshToken", e10);
                throw d(e10);
            }
        } catch (Throwable th) {
            if (bVarP != null) {
                bVarP.j();
            }
            throw th;
        }
    }

    public static boolean K(String str, Jb.b bVar, String str2, d dVar, SSLSocketFactory sSLSocketFactory) {
        Gb.b bVarP = null;
        try {
            try {
                Ib.a aVar = new Ib.a(r(str, bVar, dVar).toString());
                if (!TextUtils.isEmpty(dVar.h())) {
                    aVar.b(new Gb.d("X-Psn-Correlation-Id", dVar.h()));
                }
                aVar.c("Cookie", str2);
                i(aVar, dVar);
                bVarP = Gb.b.p("com.sony.snei.np.android.sso.share.oauth.versa.USER_AGENT");
                bVarP.q(false);
                if (sSLSocketFactory != null) {
                    bVarP.r(sSLSocketFactory);
                }
                bVarP.k(aVar, new i(bVar.c(), dVar));
                bVarP.j();
                return true;
            } catch (Exception e10) {
                throw d(e10);
            }
        } catch (Throwable th) {
            if (bVarP != null) {
                bVarP.j();
            }
            throw th;
        }
    }

    private static Db.a b(String str, Jb.a aVar) throws Kb.h {
        try {
            Db.a aVar2 = new Db.a(str);
            Jb.e eVar = new Jb.e(aVar.a());
            String strG = g(eVar, "email", "");
            String strF = f(eVar, "account_id");
            aVar2.f1639v = s(strG);
            aVar2.f1638u = k(strF);
            return aVar2;
        } catch (Kb.e e10) {
            throw new Kb.h(200, 1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Jb.h c(Gb.g gVar) throws Gb.a {
        int i10 = gVar.i();
        String strG = Gb.i.g(gVar.h());
        if (i10 != 200 || strG == null) {
            throw new Gb.a(new Kb.h(i10, 1));
        }
        try {
            JSONObject jSONObject = new JSONObject(strG);
            Jb.h hVar = new Jb.h();
            long jOptLong = jSONObject.optLong("expires_in", 0L);
            if (jOptLong > 0) {
                hVar.f4483l = Long.valueOf(new Date().getTime() + (jOptLong * 1000));
            }
            return hVar;
        } catch (JSONException e10) {
            throw new Gb.a(e10);
        }
    }

    private static Kb.f d(Exception exc) {
        if (exc instanceof Kb.f) {
            return (Kb.f) exc;
        }
        if (exc instanceof Gb.a) {
            Throwable cause = exc.getCause();
            return cause instanceof Kb.f ? (Kb.f) cause : new Kb.g((Gb.a) exc);
        }
        if (exc instanceof IOException) {
            return new Kb.g((IOException) exc);
        }
        throw new Kb.c(255, exc);
    }

    private static g e(Uri uri, String str, Jb.b bVar, d dVar) {
        g gVar = new g(uri);
        gVar.c(dVar.c());
        gVar.a(bVar.a());
        gVar.e(str);
        gVar.f(bVar.e());
        gVar.d(bVar.d());
        if (!TextUtils.isEmpty(dVar.j())) {
            gVar.m(dVar.j());
        }
        if (!TextUtils.isEmpty(dVar.i())) {
            gVar.k(dVar.i());
        }
        if (!TextUtils.isEmpty(dVar.g())) {
            gVar.i(dVar.g());
        }
        String strValueOf = dVar.c().get("state");
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = String.valueOf(gVar.hashCode());
            gVar.g(strValueOf);
        }
        dVar.b(strValueOf);
        String str2 = dVar.c().get("cid");
        if (!TextUtils.isEmpty(str2)) {
            dVar.n(str2);
        }
        if (!TextUtils.isEmpty(dVar.h())) {
            gVar.j(dVar.h());
        }
        return gVar;
    }

    private static String f(Jb.e eVar, String str) {
        return (String) eVar.r(str);
    }

    private static String g(Jb.e eVar, String str, String str2) {
        return (String) eVar.t(str, str2);
    }

    private static String h(String str) {
        if ("np".equals(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + ".";
    }

    static void i(Gb.f fVar, d dVar) {
        for (Map.Entry<String, String> entry : dVar.d().entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                String value = entry.getValue();
                if (!TextUtils.isEmpty(value)) {
                    fVar.b(new Gb.d(key, value));
                }
            }
        }
    }

    private static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + ".";
    }

    private static String k(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(str.getBytes(Charset.defaultCharset()));
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArrDigest) {
            sb2.append(Integer.toHexString(b10 & 255));
        }
        return sb2.toString();
    }

    public static boolean l(Bundle bundle) {
        if (bundle.getBoolean("booleanResult")) {
            return true;
        }
        if (bundle.getInt("ndb") == 302) {
            return !D(bundle.getString("RhP"));
        }
        return false;
    }

    public static boolean m(Exception exc) {
        if (!(exc instanceof Kb.h)) {
            return false;
        }
        Kb.h hVar = (Kb.h) exc;
        return hVar.e() == 302 && !D(hVar.b());
    }

    public static Uri n(String str, String str2, Jb.b bVar, d dVar) {
        g gVarE = e(w(str), str2, bVar, dVar);
        gVarE.l("login");
        return gVarE.h();
    }

    public static Uri o(String str, String str2, Jb.b bVar, d dVar) {
        return e(w(str), str2, bVar, dVar).h();
    }

    public static Uri p(String str, String str2, Jb.b bVar, d dVar) {
        return e(x(str), str2, bVar, dVar).h();
    }

    public static c q(String str, Jb.h hVar) throws Kb.h {
        Db.a aVarB = b(str, Jb.a.b(hVar.f4479h));
        c cVar = new c();
        cVar.f5642a = aVarB.f1638u;
        cVar.f5643b = aVarB.f1639v;
        return cVar;
    }

    public static Uri r(String str, Jb.b bVar, d dVar) {
        g gVar = new g(t(str));
        gVar.a(bVar.a());
        gVar.d(bVar.d());
        String strI = dVar.i();
        if (!TextUtils.isEmpty(strI)) {
            gVar.k(strI);
        }
        String strValueOf = String.valueOf(gVar.hashCode());
        gVar.g(strValueOf);
        dVar.b(strValueOf);
        return gVar.h();
    }

    private static String s(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = str.split("\\Q@\\E");
        return (strArrSplit.length == 1 || strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[0])) ? str : strArrSplit[0];
    }

    private static Uri t(String str) {
        return Uri.parse(String.format("https://ca.%saccount.sony.com/api/authn/v3/signOut", h(str)));
    }

    public static String u(String str, String str2) {
        if (str == null) {
            return null;
        }
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.replaceAll("\\s", "").split("=");
            if (strArrSplit.length == 2 && str2.equalsIgnoreCase(strArrSplit[0])) {
                return str3;
            }
        }
        return null;
    }

    private static Uri v(String str) {
        return Uri.parse(String.format("https://ca.%saccount.sony.com/api/authz/v3/oauth/token", h(str)));
    }

    public static Uri w(String str) {
        return Uri.parse(String.format("https://ca.%saccount.sony.com/api/authz/v3/oauth/authorize", h(str)));
    }

    public static Uri x(String str) {
        return Uri.parse(String.format("https://web.%splaystation.com/app/id/create_account/", j(str)));
    }

    public static String y(String str) {
        String strU = u(str, "dars");
        if (strU == null) {
            return null;
        }
        String strTrim = strU.trim();
        if (strTrim.startsWith("dars=")) {
            return strTrim.substring(5);
        }
        return null;
    }

    public static String z(String str) {
        String strU = u(str, "npsso");
        if (strU == null) {
            return null;
        }
        String strTrim = strU.trim();
        if (strTrim.startsWith("npsso=")) {
            return strTrim.substring(6);
        }
        return null;
    }
}
