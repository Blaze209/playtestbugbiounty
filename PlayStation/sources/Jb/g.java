package Jb;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: OAuthResponseParserUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static String a(f fVar, int i10) throws Kb.i, Kb.h, Kb.a {
        try {
            String strG = fVar.g();
            if (!fVar.m()) {
                return strG;
            }
            try {
                if (!fVar.j()) {
                    if (fVar.n()) {
                        throw new Kb.i(i10, fVar.getErrorCode(), fVar.a(), fVar.c(null), strG);
                    }
                    throw new Kb.h(i10, fVar.a(), fVar.c(null), 4, strG);
                }
                if (!fVar.n()) {
                    throw new Kb.a(fVar.p());
                }
                throw new Kb.a(fVar.p(), new Kb.i(i10, fVar.getErrorCode(), fVar.a(), fVar.c(null), strG));
            } catch (Kb.e unused) {
                throw new Kb.h(i10, 4, strG);
            }
        } catch (Kb.e unused2) {
            throw new Kb.h(i10, 1);
        }
    }

    public static f b(Uri uri) {
        return !TextUtils.isEmpty(uri.getFragment()) ? new j(uri) : new k(uri);
    }

    public static void c(f fVar, int i10, String str) throws Kb.i, Kb.h {
        if (fVar.m()) {
            try {
                if (!fVar.n()) {
                    throw new Kb.h(i10, fVar.a(), fVar.c(null), 4, str);
                }
                throw new Kb.i(i10, fVar.getErrorCode(), fVar.a(), fVar.c(null), str);
            } catch (Kb.e unused) {
                throw new Kb.h(i10, 4, str);
            }
        }
    }
}
