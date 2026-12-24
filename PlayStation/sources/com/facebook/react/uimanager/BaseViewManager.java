package com.facebook.react.uimanager;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.C1382f0;
import com.facebook.react.C1934n;
import com.facebook.react.C1937q;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.T;
import com.playstation.ssowebview.SsoWebViewManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseViewManager<T extends View, C extends T> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final X.a sMatrixDecompositionContext = new X.a();
    private static final double[] sTransformDecompositionArray = new double[16];

    private static class a {
        public static void a(View view, ReadableArray readableArray, Boolean bool) {
            Paint paint;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                view.setRenderEffect(null);
            }
            if (readableArray == null) {
                paint = null;
            } else if (J.t(readableArray)) {
                paint = new Paint();
                paint.setColorFilter(J.v(readableArray));
            } else {
                if (i10 >= 31) {
                    view.setRenderEffect(J.w(readableArray));
                }
                paint = null;
            }
            if (paint == null) {
                view.setLayerType((bool == null || !bool.booleanValue()) ? 0 : 2, null);
            } else {
                view.setLayerType(2, paint);
            }
        }
    }

    public BaseViewManager() {
        super(null);
    }

    private void logUnsupportedPropertyWarning(String str) {
        M4.a.L("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static float sanitizeFloatPropertyValue(float f10) {
        if (f10 >= -3.4028235E38f && f10 <= Float.MAX_VALUE) {
            return f10;
        }
        if (f10 < -3.4028235E38f || f10 == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f10 > Float.MAX_VALUE || f10 == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f10)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f10);
    }

    private static void setPointerEventsFlag(View view, com.facebook.react.uimanager.events.m.b bVar, boolean z10) {
        Integer num = (Integer) view.getTag(C1934n.f24966q);
        int iIntValue = num != null ? num.intValue() : 0;
        int iOrdinal = 1 << bVar.ordinal();
        view.setTag(C1934n.f24966q, Integer.valueOf(z10 ? iOrdinal | iIntValue : (~iOrdinal) & iIntValue));
    }

    private void updateViewAccessibility(T t10) {
        C1954g0.k0(t10, t10.isFocusable(), t10.getImportantForAccessibility());
    }

    private void updateViewContentDescription(T t10) {
        Dynamic dynamic;
        String str = (String) t10.getTag(C1934n.f24954e);
        ReadableMap readableMap = (ReadableMap) t10.getTag(C1934n.f24957h);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t10.getTag(C1934n.f24959j);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(strNextKey);
                if (strNextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t10.getContext().getString(C1937q.f24986E));
                } else if (strNextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t10.getContext().getString(C1937q.f24985D));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.size() > 0) {
            t10.setContentDescription(TextUtils.join(", ", arrayList));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        d6.d.a aVarB = p058d6.d.a().b("topPointerCancel", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onPointerCancel", "captured", "onPointerCancelCapture"))).b("topPointerDown", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onPointerDown", "captured", "onPointerDownCapture")));
        Boolean bool = Boolean.TRUE;
        exportedCustomDirectEventTypeConstants.putAll(aVarB.b("topPointerEnter", p058d6.d.d("phasedRegistrationNames", p058d6.d.f("bubbled", "onPointerEnter", "captured", "onPointerEnterCapture", "skipBubbling", bool))).b("topPointerLeave", p058d6.d.d("phasedRegistrationNames", p058d6.d.f("bubbled", "onPointerLeave", "captured", "onPointerLeaveCapture", "skipBubbling", bool))).b("topPointerMove", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onPointerMove", "captured", "onPointerMoveCapture"))).b("topPointerUp", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onPointerUp", "captured", "onPointerUpCapture"))).b("topPointerOut", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onPointerOut", "captured", "onPointerOutCapture"))).b("topPointerOver", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onPointerOver", "captured", "onPointerOverCapture"))).b("topClick", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onClick", "captured", "onClickCapture"))).a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(p058d6.d.a().b("topAccessibilityAction", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onAccessibilityAction")).a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void onAfterUpdateTransaction(T t10) {
        super.onAfterUpdateTransaction(t10);
        updateViewAccessibility(t10);
        Boolean bool = (Boolean) t10.getTag(C1934n.f24963n);
        if (bool != null && bool.booleanValue()) {
            t10.addOnLayoutChangeListener(this);
            setTransformProperty(t10, (ReadableArray) t10.getTag(C1934n.f24945C), (ReadableArray) t10.getTag(C1934n.f24946D));
            t10.setTag(C1934n.f24963n, Boolean.FALSE);
        }
        a.a(t10, (ReadableArray) t10.getTag(C1934n.f24961l), (Boolean) t10.getTag(C1934n.f24947E));
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i16 - i14;
        int i19 = i12 - i10;
        if (i13 - i11 == i17 - i15 && i19 == i18) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(C1934n.f24946D);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(C1934n.f24945C);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T prepareToRecycleView(D0 d10, T t10) {
        t10.setTag(null);
        t10.setTag(C1934n.f24966q, null);
        t10.setTag(C1934n.f24967r, null);
        t10.setTag(C1934n.f24949G, null);
        t10.setTag(C1934n.f24964o, null);
        t10.setTag(C1934n.f24954e, null);
        t10.setTag(C1934n.f24953d, null);
        t10.setTag(C1934n.f24956g, null);
        t10.setTag(C1934n.f24957h, null);
        t10.setTag(C1934n.f24950a, null);
        t10.setTag(C1934n.f24959j, null);
        t10.setTag(C1934n.f24958i, null);
        setTransformProperty(t10, null, null);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            return null;
        }
        t10.resetPivot();
        t10.setTop(0);
        t10.setBottom(0);
        t10.setLeft(0);
        t10.setRight(0);
        t10.setElevation(0.0f);
        if (i10 >= 29) {
            t10.setAnimationMatrix(null);
        }
        t10.setTag(C1934n.f24945C, null);
        t10.setTag(C1934n.f24946D, null);
        t10.setTag(C1934n.f24963n, null);
        t10.removeOnLayoutChangeListener(this);
        t10.setTag(C1934n.f24947E, null);
        t10.setTag(C1934n.f24961l, null);
        t10.setTag(C1934n.f24965p, null);
        a.a(t10, null, null);
        if (i10 >= 28) {
            t10.setOutlineAmbientShadowColor(-16777216);
            t10.setOutlineSpotShadowColor(-16777216);
        }
        t10.setNextFocusDownId(-1);
        t10.setNextFocusForwardId(-1);
        t10.setNextFocusRightId(-1);
        t10.setNextFocusUpId(-1);
        t10.setFocusable(false);
        t10.setFocusableInTouchMode(false);
        t10.setElevation(0.0f);
        t10.setAlpha(1.0f);
        setPadding(t10, 0, 0, 0, 0);
        t10.setForeground(null);
        return t10;
    }

    @F6.a(name = "accessibilityActions")
    public void setAccessibilityActions(T t10, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t10.setTag(C1934n.f24950a, readableArray);
    }

    @F6.a(name = "accessibilityCollection")
    public void setAccessibilityCollection(T t10, ReadableMap readableMap) {
        t10.setTag(C1934n.f24951b, readableMap);
    }

    @F6.a(name = "accessibilityCollectionItem")
    public void setAccessibilityCollectionItem(T t10, ReadableMap readableMap) {
        t10.setTag(C1934n.f24952c, readableMap);
    }

    @F6.a(name = "accessibilityHint")
    public void setAccessibilityHint(T t10, String str) {
        t10.setTag(C1934n.f24953d, str);
        updateViewContentDescription(t10);
    }

    @F6.a(name = "accessibilityLabel")
    public void setAccessibilityLabel(T t10, String str) {
        t10.setTag(C1934n.f24954e, str);
        updateViewContentDescription(t10);
    }

    @F6.a(name = "accessibilityLabelledBy")
    public void setAccessibilityLabelledBy(T t10, Dynamic dynamic) {
        if (dynamic.isNull()) {
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t10.setTag(C1934n.f24964o, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            t10.setTag(C1934n.f24964o, dynamic.asArray().getString(0));
        }
    }

    @F6.a(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(T t10, String str) {
        if (str == null || str.equals("none")) {
            C1382f0.p0(t10, 0);
        } else if (str.equals("polite")) {
            C1382f0.p0(t10, 1);
        } else if (str.equals("assertive")) {
            C1382f0.p0(t10, 2);
        }
    }

    @F6.a(name = "accessibilityRole")
    public void setAccessibilityRole(T t10, String str) {
        if (str == null) {
            t10.setTag(C1934n.f24956g, null);
        } else {
            t10.setTag(C1934n.f24956g, C1954g0.e.e(str));
        }
    }

    @F6.a(name = "accessibilityValue")
    public void setAccessibilityValue(T t10, ReadableMap readableMap) {
        if (readableMap == null) {
            t10.setTag(C1934n.f24959j, null);
            t10.setContentDescription(null);
        } else {
            t10.setTag(C1934n.f24959j, readableMap);
            if (readableMap.hasKey("text")) {
                updateViewContentDescription(t10);
            }
        }
    }

    @F6.a(customType = "Color", defaultInt = 0, name = "backgroundColor")
    public void setBackgroundColor(T t10, int i10) {
        C1941a.o(t10, Integer.valueOf(i10));
    }

    public void setBorderBottomLeftRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_BOTTOM_LEFT_RADIUS);
    }

    public void setBorderBottomRightRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_BOTTOM_RIGHT_RADIUS);
    }

    public void setBorderRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_RADIUS);
    }

    public void setBorderTopLeftRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_TOP_LEFT_RADIUS);
    }

    public void setBorderTopRightRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_TOP_RIGHT_RADIUS);
    }

    @F6.a(customType = "BoxShadow", name = "boxShadow")
    public void setBoxShadow(T t10, ReadableArray readableArray) {
        C1941a.u(t10, readableArray);
    }

    @F6.a(name = "onClick")
    public void setClick(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.CLICK, z10);
    }

    @F6.a(name = "onClickCapture")
    public void setClickCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.CLICK_CAPTURE, z10);
    }

    @F6.a(name = "elevation")
    public void setElevation(T t10, float f10) {
        C1382f0.v0(t10, C1950e0.h(f10));
    }

    @F6.a(customType = "Filter", name = "filter")
    public void setFilter(T t10, ReadableArray readableArray) {
        if (G6.a.c(t10) == 2) {
            t10.setTag(C1934n.f24961l, readableArray);
        }
    }

    @F6.a(name = "importantForAccessibility")
    public void setImportantForAccessibility(T t10, String str) {
        if (str == null || str.equals("auto")) {
            C1382f0.w0(t10, 0);
            return;
        }
        if (str.equals("yes")) {
            C1382f0.w0(t10, 1);
        } else if (str.equals("no")) {
            C1382f0.w0(t10, 2);
        } else if (str.equals("no-hide-descendants")) {
            C1382f0.w0(t10, 4);
        }
    }

    @F6.a(name = "mixBlendMode")
    public void setMixBlendMode(T t10, String str) {
        if (G6.a.c(t10) == 2) {
            t10.setTag(C1934n.f24965p, C1982v.b(str));
            if (t10.getParent() instanceof View) {
                ((View) t10.getParent()).invalidate();
            }
        }
    }

    @F6.a(name = "nativeID")
    public void setNativeId(T t10, String str) {
        t10.setTag(C1934n.f24949G, str);
        L6.a.c(t10);
    }

    @F6.a(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(T t10, float f10) {
        t10.setAlpha(f10);
    }

    @F6.a(customType = "Color", name = "outlineColor")
    public void setOutlineColor(T t10, Integer num) {
        C1941a.x(t10, num);
    }

    @F6.a(name = "outlineOffset")
    public void setOutlineOffset(T t10, float f10) {
        C1941a.y(t10, f10);
    }

    @F6.a(name = "outlineStyle")
    public void setOutlineStyle(T t10, String str) {
        C1941a.z(t10, str == null ? null : K6.n.d(str));
    }

    @F6.a(name = "outlineWidth")
    public void setOutlineWidth(T t10, float f10) {
        C1941a.A(t10, f10);
    }

    @F6.a(name = "onPointerEnter")
    public void setPointerEnter(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.ENTER, z10);
    }

    @F6.a(name = "onPointerEnterCapture")
    public void setPointerEnterCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.ENTER_CAPTURE, z10);
    }

    @F6.a(name = "onPointerLeave")
    public void setPointerLeave(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.LEAVE, z10);
    }

    @F6.a(name = "onPointerLeaveCapture")
    public void setPointerLeaveCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.LEAVE_CAPTURE, z10);
    }

    @F6.a(name = "onPointerMove")
    public void setPointerMove(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.MOVE, z10);
    }

    @F6.a(name = "onPointerMoveCapture")
    public void setPointerMoveCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.MOVE_CAPTURE, z10);
    }

    @F6.a(name = "onPointerOut")
    public void setPointerOut(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.OUT, z10);
    }

    @F6.a(name = "onPointerOutCapture")
    public void setPointerOutCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.OUT_CAPTURE, z10);
    }

    @F6.a(name = "onPointerOver")
    public void setPointerOver(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.OVER, z10);
    }

    @F6.a(name = "onPointerOverCapture")
    public void setPointerOverCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, com.facebook.react.uimanager.events.m.b.OVER_CAPTURE, z10);
    }

    @F6.a(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(T t10, boolean z10) {
        t10.setTag(C1934n.f24947E, Boolean.valueOf(z10));
    }

    @F6.a(name = "role")
    public void setRole(T t10, String str) {
        if (str == null) {
            t10.setTag(C1934n.f24944B, null);
        } else {
            t10.setTag(C1934n.f24944B, C1954g0.f.d(str));
        }
    }

    @F6.a(name = "rotation")
    @Deprecated
    public void setRotation(T t10, float f10) {
        t10.setRotation(f10);
    }

    @F6.a(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(T t10, float f10) {
        t10.setScaleX(f10);
    }

    @F6.a(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(T t10, float f10) {
        t10.setScaleY(f10);
    }

    @F6.a(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(T t10, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            t10.setOutlineAmbientShadowColor(i10);
            t10.setOutlineSpotShadowColor(i10);
        }
    }

    @F6.a(name = "testID")
    public void setTestId(T t10, String str) {
        t10.setTag(C1934n.f24967r, str);
        t10.setTag(str);
    }

    @F6.a(name = "transform")
    public void setTransform(T t10, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t10.getTag(C1934n.f24945C), readableArray)) {
            return;
        }
        t10.setTag(C1934n.f24945C, readableArray);
        t10.setTag(C1934n.f24963n, Boolean.TRUE);
    }

    @F6.a(name = "transformOrigin")
    public void setTransformOrigin(T t10, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t10.getTag(C1934n.f24946D), readableArray)) {
            return;
        }
        t10.setTag(C1934n.f24946D, readableArray);
        t10.setTag(C1934n.f24963n, Boolean.TRUE);
    }

    protected void setTransformProperty(T t10, ReadableArray readableArray, ReadableArray readableArray2) {
        if (readableArray == null) {
            t10.setTranslationX(C1950e0.h(0.0f));
            t10.setTranslationY(C1950e0.h(0.0f));
            t10.setRotation(0.0f);
            t10.setRotationX(0.0f);
            t10.setRotationY(0.0f);
            t10.setScaleX(1.0f);
            t10.setScaleY(1.0f);
            t10.setCameraDistance(0.0f);
            return;
        }
        boolean z10 = G6.a.c(t10) == 2;
        X.a aVar = sMatrixDecompositionContext;
        aVar.a();
        double[] dArr = sTransformDecompositionArray;
        G0.d(readableArray, dArr, C1950e0.f(t10.getWidth()), C1950e0.f(t10.getHeight()), readableArray2, z10);
        X.k(dArr, aVar);
        t10.setTranslationX(C1950e0.h(sanitizeFloatPropertyValue((float) aVar.translation[0])));
        t10.setTranslationY(C1950e0.h(sanitizeFloatPropertyValue((float) aVar.translation[1])));
        t10.setRotation(sanitizeFloatPropertyValue((float) aVar.rotationDegrees[2]));
        t10.setRotationX(sanitizeFloatPropertyValue((float) aVar.rotationDegrees[0]));
        t10.setRotationY(sanitizeFloatPropertyValue((float) aVar.rotationDegrees[1]));
        t10.setScaleX(sanitizeFloatPropertyValue((float) aVar.scale[0]));
        t10.setScaleY(sanitizeFloatPropertyValue((float) aVar.scale[1]));
        double[] dArr2 = aVar.perspective;
        if (dArr2.length > 2) {
            float f10 = (float) dArr2[2];
            if (f10 == 0.0f) {
                f10 = 7.8125E-4f;
            }
            float f11 = (-1.0f) / f10;
            float f12 = C1984w.c().density;
            t10.setCameraDistance(sanitizeFloatPropertyValue(f12 * f12 * f11 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
    }

    @F6.a(defaultFloat = 0.0f, name = "translateX")
    @Deprecated
    public void setTranslateX(T t10, float f10) {
        t10.setTranslationX(C1950e0.h(f10));
    }

    @F6.a(defaultFloat = 0.0f, name = "translateY")
    @Deprecated
    public void setTranslateY(T t10, float f10) {
        t10.setTranslationY(C1950e0.h(f10));
    }

    @F6.a(name = "accessibilityState")
    public void setViewState(T t10, ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t10.setTag(C1934n.f24958i, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean zIsSelected = t10.isSelected();
            boolean z10 = readableMap.getBoolean("selected");
            t10.setSelected(z10);
            if (t10.isAccessibilityFocused() && zIsSelected && !z10) {
                t10.announceForAccessibility(t10.getContext().getString(C1937q.f24987F));
            }
        } else {
            t10.setSelected(false);
        }
        t10.setTag(C1934n.f24957h, readableMap);
        if (readableMap.hasKey("disabled") && !readableMap.getBoolean("disabled")) {
            t10.setEnabled(true);
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (strNextKey.equals(STATE_BUSY) || strNextKey.equals(STATE_EXPANDED) || (strNextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t10);
                return;
            } else if (t10.isAccessibilityFocused()) {
                t10.sendAccessibilityEvent(1);
            }
        }
    }

    @F6.a(name = "zIndex")
    public void setZIndex(T t10, float f10) {
        ViewGroupManager.setViewZIndex(t10, Math.round(f10));
        ViewParent parent = t10.getParent();
        if (parent instanceof InterfaceC1985w0) {
            ((InterfaceC1985w0) parent).updateDrawingOrder();
        }
    }

    public BaseViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @F6.a(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T t10, boolean z10) {
    }

    @F6.a(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderEnd")
    public void setResponderEnd(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderGrant")
    public void setResponderGrant(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderMove")
    public void setResponderMove(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderReject")
    public void setResponderReject(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderRelease")
    public void setResponderRelease(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderStart")
    public void setResponderStart(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderTerminate")
    public void setResponderTerminate(T t10, boolean z10) {
    }

    @F6.a(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T t10, boolean z10) {
    }

    @F6.a(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T t10, boolean z10) {
    }

    @F6.a(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T t10, boolean z10) {
    }

    @F6.a(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T t10, boolean z10) {
    }

    @F6.a(name = "onTouchCancel")
    public void setTouchCancel(T t10, boolean z10) {
    }

    @F6.a(name = "onTouchEnd")
    public void setTouchEnd(T t10, boolean z10) {
    }

    @F6.a(name = "onTouchMove")
    public void setTouchMove(T t10, boolean z10) {
    }

    @F6.a(name = "onTouchStart")
    public void setTouchStart(T t10, boolean z10) {
    }
}
