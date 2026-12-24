package p101g1;

import android.net.Uri;

/* JADX INFO: compiled from: ContentMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public interface l {
    static Uri a(l lVar) {
        String strC = lVar.c("exo_redir", null);
        if (strC == null) {
            return null;
        }
        return Uri.parse(strC);
    }

    static long b(l lVar) {
        return lVar.d("exo_len", -1L);
    }

    String c(String str, String str2);

    long d(String str, long j10);
}
