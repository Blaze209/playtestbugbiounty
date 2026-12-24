package M0;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.emoji2.text.o;
import p340w0.f;

/* JADX INFO: compiled from: EmojiSpan.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ReplacementSpan {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o f5758u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint.FontMetricsInt f5757q = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private short f5759v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private short f5760w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f5761x = 1.0f;

    c(o oVar) {
        f.h(oVar, "rasterizer cannot be null");
        this.f5758u = oVar;
    }

    public final o a() {
        return this.f5758u;
    }

    final int b() {
        return this.f5759v;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f5757q);
        Paint.FontMetricsInt fontMetricsInt2 = this.f5757q;
        this.f5761x = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f5758u.e();
        this.f5760w = (short) (this.f5758u.e() * this.f5761x);
        short sI = (short) (this.f5758u.i() * this.f5761x);
        this.f5759v = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f5757q;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
