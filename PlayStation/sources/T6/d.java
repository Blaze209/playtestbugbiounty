package T6;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;

/* JADX INFO: compiled from: LegacyLineHeightSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JA\u0010\u0011\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LT6/d;", "Landroid/text/style/LineHeightSpan;", "LT6/j;", "", Snapshot.HEIGHT, "<init>", "(F)V", "", "text", "", "start", "end", "spanstartv", "v", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "Lqc/E;", "chooseHeight", "(Ljava/lang/CharSequence;IIIILandroid/graphics/Paint$FontMetricsInt;)V", "q", "I", "getLineHeight", "()I", "lineHeight", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements LineHeightSpan, j {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int lineHeight;

    public d(float f10) {
        this.lineHeight = (int) Math.ceil(f10);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int start, int end, int spanstartv, int v10, Paint.FontMetricsInt fm) {
        kotlin.jvm.internal.l.g(fm, "fm");
        int i10 = fm.descent;
        int i11 = this.lineHeight;
        if (i10 > i11) {
            int iMin = (int) Math.min(i11, i10);
            fm.descent = iMin;
            fm.bottom = iMin;
            fm.ascent = 0;
            fm.top = 0;
            return;
        }
        int i12 = fm.ascent;
        if ((-i12) + i10 > i11) {
            fm.bottom = i10;
            int i13 = (-i11) + i10;
            fm.ascent = i13;
            fm.top = i13;
            return;
        }
        int i14 = fm.bottom;
        if ((-i12) + i14 > i11) {
            fm.top = i12;
            fm.bottom = i12 + i11;
            return;
        }
        int i15 = fm.top;
        if ((-i15) + i14 > i11) {
            fm.top = i14 - i11;
            return;
        }
        double d10 = (i11 - ((-i15) + i14)) / 2.0f;
        int iCeil = (int) (i15 - ((float) Math.ceil(d10)));
        int iFloor = (int) (fm.bottom + ((float) Math.floor(d10)));
        fm.top = iCeil;
        fm.ascent = iCeil;
        fm.descent = iFloor;
        fm.bottom = iFloor;
    }
}
