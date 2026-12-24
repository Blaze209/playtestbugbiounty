package p237p2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import p037c1.S;

/* JADX INFO: compiled from: CaptionStyleCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f42281g = new a(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f42286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f42287f;

    public a(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.f42282a = i10;
        this.f42283b = i11;
        this.f42284c = i12;
        this.f42285d = i13;
        this.f42286e = i14;
        this.f42287f = typeface;
    }

    public static a a(CaptioningManager.CaptionStyle captionStyle) {
        return S.f22447a >= 21 ? b(captionStyle) : new a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    private static a b(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f42281g.f42282a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f42281g.f42283b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f42281g.f42284c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f42281g.f42285d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f42281g.f42286e, captionStyle.getTypeface());
    }
}
