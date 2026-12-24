package Lb;

import Ob.o;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: VersaOAuthHttpRequestBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static Gb.f a(Uri uri, Jb.b bVar, d dVar, String str) {
        o.h(f.class, "buildRequestForAuthorizationCode:uri=[%s],info=[%s],option=[%s],cookie=[%s]", uri, bVar, dVar, str);
        g gVar = new g(uri);
        gVar.c(dVar.c());
        gVar.e("code");
        gVar.a(bVar.a());
        gVar.d(bVar.d());
        gVar.f(bVar.e());
        gVar.m(dVar.j());
        gVar.l("none");
        String strValueOf = dVar.c().get("state");
        if (TextUtils.isEmpty(strValueOf)) {
            strValueOf = String.valueOf(gVar.hashCode());
            gVar.g(strValueOf);
        }
        dVar.b(strValueOf);
        String strH = dVar.h();
        if (!TextUtils.isEmpty(strH)) {
            gVar.j(strH);
        }
        String strI = dVar.i();
        if (!TextUtils.isEmpty(strI)) {
            gVar.k(strI);
        }
        String strG = dVar.g();
        if (!TextUtils.isEmpty(strG)) {
            gVar.i(strG);
        }
        Ib.a aVar = new Ib.a(gVar.h().toString());
        aVar.c("Cookie", str);
        if (!TextUtils.isEmpty(dVar.h())) {
            aVar.b(new Gb.d("X-Psn-Correlation-Id", dVar.h()));
        }
        k.i(aVar, dVar);
        return aVar;
    }

    public static Gb.f b(Uri uri) {
        o.h(f.class, "buildRequestForExpiresByCookie:uri=[%s]", uri);
        return new Ib.a(new g(uri).h().toString());
    }

    public static Gb.f c(Uri uri, Jb.b bVar, d dVar, String str) {
        o.h(f.class, "buildRequestForTokenByAuthorizationCode:uri=[%s],info=[%s],option=[%s],grantCode=[%s]", uri, bVar, dVar, str);
        e eVar = new e();
        eVar.b(dVar.e(), "token_format");
        eVar.l("jwt");
        eVar.f("authorization_code");
        eVar.h(bVar.d());
        eVar.d(str);
        if (!TextUtils.isEmpty(dVar.h())) {
            eVar.c(dVar.h());
        }
        Ib.c cVar = new Ib.c(uri.toString());
        cVar.n(eVar.m("UTF-8"));
        cVar.b(Gb.i.a(bVar.a(), bVar.b()));
        if (!TextUtils.isEmpty(dVar.h())) {
            cVar.b(new Gb.d("X-Psn-Correlation-Id", dVar.h()));
        }
        k.i(cVar, dVar);
        return cVar;
    }

    public static Gb.f d(Uri uri, Jb.b bVar, d dVar, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            o.h(f.class, "buildRequestForTokenByCookie:uri=[%s],info=[%s],option=[%s],cookie=[%s]", uri, bVar, dVar, str);
        } else {
            o.h(f.class, "buildRequestForTokenByCookie:uri=[%s],info=[%s],option=[%s],cookie=[%s], dars=[%s]", uri, bVar, dVar, str, str2);
        }
        e eVar = new e();
        eVar.b(dVar.e(), "token_format");
        eVar.l("jwt");
        eVar.f("sso_token");
        eVar.g(str);
        if (!TextUtils.isEmpty(str2)) {
            eVar.e(str2);
        }
        eVar.j(bVar.e());
        eVar.k(dVar.j());
        String strI = dVar.i();
        if (!TextUtils.isEmpty(strI)) {
            eVar.n(strI);
        }
        Ib.c cVar = new Ib.c(uri.toString());
        cVar.n(eVar.m("UTF-8"));
        cVar.b(Gb.i.a(bVar.a(), bVar.b()));
        if (!TextUtils.isEmpty(dVar.h())) {
            cVar.b(new Gb.d("X-Psn-Correlation-Id", dVar.h()));
        }
        k.i(cVar, dVar);
        return cVar;
    }

    public static Gb.f e(Uri uri, Jb.b bVar, d dVar, String str) {
        o.h(f.class, "buildRefreshTokenRequest:uri=[%s],info=[%s],option=[%s],refresh_token=[%s]", uri, bVar, dVar, str);
        e eVar = new e();
        eVar.b(dVar.e(), "token_format");
        eVar.l("jwt");
        eVar.f("refresh_token");
        eVar.j(bVar.e());
        eVar.i(str);
        Ib.c cVar = new Ib.c(uri.toString());
        cVar.n(eVar.m("UTF-8"));
        cVar.b(Gb.i.a(bVar.a(), bVar.b()));
        if (!TextUtils.isEmpty(dVar.h())) {
            cVar.b(new Gb.d("X-Psn-Correlation-Id", dVar.h()));
        }
        k.i(cVar, dVar);
        return cVar;
    }
}
