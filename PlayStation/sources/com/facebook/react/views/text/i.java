package com.facebook.react.views.text;

import T6.r;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.D;
import androidx.appcompat.widget.e0;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.InterfaceC1962k0;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.W;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: ReactTextView.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends D implements InterfaceC1962k0 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f25915N = new ViewGroup.LayoutParams(0, 0);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f25916A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f25917B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private TextUtils.TruncateAt f25918C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f25919D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f25920E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f25921F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f25922G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f25923H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f25924I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f25925J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f25926K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private K6.o f25927L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Spannable f25928M;

    /* JADX INFO: compiled from: ReactTextView.java */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((WritableMap) obj).getInt("index") - ((WritableMap) obj2).getInt("index");
        }
    }

    public i(Context context) {
        super(context);
        this.f25927L = K6.o.VISIBLE;
        t();
    }

    private ReactContext getReactContext() {
        Context context = getContext();
        return context instanceof e0 ? (ReactContext) ((e0) context).getBaseContext() : (ReactContext) context;
    }

    private void s() {
        if (!Float.isNaN(this.f25920E)) {
            setTextSize(0, this.f25920E);
        }
        if (Float.isNaN(this.f25922G)) {
            return;
        }
        super.setLetterSpacing(this.f25922G);
    }

    private void t() {
        this.f25917B = Integer.MAX_VALUE;
        this.f25919D = false;
        this.f25923H = 0;
        this.f25924I = false;
        this.f25925J = false;
        this.f25926K = false;
        this.f25918C = TextUtils.TruncateAt.END;
        this.f25920E = Float.NaN;
        this.f25921F = Float.NaN;
        this.f25922G = 0.0f;
        this.f25927L = K6.o.VISIBLE;
        this.f25928M = null;
    }

    private static WritableMap u(int i10, int i11, int i12, int i13, int i14, int i15) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (i10 == 8) {
            writableMapCreateMap.putString("visibility", "gone");
            writableMapCreateMap.putInt("index", i11);
        } else if (i10 == 0) {
            writableMapCreateMap.putString("visibility", "visible");
            writableMapCreateMap.putInt("index", i11);
            writableMapCreateMap.putDouble("left", C1950e0.f(i12));
            writableMapCreateMap.putDouble("top", C1950e0.f(i13));
            writableMapCreateMap.putDouble("right", C1950e0.f(i14));
            writableMapCreateMap.putDouble("bottom", C1950e0.f(i15));
        } else {
            writableMapCreateMap.putString("visibility", "unknown");
            writableMapCreateMap.putInt("index", i11);
        }
        return writableMapCreateMap;
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (C1382f0.M(this)) {
            C1371a c1371aL = C1382f0.l(this);
            if (c1371aL instanceof J0.a) {
                return ((J0.a) c1371aL).v(motionEvent) || super.dispatchHoverEvent(motionEvent);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    public Spannable getSpanned() {
        return this.f25928M;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f25916A && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (T6.q qVar : (T6.q[]) spanned.getSpans(0, spanned.length(), T6.q.class)) {
                if (qVar.a() == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTextIsSelectable(this.f25925J);
        if (this.f25916A && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (T6.q qVar : (T6.q[]) spanned.getSpans(0, spanned.length(), T6.q.class)) {
                qVar.c();
            }
        }
    }

    @Override // androidx.appcompat.widget.D, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f25916A && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (T6.q qVar : (T6.q[]) spanned.getSpans(0, spanned.length(), T6.q.class)) {
                qVar.d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        p196m6.c cVar = new p196m6.c("ReactTextView.onDraw");
        try {
            if (this.f25919D && getSpanned() != null && this.f25926K) {
                this.f25926K = false;
                Spannable spanned = getSpanned();
                float width = getWidth();
                com.facebook.yoga.p pVar = com.facebook.yoga.p.EXACTLY;
                o.a(spanned, width, pVar, getHeight(), pVar, this.f25921F, this.f25917B, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, getJustificationMode(), getPaint());
                setText(getSpanned());
            }
            if (this.f25927L != K6.o.VISIBLE) {
                C1941a.a(this, canvas);
            }
            super.onDraw(canvas);
            cVar.close();
        } catch (Throwable th) {
            try {
                cVar.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f25916A && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (T6.q qVar : (T6.q[]) spanned.getSpans(0, spanned.length(), T6.q.class)) {
                qVar.e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    @Override // androidx.appcompat.widget.D, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        r[] rVarArr;
        int i14;
        int i15;
        Spanned spanned;
        int lineRight;
        float lineWidth;
        int id2 = getId();
        if (!(getText() instanceof Spanned) || G6.a.a(id2) == 2) {
            return;
        }
        UIManagerModule uIManagerModule = (UIManagerModule) p009a6.a.c((UIManagerModule) getReactContext().getNativeModule(UIManagerModule.class));
        Spanned spanned2 = (Spanned) getText();
        Layout layout = getLayout();
        if (layout == null) {
            return;
        }
        r[] rVarArr2 = (r[]) spanned2.getSpans(0, spanned2.length(), r.class);
        ArrayList arrayList = this.f25924I ? new ArrayList(rVarArr2.length) : null;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        int length = rVarArr2.length;
        int i18 = 0;
        while (i18 < length) {
            r rVar = rVarArr2[i18];
            View viewResolveView = uIManagerModule.resolveView(rVar.getReactTag());
            int spanStart = spanned2.getSpanStart(rVar);
            int lineForOffset = layout.getLineForOffset(spanStart);
            if ((layout.getEllipsisCount(lineForOffset) <= 0 || spanStart < layout.getLineStart(lineForOffset) + layout.getEllipsisStart(lineForOffset)) && lineForOffset < this.f25917B && spanStart < layout.getLineEnd(lineForOffset)) {
                int i19 = rVar.getCom.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String();
                int i20 = rVar.getCom.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String();
                rVarArr = rVarArr2;
                boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
                i14 = length;
                i15 = id2;
                boolean z11 = layout.getParagraphDirection(lineForOffset) == -1;
                if (spanStart == spanned2.length() - 1) {
                    if (spanned2.length() > 0) {
                        spanned = spanned2;
                        if (spanned2.charAt(layout.getLineEnd(lineForOffset) - 1) == '\n') {
                            lineWidth = layout.getLineMax(lineForOffset);
                        }
                        if (z11) {
                            lineRight = i16 - ((int) lineWidth);
                        } else {
                            lineRight = (int) layout.getLineRight(lineForOffset);
                            lineRight -= i19;
                        }
                    } else {
                        spanned = spanned2;
                    }
                    lineWidth = layout.getLineWidth(lineForOffset);
                    if (z11) {
                        lineRight = i16 - ((int) lineWidth);
                    } else {
                        lineRight = (int) layout.getLineRight(lineForOffset);
                        lineRight -= i19;
                    }
                } else {
                    spanned = spanned2;
                    int primaryHorizontal = (int) (z11 == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart));
                    lineRight = z11 ? i16 - (((int) layout.getLineRight(lineForOffset)) - primaryHorizontal) : primaryHorizontal;
                    if (zIsRtlCharAt) {
                        lineRight -= i19;
                    }
                }
                int totalPaddingRight = lineRight + (zIsRtlCharAt ? getTotalPaddingRight() : getTotalPaddingLeft());
                int i21 = i10 + totalPaddingRight;
                int totalPaddingTop = (getTotalPaddingTop() + layout.getLineBaseline(lineForOffset)) - i20;
                int i22 = i11 + totalPaddingTop;
                int i23 = (i16 <= totalPaddingRight || i17 <= totalPaddingTop) ? 8 : 0;
                int i24 = i21 + i19;
                int i25 = i22 + i20;
                viewResolveView.setVisibility(i23);
                viewResolveView.layout(i21, i22, i24, i25);
                if (this.f25924I) {
                    arrayList.add(u(i23, spanStart, i21, i22, i24, i25));
                }
            } else {
                i15 = id2;
                spanned = spanned2;
                rVarArr = rVarArr2;
                i14 = length;
                viewResolveView.setVisibility(8);
                if (this.f25924I) {
                    arrayList.add(u(8, spanStart, -1, -1, -1, -1));
                }
            }
            i18++;
            length = i14;
            rVarArr2 = rVarArr;
            id2 = i15;
            spanned2 = spanned;
        }
        int i26 = id2;
        if (this.f25924I) {
            Collections.sort(arrayList, new a());
            WritableArray writableArrayCreateArray = Arguments.createArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                writableArrayCreateArray.pushMap((WritableMap) it.next());
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putArray("inlineViews", writableArrayCreateArray);
            if (uIManagerModule != null) {
                uIManagerModule.receiveEvent(i26, "topInlineViewLayout", writableMapCreateMap);
            }
        }
    }

    @Override // androidx.appcompat.widget.D, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        p196m6.c cVar = new p196m6.c("ReactTextView.onMeasure");
        try {
            super.onMeasure(i10, i11);
            cVar.close();
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f25916A && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (T6.q qVar : (T6.q[]) spanned.getSpans(0, spanned.length(), T6.q.class)) {
                qVar.f();
            }
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1962k0
    public int reactTagForTouch(float f10, float f11) {
        int i10;
        CharSequence text = getText();
        int id2 = getId();
        int i11 = (int) f10;
        int i12 = (int) f11;
        Layout layout = getLayout();
        if (layout == null) {
            return id2;
        }
        int lineForVertical = layout.getLineForVertical(i12);
        int lineLeft = (int) layout.getLineLeft(lineForVertical);
        int lineRight = (int) layout.getLineRight(lineForVertical);
        if ((text instanceof Spanned) && i11 >= lineLeft && i11 <= lineRight) {
            Spanned spanned = (Spanned) text;
            try {
                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i11);
                T6.l[] lVarArr = (T6.l[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, T6.l.class);
                if (lVarArr != null) {
                    int length = text.length();
                    for (int i13 = 0; i13 < lVarArr.length; i13++) {
                        int spanStart = spanned.getSpanStart(lVarArr[i13]);
                        int spanEnd = spanned.getSpanEnd(lVarArr[i13]);
                        if (spanEnd >= offsetForHorizontal && (i10 = spanEnd - spanStart) <= length) {
                            id2 = lVarArr[i13].getReactTag();
                            length = i10;
                        }
                    }
                }
            } catch (ArrayIndexOutOfBoundsException e10) {
                M4.a.m("ReactNative", "Crash in HorizontalMeasurementProvider: " + e10.getMessage());
            }
        }
        return id2;
    }

    public void setAdjustFontSizeToFit(boolean z10) {
        this.f25919D = z10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C1941a.o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        w(f10, K6.d.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C1941a.s(this, str == null ? null : K6.f.d(str));
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int i10) {
        super.setBreakStrategy(i10);
        this.f25926K = true;
    }

    public void setEllipsizeLocation(TextUtils.TruncateAt truncateAt) {
        this.f25918C = truncateAt;
    }

    public void setFontSize(float f10) {
        this.f25920E = (float) (this.f25919D ? Math.ceil(C1950e0.j(f10)) : Math.ceil(C1950e0.h(f10)));
        s();
    }

    void setGravityHorizontal(int i10) {
        if (i10 == 0) {
            i10 = 8388611;
        }
        setGravity(i10 | (getGravity() & (-8388616)));
    }

    void setGravityVertical(int i10) {
        if (i10 == 0) {
            i10 = 48;
        }
        setGravity(i10 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int i10) {
        super.setHyphenationFrequency(i10);
        this.f25926K = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z10) {
        super.setIncludeFontPadding(z10);
        this.f25926K = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        this.f25922G = C1950e0.h(f10) / this.f25920E;
        s();
    }

    public void setLinkifyMask(int i10) {
        this.f25923H = i10;
    }

    public void setMinimumFontSize(float f10) {
        this.f25921F = f10;
        this.f25926K = true;
    }

    public void setNotifyOnInlineViewLayout(boolean z10) {
        this.f25924I = z10;
    }

    public void setNumberOfLines(int i10) {
        if (i10 == 0) {
            i10 = Integer.MAX_VALUE;
        }
        this.f25917B = i10;
        setMaxLines(i10);
        this.f25926K = true;
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f25927L = K6.o.VISIBLE;
        } else {
            K6.o oVarD = K6.o.d(str);
            if (oVarD == null) {
                oVarD = K6.o.VISIBLE;
            }
            this.f25927L = oVarD;
        }
        invalidate();
    }

    public void setSpanned(Spannable spannable) {
        this.f25928M = spannable;
        this.f25926K = true;
    }

    public void setText(h hVar) {
        p196m6.c cVar = new p196m6.c("ReactTextView.setText(ReactTextUpdate)");
        try {
            this.f25916A = hVar.getContainsImages();
            if (getLayoutParams() == null) {
                setLayoutParams(f25915N);
            }
            Spannable text = hVar.getText();
            int i10 = this.f25923H;
            if (i10 > 0) {
                Linkify.addLinks(text, i10);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(text);
            float paddingLeft = hVar.getPaddingLeft();
            float paddingTop = hVar.getPaddingTop();
            float paddingRight = hVar.getPaddingRight();
            float paddingBottom = hVar.getPaddingBottom();
            if (paddingLeft != -1.0f && paddingTop != -1.0f && paddingRight != -1.0f && paddingBottom != -1.0f) {
                setPadding((int) Math.floor(paddingLeft), (int) Math.floor(paddingTop), (int) Math.floor(paddingRight), (int) Math.floor(paddingBottom));
            }
            int textAlign = hVar.getTextAlign();
            if (textAlign != getGravityHorizontal()) {
                setGravityHorizontal(textAlign);
            }
            if (getBreakStrategy() != hVar.getTextBreakStrategy()) {
                setBreakStrategy(hVar.getTextBreakStrategy());
            }
            if (getJustificationMode() != hVar.getJustificationMode()) {
                setJustificationMode(hVar.getJustificationMode());
            }
            requestLayout();
            cVar.close();
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean z10) {
        this.f25925J = z10;
        super.setTextIsSelectable(z10);
    }

    void v() {
        t();
        C1941a.n(this);
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        setJustificationMode(0);
        setLayoutParams(f25915N);
        super.setText((CharSequence) null);
        s();
        setGravity(8388659);
        setNumberOfLines(this.f25917B);
        setAdjustFontSizeToFit(this.f25919D);
        setLinkifyMask(this.f25923H);
        setTextIsSelectable(this.f25925J);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.f25918C);
        setEnabled(true);
        setFocusable(16);
        setHyphenationFrequency(0);
        x();
    }

    @Override // android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (this.f25916A && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (T6.q qVar : (T6.q[]) spanned.getSpans(0, spanned.length(), T6.q.class)) {
                if (qVar.a() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    public void w(float f10, int i10) {
        C1941a.r(this, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(C1950e0.f(f10), W.POINT));
    }

    public void x() {
        setEllipsize((this.f25917B == Integer.MAX_VALUE || this.f25919D) ? null : this.f25918C);
    }
}
