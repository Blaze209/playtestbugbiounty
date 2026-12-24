package Lb;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: VersaResponseHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h<T> implements Gb.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f5651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f5652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5653c;

    h(Uri uri, d dVar) {
        this.f5651a = uri;
        this.f5652b = dVar;
    }

    protected static Jb.f h(int i10, String str, Uri uri, String str2) throws Kb.i, Kb.h {
        Jb.f kVar = TextUtils.isEmpty(Uri.parse(str).getFragment()) ? new Jb.k(uri) : new Jb.j(uri);
        Jb.g.c(kVar, i10, str2);
        return kVar;
    }

    protected static Jb.e i(int i10, Gb.g gVar, String str, String str2) throws Kb.i, Kb.h {
        Gb.d dVarF = gVar.f("Content-Type");
        if (dVarF == null) {
            throw new Kb.h(i10, 1);
        }
        String strB = dVarF.b();
        if (TextUtils.isEmpty(strB) || !strB.contains("application/json")) {
            throw new Kb.h(i10, 1);
        }
        try {
            Jb.e eVar = new Jb.e(str, str2);
            Jb.g.c(eVar, i10, str2);
            return eVar;
        } catch (Kb.e e10) {
            if (i10 < 400) {
                throw new Kb.h(i10, 1, e10, str2);
            }
            throw new Kb.h(i10, 4, e10, str2);
        }
    }

    protected static String j(int i10, Gb.g gVar) throws Kb.h {
        Gb.d dVarF = gVar.f("X-Psn-Correlation-Id");
        if (dVarF == null || TextUtils.isEmpty(dVarF.b())) {
            throw new Kb.h(i10, 1);
        }
        return dVarF.b();
    }

    @Override // Gb.h
    public T a(Gb.g gVar) throws Gb.a {
        try {
            int i10 = gVar.i();
            String strJ = j(i10, gVar);
            if (!TextUtils.isEmpty(c().h()) && !strJ.equals(c().h())) {
                throw new Kb.h(i10, 1);
            }
            this.f5653c = strJ;
            c().n(strJ);
            String strG = Gb.i.g(gVar.h());
            if (i10 == 200) {
                return f(gVar, i10, strG);
            }
            if (i10 != 301 && i10 != 302) {
                return e(gVar, i10, strG);
            }
            Gb.d dVarF = gVar.f("Location");
            if (dVarF != null) {
                return g(gVar, i10, dVarF.b(), strG);
            }
            throw new Kb.h(i10, 1, b());
        } catch (Kb.h e10) {
            e = e10;
            throw new Gb.a(e);
        } catch (Kb.i e11) {
            e = e11;
            throw new Gb.a(e);
        }
    }

    protected String b() {
        return this.f5653c;
    }

    protected d c() {
        return this.f5652b;
    }

    protected Uri d() {
        return this.f5651a;
    }

    protected T e(Gb.g gVar, int i10, String str) throws Kb.i, Kb.h {
        i(i10, gVar, str, b());
        throw new Kb.h(i10, 4, b());
    }

    protected abstract T f(Gb.g gVar, int i10, String str);

    protected abstract T g(Gb.g gVar, int i10, String str, String str2);
}
