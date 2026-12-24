package T6;

import android.text.TextPaint;
import kotlin.Metadata;

/* JADX INFO: renamed from: T6.m, reason: from toString */
/* JADX INFO: compiled from: ReactTextPaintHolderSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LT6/m;", "LT6/j;", "Landroid/text/TextPaint;", "textPaint", "<init>", "(Landroid/text/TextPaint;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "q", "Landroid/text/TextPaint;", "a", "()Landroid/text/TextPaint;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReactTextPaintHolderSpan implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextPaint textPaint;

    public ReactTextPaintHolderSpan(TextPaint textPaint) {
        kotlin.jvm.internal.l.g(textPaint, "textPaint");
        this.textPaint = textPaint;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextPaint getTextPaint() {
        return this.textPaint;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReactTextPaintHolderSpan) && kotlin.jvm.internal.l.c(this.textPaint, ((ReactTextPaintHolderSpan) other).textPaint);
    }

    public int hashCode() {
        return this.textPaint.hashCode();
    }

    public String toString() {
        return "ReactTextPaintHolderSpan(textPaint=" + this.textPaint + ")";
    }
}
