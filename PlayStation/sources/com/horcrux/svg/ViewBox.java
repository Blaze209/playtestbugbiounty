package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
class ViewBox {
    private static final int MOS_MEET = 0;
    private static final int MOS_NONE = 2;
    private static final int MOS_SLICE = 1;

    ViewBox() {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    static Matrix getTransform(RectF rectF, RectF rectF2, String str, int i10) {
        double dMin;
        double d10;
        double d11 = rectF.left;
        double d12 = rectF.top;
        double dWidth = rectF.width();
        double dHeight = rectF.height();
        double d13 = rectF2.left;
        double d14 = rectF2.top;
        double dWidth2 = rectF2.width();
        double dHeight2 = rectF2.height();
        double dMax = dWidth2 / dWidth;
        double d15 = dHeight2 / dHeight;
        double d16 = d13 - (d11 * dMax);
        double d17 = d14 - (d12 * d15);
        if (i10 == 2) {
            dMin = Math.min(dMax, d15);
            if (dMin > 1.0d) {
                d16 -= ((dWidth2 / dMin) - dWidth) / 2.0d;
                d10 = (dHeight2 / dMin) - dHeight;
            } else {
                d16 -= (dWidth2 - (dWidth * dMin)) / 2.0d;
                d10 = dHeight2 - (dHeight * dMin);
            }
            d17 -= d10 / 2.0d;
            d15 = dMin;
        } else {
            if (str.equals("none") || i10 != 0) {
                if (!str.equals("none") && i10 == 1) {
                    dMax = Math.max(dMax, d15);
                }
                if (str.contains("xMid")) {
                    d16 += (dWidth2 - (dWidth * dMax)) / 2.0d;
                }
                if (str.contains("xMax")) {
                    d16 += dWidth2 - (dWidth * dMax);
                }
                if (str.contains("YMid")) {
                    d17 += (dHeight2 - (dHeight * d15)) / 2.0d;
                }
                if (str.contains("YMax")) {
                    d17 += dHeight2 - (dHeight * d15);
                }
                dMin = dMax;
            } else {
                dMax = Math.min(dMax, d15);
            }
            d15 = dMax;
            if (str.contains("xMid")) {
                d16 += (dWidth2 - (dWidth * dMax)) / 2.0d;
            }
            if (str.contains("xMax")) {
                d16 += dWidth2 - (dWidth * dMax);
            }
            if (str.contains("YMid")) {
                d17 += (dHeight2 - (dHeight * d15)) / 2.0d;
            }
            if (str.contains("YMax")) {
                d17 += dHeight2 - (dHeight * d15);
            }
            dMin = dMax;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d16, (float) d17);
        matrix.preScale((float) dMin, (float) d15);
        return matrix;
    }
}
