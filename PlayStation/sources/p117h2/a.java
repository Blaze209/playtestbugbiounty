package p117h2;

import S8.b;
import android.text.TextUtils;
import p037c1.C1774a;

/* JADX INFO: compiled from: SsaDialogueFormat.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35432e;

    private a(int i10, int i11, int i12, int i13, int i14) {
        this.f35428a = i10;
        this.f35429b = i11;
        this.f35430c = i12;
        this.f35431d = i13;
        this.f35432e = i14;
    }

    public static a a(String str) {
        C1774a.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            String strE = b.e(strArrSplit[i14].trim());
            strE.hashCode();
            switch (strE) {
                case "end":
                    i11 = i14;
                    break;
                case "text":
                    i13 = i14;
                    break;
                case "start":
                    i10 = i14;
                    break;
                case "style":
                    i12 = i14;
                    break;
            }
        }
        if (i10 == -1 || i11 == -1 || i13 == -1) {
            return null;
        }
        return new a(i10, i11, i12, i13, strArrSplit.length);
    }
}
