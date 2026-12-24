package Lb;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Date;

/* JADX INFO: compiled from: VersaAuthTokenResponseHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends h<Jb.h> {
    public b(Uri uri, d dVar) {
        super(uri, dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Lb.h
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Jb.h f(Gb.g gVar, int i10, String str) throws Kb.i, Kb.h {
        Jb.e eVarI = h.i(i10, gVar, str, b());
        try {
            Jb.h hVar = new Jb.h();
            hVar.f4474c = eVarI.o();
            hVar.f4475d = eVarI.i();
            hVar.f4476e = Integer.valueOf(eVarI.q());
            hVar.f4477f = Long.valueOf(new Date().getTime() + ((long) (hVar.f4476e.intValue() * 1000)));
            String strK = eVarI.k();
            Jb.e eVar = new Jb.e(Jb.a.b(strK).a(), b());
            String str2 = c().e().get("token_format");
            if (TextUtils.isEmpty(str2) || !str2.equals("jwt")) {
                hVar.f4472a = (String) eVar.r("jti");
            } else {
                hVar.f4472a = strK;
            }
            hVar.f4479h = strK;
            hVar.f4480i = b();
            hVar.f4478g = eVarI.h();
            String strL = eVarI.l();
            if (!TextUtils.isEmpty(strL)) {
                hVar.f4482k = strL;
                hVar.f4483l = Long.valueOf(new Date().getTime() + (((long) eVarI.b()) * 1000));
            }
            String strD = eVarI.d(null);
            hVar.f4473b = strD;
            if (strD != null) {
                hVar.f4481j = Integer.valueOf(eVarI.f(0));
                hVar.f4484m = Long.valueOf(new Date().getTime() + ((long) (hVar.f4481j.intValue() * 1000)));
            }
            return hVar;
        } catch (Kb.e e10) {
            throw new Kb.h(i10, 1, e10, b());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Lb.h
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Jb.h g(Gb.g gVar, int i10, String str, String str2) throws Kb.h {
        throw new Kb.h(i10, 3);
    }
}
