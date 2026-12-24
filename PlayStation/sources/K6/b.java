package K6;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BorderColors.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u0088\u0001\u0004\u0092\u0001\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¨\u0006\r"}, d2 = {"LK6/b;", "", "", "", "edgeColors", "a", "([Ljava/lang/Integer;)[Ljava/lang/Integer;", "layoutDirection", "Landroid/content/Context;", "context", "LK6/h;", "c", "([Ljava/lang/Integer;ILandroid/content/Context;)LK6/h;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static Integer[] a(Integer[] edgeColors) {
        kotlin.jvm.internal.l.g(edgeColors, "edgeColors");
        return edgeColors;
    }

    public static /* synthetic */ Integer[] b(Integer[] numArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            numArr = new Integer[m.values().length];
        }
        return a(numArr);
    }

    public static final ColorEdges c(Integer[] numArr, int i10, Context context) {
        ColorEdges colorEdges;
        kotlin.jvm.internal.l.g(context, "context");
        int iIntValue = -16777216;
        if (i10 == 0) {
            Integer num = numArr[m.START.ordinal()];
            int iIntValue2 = (num == null && (num = numArr[m.LEFT.ordinal()]) == null && (num = numArr[m.HORIZONTAL.ordinal()]) == null && (num = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num.intValue();
            Integer num2 = numArr[m.BLOCK_START.ordinal()];
            int iIntValue3 = (num2 == null && (num2 = numArr[m.TOP.ordinal()]) == null && (num2 = numArr[m.BLOCK.ordinal()]) == null && (num2 = numArr[m.VERTICAL.ordinal()]) == null && (num2 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num2.intValue();
            Integer num3 = numArr[m.END.ordinal()];
            int iIntValue4 = (num3 == null && (num3 = numArr[m.RIGHT.ordinal()]) == null && (num3 = numArr[m.HORIZONTAL.ordinal()]) == null && (num3 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num3.intValue();
            Integer num4 = numArr[m.BLOCK_END.ordinal()];
            if (num4 == null && (num4 = numArr[m.BOTTOM.ordinal()]) == null && (num4 = numArr[m.BLOCK.ordinal()]) == null && (num4 = numArr[m.VERTICAL.ordinal()]) == null) {
                Integer num5 = numArr[m.ALL.ordinal()];
                if (num5 != null) {
                    iIntValue = num5.intValue();
                }
            } else {
                iIntValue = num4.intValue();
            }
            colorEdges = new ColorEdges(iIntValue2, iIntValue3, iIntValue4, iIntValue);
        } else {
            if (i10 != 1) {
                throw new IllegalArgumentException("Expected resolved layout direction");
            }
            if (com.facebook.react.modules.i18nmanager.a.INSTANCE.a().d(context)) {
                Integer num6 = numArr[m.END.ordinal()];
                int iIntValue5 = (num6 == null && (num6 = numArr[m.RIGHT.ordinal()]) == null && (num6 = numArr[m.HORIZONTAL.ordinal()]) == null && (num6 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num6.intValue();
                Integer num7 = numArr[m.BLOCK_START.ordinal()];
                int iIntValue6 = (num7 == null && (num7 = numArr[m.TOP.ordinal()]) == null && (num7 = numArr[m.BLOCK.ordinal()]) == null && (num7 = numArr[m.VERTICAL.ordinal()]) == null && (num7 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num7.intValue();
                Integer num8 = numArr[m.START.ordinal()];
                int iIntValue7 = (num8 == null && (num8 = numArr[m.LEFT.ordinal()]) == null && (num8 = numArr[m.HORIZONTAL.ordinal()]) == null && (num8 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num8.intValue();
                Integer num9 = numArr[m.BLOCK_END.ordinal()];
                if (num9 == null && (num9 = numArr[m.BOTTOM.ordinal()]) == null && (num9 = numArr[m.BLOCK.ordinal()]) == null && (num9 = numArr[m.VERTICAL.ordinal()]) == null) {
                    Integer num10 = numArr[m.ALL.ordinal()];
                    if (num10 != null) {
                        iIntValue = num10.intValue();
                    }
                } else {
                    iIntValue = num9.intValue();
                }
                colorEdges = new ColorEdges(iIntValue5, iIntValue6, iIntValue7, iIntValue);
            } else {
                Integer num11 = numArr[m.END.ordinal()];
                int iIntValue8 = (num11 == null && (num11 = numArr[m.LEFT.ordinal()]) == null && (num11 = numArr[m.HORIZONTAL.ordinal()]) == null && (num11 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num11.intValue();
                Integer num12 = numArr[m.BLOCK_START.ordinal()];
                int iIntValue9 = (num12 == null && (num12 = numArr[m.TOP.ordinal()]) == null && (num12 = numArr[m.BLOCK.ordinal()]) == null && (num12 = numArr[m.VERTICAL.ordinal()]) == null && (num12 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num12.intValue();
                Integer num13 = numArr[m.START.ordinal()];
                int iIntValue10 = (num13 == null && (num13 = numArr[m.RIGHT.ordinal()]) == null && (num13 = numArr[m.HORIZONTAL.ordinal()]) == null && (num13 = numArr[m.ALL.ordinal()]) == null) ? -16777216 : num13.intValue();
                Integer num14 = numArr[m.BLOCK_END.ordinal()];
                if (num14 == null && (num14 = numArr[m.BOTTOM.ordinal()]) == null && (num14 = numArr[m.BLOCK.ordinal()]) == null && (num14 = numArr[m.VERTICAL.ordinal()]) == null) {
                    Integer num15 = numArr[m.ALL.ordinal()];
                    if (num15 != null) {
                        iIntValue = num15.intValue();
                    }
                } else {
                    iIntValue = num14.intValue();
                }
                colorEdges = new ColorEdges(iIntValue8, iIntValue9, iIntValue10, iIntValue);
            }
        }
        return colorEdges;
    }
}
