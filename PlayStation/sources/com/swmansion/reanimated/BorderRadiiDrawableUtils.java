package com.swmansion.reanimated;

import android.graphics.Rect;
import android.view.View;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.LengthPercentage;

/* JADX INFO: loaded from: classes2.dex */
public class BorderRadiiDrawableUtils {
    public static ReactNativeUtils.BorderRadii getBorderRadii(View view) {
        return new ReactNativeUtils.BorderRadii(getRadiusForCorner(view, K6.d.BORDER_RADIUS, 0.0f), getRadiusForCorner(view, K6.d.BORDER_TOP_LEFT_RADIUS, Float.NaN), getRadiusForCorner(view, K6.d.BORDER_TOP_RIGHT_RADIUS, Float.NaN), getRadiusForCorner(view, K6.d.BORDER_BOTTOM_LEFT_RADIUS, Float.NaN), getRadiusForCorner(view, K6.d.BORDER_BOTTOM_RIGHT_RADIUS, Float.NaN));
    }

    private static float getRadiusForCorner(View view, K6.d dVar, float f10) {
        LengthPercentage lengthPercentageJ = C1941a.j(view, dVar);
        if (lengthPercentageJ == null) {
            return f10;
        }
        Rect bounds = view.getBackground().getBounds();
        return lengthPercentageJ.b(bounds.width(), bounds.height()).c().getHorizontal();
    }
}
