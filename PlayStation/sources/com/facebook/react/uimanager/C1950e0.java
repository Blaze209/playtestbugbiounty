package com.facebook.react.uimanager;

import android.util.DisplayMetrics;
import android.util.TypedValue;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.react.uimanager.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PixelUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0007J\u0011\u0010\u0013\u001a\u00020\u0004*\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\u0011\u0010\u0015\u001a\u00020\u0004*\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/uimanager/e0;", "", "<init>", "()V", "", "value", "h", "(F)F", "", "g", "(D)F", "maxFontScale", "k", "(FF)F", "i", "f", "c", "()F", "b", "a", "", "e", "(I)F", "d", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1950e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1950e0 f25333a = new C1950e0();

    private C1950e0() {
    }

    public static final float c() {
        return C1984w.d().density;
    }

    public static final float f(float value) {
        if (Float.isNaN(value)) {
            return Float.NaN;
        }
        return value / C1984w.d().density;
    }

    public static final float g(double value) {
        return h((float) value);
    }

    public static final float h(float value) {
        if (Float.isNaN(value)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, value, C1984w.d());
    }

    public static final float i(double value) {
        return l((float) value, 0.0f, 2, null);
    }

    public static final float j(float f10) {
        return l(f10, 0.0f, 2, null);
    }

    public static final float k(float value, float maxFontScale) {
        if (Float.isNaN(value)) {
            return Float.NaN;
        }
        DisplayMetrics displayMetricsD = C1984w.d();
        float fApplyDimension = TypedValue.applyDimension(2, value, displayMetricsD);
        return maxFontScale >= 1.0f ? Math.min(fApplyDimension, value * displayMetricsD.density * maxFontScale) : fApplyDimension;
    }

    public static /* synthetic */ float l(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return k(f10, f11);
    }

    public final float a(double d10) {
        return h((float) d10);
    }

    public final float b(float f10) {
        return h(f10);
    }

    public final float d(float f10) {
        return f(f10);
    }

    public final float e(int i10) {
        return f(i10);
    }
}
