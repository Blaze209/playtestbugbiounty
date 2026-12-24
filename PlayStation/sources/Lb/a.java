package Lb;

import android.net.Uri;

/* JADX INFO: compiled from: VersaAuthCodeResponseHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends h<String> {
    public a(Uri uri, d dVar) {
        super(uri, dVar);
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
        if (!b().equals(uri.getQueryParameter("cid"))) {
            throw new Kb.h(i10, 1);
        }
        h.h(i10, str, d(), b());
        if (c().a().equals(uri.getQueryParameter("state"))) {
            return uri.getQueryParameter("code");
        }
        throw new Kb.h(i10, 1);
    }
}
