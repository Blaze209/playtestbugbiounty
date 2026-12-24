package Lb;

import android.net.Uri;

/* JADX INFO: compiled from: VersaSignOutResponseHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends h<String> {
    public i(Uri uri, d dVar) {
        super(uri, dVar);
    }

    protected static Jb.f h(int i10, String str, Uri uri, String str2) throws Kb.i, Kb.h {
        Jb.k kVar = new Jb.k(Uri.parse(str));
        if (!kVar.m()) {
            return kVar;
        }
        try {
            if (kVar.n()) {
                throw new Kb.i(i10, kVar.getErrorCode(), kVar.a(), kVar.c(null), str2);
            }
            String strA = kVar.a();
            if (k.D(strA)) {
                throw new Kb.h(i10, strA, kVar.c(null), 5, str2);
            }
            throw new Kb.h(i10, kVar.a(), kVar.c(null), 4, str2);
        } catch (Kb.e unused) {
            throw new Kb.h(i10, 4, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Lb.h
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public String f(Gb.g gVar, int i10, String str) throws Kb.h {
        throw new Kb.h(i10, 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Lb.h
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String g(Gb.g gVar, int i10, String str, String str2) throws Kb.i, Kb.h {
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("cid");
        if (!b().equals(queryParameter)) {
            throw new Kb.h(i10, 1);
        }
        h(i10, str, d(), queryParameter);
        if (c().a().equals(uri.getQueryParameter("state"))) {
            return null;
        }
        throw new Kb.h(i10, 1);
    }
}
