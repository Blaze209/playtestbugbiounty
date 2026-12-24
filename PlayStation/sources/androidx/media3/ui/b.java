package androidx.media3.ui;

import android.graphics.Color;
import p037c1.S;

/* JADX INFO: compiled from: HtmlUtils.java */
/* JADX INFO: loaded from: classes.dex */
final class b {
    public static String a(String str) {
        return "." + str + ",." + str + " *";
    }

    public static String b(int i10) {
        return S.K("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Double.valueOf(((double) Color.alpha(i10)) / 255.0d));
    }
}
