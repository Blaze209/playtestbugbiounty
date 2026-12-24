package T6;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShadowStyleSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LT6/p;", "Landroid/text/style/CharacterStyle;", "LT6/j;", "", "dx", "dy", "radius", "", "color", "<init>", "(FFFI)V", "Landroid/text/TextPaint;", "textPaint", "Lqc/E;", "updateDrawState", "(Landroid/text/TextPaint;)V", "q", "F", "u", "v", "w", "I", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p extends CharacterStyle implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final float dx;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final float dy;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int color;

    public p(float f10, float f11, float f12, int i10) {
        this.dx = f10;
        this.dy = f11;
        this.radius = f12;
        this.color = i10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        kotlin.jvm.internal.l.g(textPaint, "textPaint");
        textPaint.setShadowLayer(this.radius, this.dx, this.dy, this.color);
    }
}
