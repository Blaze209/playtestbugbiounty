package com.facebook.react.views.text;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C1944b0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.InterfaceC1975r0;
import com.facebook.react.uimanager.P0;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.yoga.r;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: ReactTextShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends c {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final TextPaint f25897F = new TextPaint(1);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Spannable f25898B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f25899C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final com.facebook.yoga.o f25900D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final com.facebook.yoga.b f25901E;

    /* JADX INFO: compiled from: ReactTextShadowNode.java */
    class a implements com.facebook.yoga.o {
        a() {
        }

        /* JADX WARN: Code duplicated, block: B:58:0x016a  */
        @Override // com.facebook.yoga.o
        public long a(r rVar, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2) {
            float lineBottom;
            float fCeil = f10;
            Spannable spannable = (Spannable) p009a6.a.d(g.this.f25898B, "Spannable element has not been prepared in onBeforeLayout");
            Layout layoutJ = g.this.j(spannable, fCeil, pVar);
            g gVar = g.this;
            int i10 = -1;
            int i11 = 0;
            int i12 = 1;
            if (gVar.f25867t) {
                int iC = gVar.f25848a.c();
                int iC2 = g.this.f25848a.c();
                float f12 = iC;
                int iMax = (int) Math.max(g.this.f25868u * f12, C1950e0.h(4.0f));
                while (iC2 > iMax && ((g.this.f25855h != i10 && layoutJ.getLineCount() > g.this.f25855h) || (pVar2 != com.facebook.yoga.p.UNDEFINED && layoutJ.getHeight() > f11))) {
                    iC2 -= Math.max(i12, (int) C1950e0.h(1.0f));
                    float f13 = iC2 / f12;
                    T6.e[] eVarArr = (T6.e[]) spannable.getSpans(i11, spannable.length(), T6.e.class);
                    int length = eVarArr.length;
                    int i13 = i11;
                    while (i13 < length) {
                        T6.e eVar = eVarArr[i13];
                        spannable.setSpan(new T6.e((int) Math.max(eVar.getSize() * f13, iMax)), spannable.getSpanStart(eVar), spannable.getSpanEnd(eVar), spannable.getSpanFlags(eVar));
                        spannable.removeSpan(eVar);
                        i13++;
                        f13 = f13;
                    }
                    layoutJ = g.this.j(spannable, fCeil, pVar);
                    i10 = -1;
                    i11 = 0;
                    i12 = 1;
                }
            }
            if (g.this.f25899C) {
                D0 themedContext = g.this.getThemedContext();
                WritableArray writableArrayA = com.facebook.react.views.text.b.a(spannable, layoutJ, g.f25897F, themedContext);
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putArray("lines", writableArrayA);
                if (themedContext.hasActiveReactInstance()) {
                    ((RCTEventEmitter) themedContext.getJSModule(RCTEventEmitter.class)).receiveEvent(g.this.getReactTag(), "topTextLayout", writableMapCreateMap);
                } else {
                    ReactSoftExceptionLogger.logSoftException("ReactTextShadowNode", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
                }
            }
            int i14 = g.this.f25855h;
            int lineCount = i14 == -1 ? layoutJ.getLineCount() : Math.min(i14, layoutJ.getLineCount());
            if (pVar != com.facebook.yoga.p.EXACTLY) {
                float f14 = 0.0f;
                for (int i15 = 0; i15 < lineCount; i15++) {
                    float lineWidth = (spannable.length() <= 0 || spannable.charAt(layoutJ.getLineEnd(i15) - 1) != '\n') ? layoutJ.getLineWidth(i15) : layoutJ.getLineMax(i15);
                    if (lineWidth > f14) {
                        f14 = lineWidth;
                    }
                }
                if (pVar != com.facebook.yoga.p.AT_MOST || f14 <= fCeil) {
                    fCeil = f14;
                }
            }
            if (Build.VERSION.SDK_INT > 29) {
                fCeil = (float) Math.ceil(fCeil);
            }
            if (pVar2 != com.facebook.yoga.p.EXACTLY) {
                lineBottom = layoutJ.getLineBottom(lineCount - 1);
                if (pVar2 == com.facebook.yoga.p.AT_MOST && lineBottom > f11) {
                    lineBottom = f11;
                }
            } else {
                lineBottom = f11;
            }
            return com.facebook.yoga.q.a(fCeil, lineBottom);
        }
    }

    /* JADX INFO: compiled from: ReactTextShadowNode.java */
    class b implements com.facebook.yoga.b {
        b() {
        }

        @Override // com.facebook.yoga.b
        public float a(r rVar, float f10, float f11) {
            Layout layoutJ = g.this.j((Spannable) p009a6.a.d(g.this.f25898B, "Spannable element has not been prepared in onBeforeLayout"), f10, com.facebook.yoga.p.EXACTLY);
            return layoutJ.getLineBaseline(layoutJ.getLineCount() - 1);
        }
    }

    public g() {
        this(null);
    }

    private int h() {
        int i10 = this.f25856i;
        if (getLayoutDirection() != com.facebook.yoga.h.RTL) {
            return i10;
        }
        if (i10 == 5) {
            return 3;
        }
        if (i10 == 3) {
            return 5;
        }
        return i10;
    }

    private void i() {
        if (isVirtual()) {
            return;
        }
        setMeasureFunction(this.f25900D);
        setBaselineFunction(this.f25901E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Layout j(Spannable spannable, float f10, com.facebook.yoga.p pVar) {
        TextPaint textPaint = f25897F;
        textPaint.setTextSize(this.f25848a.c());
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(spannable, textPaint);
        float desiredWidth = metricsIsBoring == null ? Layout.getDesiredWidth(spannable, textPaint) : Float.NaN;
        boolean z10 = pVar == com.facebook.yoga.p.UNDEFINED || f10 < 0.0f;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        int iH = h();
        if (iH == 1) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (iH != 3 && iH == 5) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        Layout.Alignment alignment2 = alignment;
        if (metricsIsBoring == null && (z10 || (!com.facebook.yoga.g.a(desiredWidth) && desiredWidth <= f10))) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, (int) Math.ceil(desiredWidth)).setAlignment(alignment2).setLineSpacing(0.0f, 1.0f).setIncludePad(this.f25866s).setBreakStrategy(this.f25857j).setHyphenationFrequency(this.f25858k);
            int i10 = Build.VERSION.SDK_INT;
            hyphenationFrequency.setJustificationMode(this.f25859l);
            if (i10 >= 28) {
                hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
            }
            return hyphenationFrequency.build();
        }
        if (metricsIsBoring != null && (z10 || metricsIsBoring.width <= f10)) {
            return BoringLayout.make(spannable, textPaint, Math.max(metricsIsBoring.width, 0), alignment2, 1.0f, 0.0f, metricsIsBoring, this.f25866s);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 > 29) {
            f10 = (float) Math.ceil(f10);
        }
        StaticLayout.Builder hyphenationFrequency2 = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, (int) f10).setAlignment(alignment2).setLineSpacing(0.0f, 1.0f).setIncludePad(this.f25866s).setBreakStrategy(this.f25857j).setHyphenationFrequency(this.f25858k);
        hyphenationFrequency2.setJustificationMode(this.f25859l);
        if (i11 >= 28) {
            hyphenationFrequency2.setUseLineSpacingFromFallbacks(true);
        }
        return hyphenationFrequency2.build();
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public Iterable<? extends InterfaceC1975r0> calculateLayoutOnChildren() {
        Map<Integer, InterfaceC1975r0> map = this.f25847A;
        if (map == null || map.isEmpty()) {
            return null;
        }
        Spanned spanned = (Spanned) p009a6.a.d(this.f25898B, "Spannable element has not been prepared in onBeforeLayout");
        T6.r[] rVarArr = (T6.r[]) spanned.getSpans(0, spanned.length(), T6.r.class);
        ArrayList arrayList = new ArrayList(rVarArr.length);
        for (T6.r rVar : rVarArr) {
            InterfaceC1975r0 interfaceC1975r0 = this.f25847A.get(Integer.valueOf(rVar.getReactTag()));
            interfaceC1975r0.calculateLayout();
            arrayList.add(interfaceC1975r0);
        }
        return arrayList;
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public boolean hoistNativeChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public boolean isVirtualAnchor() {
        return false;
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public void markUpdated() {
        super.markUpdated();
        super.dirty();
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public void onBeforeLayout(C1944b0 c1944b0) {
        this.f25898B = c(this, null, true, c1944b0);
        markUpdated();
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public void onCollectExtraUpdates(P0 p10) {
        super.onCollectExtraUpdates(p10);
        if (this.f25898B != null) {
            p10.O(getReactTag(), new h(this.f25898B, -1, this.f25873z, getPadding(4), getPadding(1), getPadding(5), getPadding(3), h(), this.f25857j, this.f25859l));
        }
    }

    @F6.a(name = "onTextLayout")
    public void setShouldNotifyOnTextLayout(boolean z10) {
        this.f25899C = z10;
    }

    public g(j jVar) {
        super(jVar);
        this.f25900D = new a();
        this.f25901E = new b();
        i();
    }
}
