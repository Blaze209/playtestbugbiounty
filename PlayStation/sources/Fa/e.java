package Fa;

import android.webkit.MimeTypeMap;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static String a(String str) {
        return MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
    }

    public static String b(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        String strSubstring = iLastIndexOf >= 0 ? str.substring(iLastIndexOf + 1) : null;
        if (strSubstring != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring);
        }
        return null;
    }
}
