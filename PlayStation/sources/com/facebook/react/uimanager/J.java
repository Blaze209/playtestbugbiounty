package com.facebook.react.uimanager;

import android.annotation.TargetApi;
import android.graphics.BlendMode;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FilterHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\tJ!\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\tJ9\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\tJ!\u0010\u001c\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\tJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\tJ!\u0010\u001e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\tJ!\u0010\u001f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010\tJ!\u0010 \u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010\tJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020*2\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010\u001aJ\u0017\u0010.\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u001aJ\u0017\u0010/\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u0010\u001aJ\u0017\u00100\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u0010\u001aJ\u0017\u00101\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u001aJ\u0017\u00102\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u0010\u001aJ\u0017\u00103\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u0010\u001aJ#\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00182\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/facebook/react/uimanager/J;", "", "<init>", "()V", "", "sigma", "Landroid/graphics/RenderEffect;", "chainedEffects", "a", "(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;", "amount", "c", "o", "offsetX", "offsetY", "blurRadius", "", "color", "g", "(FFFILandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;", "Lcom/facebook/react/bridge/ReadableMap;", "filterValues", "u", "(Lcom/facebook/react/bridge/ReadableMap;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;", "Landroid/graphics/ColorMatrix;", "n", "(F)Landroid/graphics/ColorMatrix;", "f", "i", "s", "q", "k", "m", "x", "(F)F", "Lcom/facebook/react/bridge/ReadableArray;", "filters", "w", "(Lcom/facebook/react/bridge/ReadableArray;)Landroid/graphics/RenderEffect;", "Landroid/graphics/ColorMatrixColorFilter;", "v", "(Lcom/facebook/react/bridge/ReadableArray;)Landroid/graphics/ColorMatrixColorFilter;", "", "t", "(Lcom/facebook/react/bridge/ReadableArray;)Z", "b", "e", "h", "r", "p", "j", "l", "colorMatrix", "d", "(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@TargetApi(31)
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f25130a = new J();

    private J() {
    }

    private final ColorMatrix b(float amount) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(amount, amount, amount, 1.0f);
        return colorMatrix;
    }

    private final RenderEffect d(ColorMatrix colorMatrix, RenderEffect chainedEffects) {
        if (chainedEffects == null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            kotlin.jvm.internal.l.d(renderEffectCreateColorFilterEffect);
            return renderEffectCreateColorFilterEffect;
        }
        RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), chainedEffects);
        kotlin.jvm.internal.l.d(renderEffectCreateColorFilterEffect2);
        return renderEffectCreateColorFilterEffect2;
    }

    private final ColorMatrix e(float amount) {
        float f10 = 255 * ((-(amount / 2.0f)) + 0.5f);
        return new ColorMatrix(new float[]{amount, 0.0f, 0.0f, 0.0f, f10, 0.0f, amount, 0.0f, 0.0f, f10, 0.0f, 0.0f, amount, 0.0f, f10, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    private final ColorMatrix h(float amount) {
        float f10 = 1 - amount;
        float f11 = 0.7152f - (f10 * 0.7152f);
        float f12 = 0.0722f - (f10 * 0.0722f);
        float f13 = 0.2126f - (f10 * 0.2126f);
        return new ColorMatrix(new float[]{(0.7874f * f10) + 0.2126f, f11, f12, 0.0f, 0.0f, f13, (0.2848f * f10) + 0.7152f, f12, 0.0f, 0.0f, f13, f11, (f10 * 0.9278f) + 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    private final ColorMatrix j(float amount) {
        double radians = Math.toRadians(amount);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f10 = 0.715f - (fCos * 0.715f);
        float f11 = fSin * 0.715f;
        float f12 = 0.072f - (fCos * 0.072f);
        float f13 = 0.213f - (fCos * 0.213f);
        return new ColorMatrix(new float[]{((fCos * 0.787f) + 0.213f) - (fSin * 0.213f), f10 - f11, (fSin * 0.928f) + f12, 0.0f, 0.0f, (0.143f * fSin) + f13, (0.285f * fCos) + 0.715f + (0.14f * fSin), f12 - (0.283f * fSin), 0.0f, 0.0f, f13 - (0.787f * fSin), f10 + f11, (fCos * 0.928f) + 0.072f + (fSin * 0.072f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    private final ColorMatrix l(float amount) {
        float f10 = 1 - (2 * amount);
        float f11 = amount * 255;
        return new ColorMatrix(new float[]{f10, 0.0f, 0.0f, 0.0f, f11, 0.0f, f10, 0.0f, 0.0f, f11, 0.0f, 0.0f, f10, 0.0f, f11, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    private final ColorMatrix p(float amount) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(amount);
        return colorMatrix;
    }

    private final ColorMatrix r(float amount) {
        float f10 = 1 - amount;
        return new ColorMatrix(new float[]{(0.607f * f10) + 0.393f, 0.769f - (f10 * 0.769f), 0.189f - (f10 * 0.189f), 0.0f, 0.0f, 0.349f - (f10 * 0.349f), (0.314f * f10) + 0.686f, 0.168f - (f10 * 0.168f), 0.0f, 0.0f, 0.272f - (f10 * 0.272f), 0.534f - (f10 * 0.534f), (f10 * 0.869f) + 0.131f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static final boolean t(ReadableArray filters) {
        if (filters == null || filters.size() == 0) {
            return false;
        }
        int size = filters.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = filters.getMap(i10);
            kotlin.jvm.internal.l.d(map);
            String key = map.getEntryIterator().next().getKey();
            if (kotlin.jvm.internal.l.c(key, "blur") || kotlin.jvm.internal.l.c(key, "dropShadow")) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ColorMatrixColorFilter v(ReadableArray filters) {
        ColorMatrix colorMatrixP;
        if (filters == null) {
            return null;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        int size = filters.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = filters.getMap(i10);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            Object value = next.getValue();
            kotlin.jvm.internal.l.e(value, "null cannot be cast to non-null type kotlin.Double");
            float fDoubleValue = (float) ((Double) value).doubleValue();
            switch (key.hashCode()) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.p(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                case -1267206133:
                    if (!key.equals("opacity")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.n(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                case -1183703082:
                    if (!key.equals("invert")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.l(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                case -905411385:
                    if (!key.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.h(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                case -566947070:
                    if (!key.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.e(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                case 109324790:
                    if (!key.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.r(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                case 648162385:
                    if (!key.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.b(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + key);
                    }
                    colorMatrixP = f25130a.j(fDoubleValue);
                    colorMatrix.preConcat(colorMatrixP);
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid color matrix filter: " + key);
            }
        }
        return new ColorMatrixColorFilter(colorMatrix);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final RenderEffect w(ReadableArray filters) {
        RenderEffect renderEffectQ = null;
        if (filters == null) {
            return null;
        }
        int size = filters.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = filters.getMap(i10);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            switch (key.hashCode()) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j10 = f25130a;
                    Object value = next.getValue();
                    kotlin.jvm.internal.l.e(value, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j10.q((float) ((Double) value).doubleValue(), renderEffectQ);
                    break;
                    break;
                case -1267206133:
                    if (!key.equals("opacity")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j11 = f25130a;
                    Object value2 = next.getValue();
                    kotlin.jvm.internal.l.e(value2, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j11.o((float) ((Double) value2).doubleValue(), renderEffectQ);
                    break;
                    break;
                case -1183703082:
                    if (!key.equals("invert")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j12 = f25130a;
                    Object value3 = next.getValue();
                    kotlin.jvm.internal.l.e(value3, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j12.m((float) ((Double) value3).doubleValue(), renderEffectQ);
                    break;
                    break;
                case -905411385:
                    if (!key.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j13 = f25130a;
                    Object value4 = next.getValue();
                    kotlin.jvm.internal.l.e(value4, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j13.i((float) ((Double) value4).doubleValue(), renderEffectQ);
                    break;
                    break;
                case -566947070:
                    if (!key.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j14 = f25130a;
                    Object value5 = next.getValue();
                    kotlin.jvm.internal.l.e(value5, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j14.f((float) ((Double) value5).doubleValue(), renderEffectQ);
                    break;
                    break;
                case 3027047:
                    if (!key.equals("blur")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j15 = f25130a;
                    Object value6 = next.getValue();
                    kotlin.jvm.internal.l.e(value6, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j15.a((float) ((Double) value6).doubleValue(), renderEffectQ);
                    break;
                    break;
                case 109324790:
                    if (!key.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j16 = f25130a;
                    Object value7 = next.getValue();
                    kotlin.jvm.internal.l.e(value7, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j16.s((float) ((Double) value7).doubleValue(), renderEffectQ);
                    break;
                    break;
                case 648162385:
                    if (!key.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j17 = f25130a;
                    Object value8 = next.getValue();
                    kotlin.jvm.internal.l.e(value8, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j17.c((float) ((Double) value8).doubleValue(), renderEffectQ);
                    break;
                    break;
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j18 = f25130a;
                    Object value9 = next.getValue();
                    kotlin.jvm.internal.l.e(value9, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectQ = j18.k((float) ((Double) value9).doubleValue(), renderEffectQ);
                    break;
                    break;
                case 906978543:
                    if (!key.equals("dropShadow")) {
                        throw new IllegalArgumentException("Invalid filter name: " + key);
                    }
                    J j19 = f25130a;
                    Object value10 = next.getValue();
                    kotlin.jvm.internal.l.e(value10, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                    renderEffectQ = j19.u((ReadableMap) value10, renderEffectQ);
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid filter name: " + key);
            }
        }
        return renderEffectQ;
    }

    public final RenderEffect a(float sigma, RenderEffect chainedEffects) {
        if (sigma <= 0.5d) {
            return null;
        }
        float fX = x(sigma);
        return chainedEffects == null ? RenderEffect.createBlurEffect(fX, fX, Shader.TileMode.DECAL) : RenderEffect.createBlurEffect(fX, fX, chainedEffects, Shader.TileMode.DECAL);
    }

    public final RenderEffect c(float amount, RenderEffect chainedEffects) {
        return d(b(amount), chainedEffects);
    }

    public final RenderEffect f(float amount, RenderEffect chainedEffects) {
        return d(e(amount), chainedEffects);
    }

    public final RenderEffect g(float offsetX, float offsetY, float blurRadius, int color, RenderEffect chainedEffects) {
        RenderEffect renderEffectCreateOffsetEffect;
        RenderEffect renderEffectCreateOffsetEffect2;
        if (chainedEffects == null) {
            renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(0.0f, 0.0f);
            renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(offsetX, offsetY);
        } else {
            RenderEffect renderEffectCreateOffsetEffect3 = RenderEffect.createOffsetEffect(0.0f, 0.0f, chainedEffects);
            renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(offsetX, offsetY, chainedEffects);
            renderEffectCreateOffsetEffect2 = renderEffectCreateOffsetEffect3;
        }
        A.a();
        RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(C1986x.a(color, BlendMode.SRC_IN), renderEffectCreateOffsetEffect);
        kotlin.jvm.internal.l.f(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, renderEffectCreateColorFilterEffect, Shader.TileMode.DECAL);
        kotlin.jvm.internal.l.f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
        RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffectCreateBlurEffect, renderEffectCreateOffsetEffect2, BlendMode.SRC_OVER);
        kotlin.jvm.internal.l.f(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
        return renderEffectCreateBlendModeEffect;
    }

    public final RenderEffect i(float amount, RenderEffect chainedEffects) {
        return d(h(amount), chainedEffects);
    }

    public final RenderEffect k(float amount, RenderEffect chainedEffects) {
        return d(j(amount), chainedEffects);
    }

    public final RenderEffect m(float amount, RenderEffect chainedEffects) {
        return d(l(amount), chainedEffects);
    }

    public final ColorMatrix n(float amount) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(1.0f, 1.0f, 1.0f, amount);
        return colorMatrix;
    }

    public final RenderEffect o(float amount, RenderEffect chainedEffects) {
        return d(n(amount), chainedEffects);
    }

    public final RenderEffect q(float amount, RenderEffect chainedEffects) {
        return d(p(amount), chainedEffects);
    }

    public final RenderEffect s(float amount, RenderEffect chainedEffects) {
        return d(r(amount), chainedEffects);
    }

    public final RenderEffect u(ReadableMap filterValues, RenderEffect chainedEffects) {
        kotlin.jvm.internal.l.g(filterValues, "filterValues");
        C1950e0 c1950e0 = C1950e0.f25333a;
        return g(c1950e0.a(filterValues.getDouble("offsetX")), c1950e0.a(filterValues.getDouble("offsetY")), filterValues.hasKey("standardDeviation") ? x((float) filterValues.getDouble("standardDeviation")) : 0.0f, filterValues.hasKey("color") ? filterValues.getInt("color") : -16777216, chainedEffects);
    }

    public final float x(float sigma) {
        return (C1950e0.h(sigma) - 0.5f) / 0.57735f;
    }
}
