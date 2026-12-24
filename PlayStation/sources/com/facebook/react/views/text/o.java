package com.facebook.react.views.text;

import T6.ReactTextPaintHolderSpan;
import T6.r;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.uimanager.C1950e0;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: TextLayoutManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f25970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f25971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<TextPaint> f25972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentHashMap<Integer, Spannable> f25973d;

    /* JADX INFO: compiled from: TextLayoutManager.java */
    class a extends ThreadLocal<TextPaint> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextPaint initialValue() {
            return new TextPaint(1);
        }
    }

    static {
        p090f6.a aVar = p090f6.a.f32560a;
        f25970a = false;
        f25971b = o.class.getSimpleName();
        f25972c = new a();
        f25973d = new ConcurrentHashMap<>();
    }

    static void a(Spannable spannable, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, double d10, int i10, boolean z10, int i11, int i12, Layout.Alignment alignment, int i13, TextPaint textPaint) {
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(spannable, textPaint);
        Layout layoutD = d(spannable, metricsIsBoring, f10, pVar, z10, i11, i12, alignment, i13, textPaint);
        int iH = (int) (Double.isNaN(d10) ? C1950e0.h(4.0f) : d10);
        int i14 = 0;
        Class<T6.e> cls = T6.e.class;
        int iMax = iH;
        for (T6.e eVar : (T6.e[]) spannable.getSpans(0, spannable.length(), cls)) {
            iMax = Math.max(iMax, eVar.getSize());
        }
        int i15 = iMax;
        while (i15 > iH) {
            if ((i10 == -1 || i10 == 0 || layoutD.getLineCount() <= i10) && (pVar2 == com.facebook.yoga.p.UNDEFINED || layoutD.getHeight() <= f11)) {
                return;
            }
            int iMax2 = i15 - Math.max(1, (int) C1950e0.h(1.0f));
            float f12 = iMax2 / iMax;
            float f13 = iH;
            textPaint.setTextSize(Math.max(textPaint.getTextSize() * f12, f13));
            T6.e[] eVarArr = (T6.e[]) spannable.getSpans(i14, spannable.length(), cls);
            int length = eVarArr.length;
            int i16 = i14;
            while (i16 < length) {
                T6.e eVar2 = eVarArr[i16];
                spannable.setSpan(new T6.e((int) Math.max(eVar2.getSize() * f12, f13)), spannable.getSpanStart(eVar2), spannable.getSpanEnd(eVar2), spannable.getSpanFlags(eVar2));
                spannable.removeSpan(eVar2);
                i16++;
                eVarArr = eVarArr;
                f12 = f12;
                f13 = f13;
            }
            layoutD = d(spannable, metricsIsBoring, f10, pVar, z10, i11, i12, alignment, i13, textPaint);
            i15 = iMax2;
            iMax = iMax;
            cls = cls;
            i14 = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        r21.add(new T6.o(r6, r8, new T6.g(r11)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(android.content.Context r18, com.facebook.react.common.mapbuffer.a r19, android.text.SpannableStringBuilder r20, java.util.List<T6.o> r21) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.o.b(android.content.Context, com.facebook.react.common.mapbuffer.a, android.text.SpannableStringBuilder, java.util.List):void");
    }

    private static Layout c(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, float f10, float f11, j jVar) {
        TextPaint textPaint;
        Spannable spannableG = g(context, aVar, jVar);
        if (aVar.a(3)) {
            textPaint = ((ReactTextPaintHolderSpan[]) spannableG.getSpans(0, 0, ReactTextPaintHolderSpan.class))[0].getTextPaint();
        } else {
            m mVarA = m.a(aVar.k(4));
            TextPaint textPaint2 = (TextPaint) p340w0.f.g(f25972c.get());
            p(textPaint2, mVarA, context);
            textPaint = textPaint2;
        }
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(spannableG, textPaint);
        int iM = m.m(aVar2.getString(2));
        boolean z10 = aVar2.a(4) ? aVar2.getBoolean(4) : true;
        int iG = m.g(aVar2.getString(5));
        boolean z11 = aVar2.a(3) ? aVar2.getBoolean(3) : false;
        int i10 = aVar2.a(0) ? aVar2.getInt(0) : -1;
        String strI = i(aVar);
        Layout.Alignment alignmentH = h(aVar, spannableG, strI);
        int iK = k(strI);
        if (z11) {
            a(spannableG, f10, com.facebook.yoga.p.EXACTLY, f11, com.facebook.yoga.p.UNDEFINED, aVar2.a(6) ? aVar2.getDouble(6) : Double.NaN, i10, z10, iM, iG, alignmentH, iK, textPaint);
        }
        return d(spannableG, metricsIsBoring, f10, com.facebook.yoga.p.EXACTLY, z10, iM, iG, alignmentH, iK, textPaint);
    }

    private static Layout d(Spannable spannable, BoringLayout.Metrics metrics, float f10, com.facebook.yoga.p pVar, boolean z10, int i10, int i11, Layout.Alignment alignment, int i12, TextPaint textPaint) {
        int i13;
        int length = spannable.length();
        boolean z11 = pVar == com.facebook.yoga.p.UNDEFINED || f10 < 0.0f;
        float desiredWidth = metrics == null ? Layout.getDesiredWidth(spannable, textPaint) : Float.NaN;
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, length);
        if (metrics == null && (z11 || (!com.facebook.yoga.g.a(desiredWidth) && desiredWidth <= f10))) {
            if (pVar == com.facebook.yoga.p.EXACTLY) {
                desiredWidth = f10;
            }
            StaticLayout.Builder textDirection = StaticLayout.Builder.obtain(spannable, 0, length, textPaint, (int) Math.ceil(desiredWidth)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(zIsRtl ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            if (Build.VERSION.SDK_INT >= 28) {
                textDirection.setUseLineSpacingFromFallbacks(true);
            }
            return textDirection.build();
        }
        if (metrics == null || (!z11 && metrics.width > f10)) {
            StaticLayout.Builder textDirection2 = StaticLayout.Builder.obtain(spannable, 0, length, textPaint, (int) Math.ceil(f10)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(zIsRtl ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            int i14 = Build.VERSION.SDK_INT;
            textDirection2.setJustificationMode(i12);
            if (i14 >= 28) {
                textDirection2.setUseLineSpacingFromFallbacks(true);
            }
            return textDirection2.build();
        }
        int iCeil = metrics.width;
        if (pVar == com.facebook.yoga.p.EXACTLY) {
            iCeil = (int) Math.ceil(f10);
        }
        if (metrics.width < 0) {
            ReactSoftExceptionLogger.logSoftException(f25971b, new ReactNoCrashSoftException("Text width is invalid: " + metrics.width));
            i13 = 0;
        } else {
            i13 = iCeil;
        }
        return BoringLayout.make(spannable, textPaint, i13, alignment, 1.0f, 0.0f, metrics, z10);
    }

    private static Spannable e(Context context, com.facebook.react.common.mapbuffer.a aVar, j jVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        b(context, aVar.k(2), spannableStringBuilder, arrayList);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((T6.o) arrayList.get((arrayList.size() - i10) - 1)).a(spannableStringBuilder, i10);
        }
        if (jVar != null) {
            jVar.a(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    public static void f(int i10) {
        if (f25970a) {
            M4.a.m(f25971b, "Delete cached spannable for tag[" + i10 + "]");
        }
        f25973d.remove(Integer.valueOf(i10));
    }

    public static Spannable g(Context context, com.facebook.react.common.mapbuffer.a aVar, j jVar) {
        if (!aVar.a(3)) {
            return e(context, aVar, jVar);
        }
        return f25973d.get(Integer.valueOf(aVar.getInt(3)));
    }

    private static Layout.Alignment h(com.facebook.react.common.mapbuffer.a aVar, Spannable spannable, String str) {
        boolean z10 = l(aVar) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z10 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (str == null) {
            return alignment;
        }
        if (str.equals("center")) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (str.equals("right")) {
            return z10 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return alignment;
    }

    private static String i(com.facebook.react.common.mapbuffer.a aVar) {
        if (!aVar.a(2)) {
            return null;
        }
        com.facebook.react.common.mapbuffer.a aVarK = aVar.k(2);
        if (aVarK.getCount() != 0) {
            com.facebook.react.common.mapbuffer.a aVarK2 = aVarK.k(0).k(5);
            if (aVarK2.a(12)) {
                return aVarK2.getString(12);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0019, code lost:
    
        if (r4 != false) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r4 != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int j(com.facebook.react.common.mapbuffer.a r3, android.text.Spannable r4, int r5) {
        /*
            java.lang.String r0 = i(r3)
            android.text.Layout$Alignment r3 = h(r3, r4, r0)
            android.text.TextDirectionHeuristic r0 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            int r1 = r4.length()
            r2 = 0
            boolean r4 = r0.isRtl(r4, r2, r1)
            android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_NORMAL
            r1 = 3
            r2 = 5
            if (r3 != r0) goto L1f
            if (r4 == 0) goto L1d
        L1b:
            r5 = r2
            goto L2b
        L1d:
            r5 = r1
            goto L2b
        L1f:
            android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            if (r3 != r0) goto L26
            if (r4 == 0) goto L1b
            goto L1d
        L26:
            android.text.Layout$Alignment r4 = android.text.Layout.Alignment.ALIGN_CENTER
            if (r3 != r4) goto L2b
            r5 = 1
        L2b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.o.j(com.facebook.react.common.mapbuffer.a, android.text.Spannable, int):int");
    }

    private static int k(String str) {
        return (str == null || !str.equals("justified")) ? 0 : 1;
    }

    public static boolean l(com.facebook.react.common.mapbuffer.a aVar) {
        if (!aVar.a(2)) {
            return false;
        }
        com.facebook.react.common.mapbuffer.a aVarK = aVar.k(2);
        if (aVarK.getCount() == 0) {
            return false;
        }
        com.facebook.react.common.mapbuffer.a aVarK2 = aVarK.k(0).k(5);
        return aVarK2.a(23) && m.i(aVarK2.getString(23)) == 1;
    }

    public static WritableArray m(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, float f10, float f11) {
        Layout layoutC = c(context, aVar, aVar2, f10, f11, null);
        return b.a(layoutC.getText(), layoutC, (TextPaint) p340w0.f.g(f25972c.get()), context);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0130  */
    /* JADX WARN: Code duplicated, block: B:80:0x0133  */
    public static long n(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, j jVar, float[] fArr) {
        float fCeil;
        float lineBottom;
        char c10;
        float lineRight;
        boolean z10;
        char c11;
        float lineWidth;
        Layout layoutC = c(context, aVar, aVar2, f10, f11, jVar);
        Spannable spannable = (Spannable) layoutC.getText();
        if (spannable == null) {
            return 0L;
        }
        int i10 = 0;
        int i11 = -1;
        int i12 = aVar2.a(0) ? aVar2.getInt(0) : -1;
        int lineCount = (i12 == -1 || i12 == 0) ? layoutC.getLineCount() : Math.min(i12, layoutC.getLineCount());
        char c12 = '\n';
        boolean z11 = true;
        if (pVar == com.facebook.yoga.p.EXACTLY) {
            fCeil = f10;
        } else {
            fCeil = 0.0f;
            for (int i13 = 0; i13 < lineCount; i13++) {
                boolean z12 = spannable.length() > 0 && spannable.charAt(layoutC.getLineEnd(i13) - 1) == '\n';
                if (!z12 && i13 + 1 < layoutC.getLineCount()) {
                    fCeil = f10;
                    break;
                }
                float lineMax = z12 ? layoutC.getLineMax(i13) : layoutC.getLineWidth(i13);
                if (lineMax > fCeil) {
                    fCeil = lineMax;
                }
            }
            if (pVar == com.facebook.yoga.p.AT_MOST && fCeil > f10) {
                fCeil = f10;
            }
        }
        if (Build.VERSION.SDK_INT > 29) {
            fCeil = (float) Math.ceil(fCeil);
        }
        if (pVar2 != com.facebook.yoga.p.EXACTLY) {
            lineBottom = layoutC.getLineBottom(lineCount - 1);
            if (pVar2 == com.facebook.yoga.p.AT_MOST && lineBottom > f11) {
                lineBottom = f11;
            }
        } else {
            lineBottom = f11;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < spannable.length()) {
            int iNextSpanTransition = spannable.nextSpanTransition(i14, spannable.length(), r.class);
            r[] rVarArr = (r[]) spannable.getSpans(i14, iNextSpanTransition, r.class);
            int length = rVarArr.length;
            int i16 = i10;
            while (i16 < length) {
                r rVar = rVarArr[i16];
                int spanStart = spannable.getSpanStart(rVar);
                int lineForOffset = layoutC.getLineForOffset(spanStart);
                if (layoutC.getEllipsisCount(lineForOffset) <= 0 || spanStart < layoutC.getLineStart(lineForOffset) + layoutC.getEllipsisStart(lineForOffset) || spanStart >= layoutC.getLineEnd(lineForOffset)) {
                    float f12 = rVar.getCom.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String();
                    float f13 = rVar.getCom.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String();
                    boolean zIsRtlCharAt = layoutC.isRtlCharAt(spanStart);
                    boolean z13 = layoutC.getParagraphDirection(lineForOffset) == i11;
                    if (spanStart == spannable.length() - 1) {
                        if (spannable.length() > 0) {
                            c11 = '\n';
                            if (spannable.charAt(layoutC.getLineEnd(lineForOffset) - 1) == '\n') {
                                lineWidth = layoutC.getLineMax(lineForOffset);
                            }
                            if (z13) {
                                lineRight = fCeil - lineWidth;
                            } else {
                                lineRight = layoutC.getLineRight(lineForOffset) - f12;
                            }
                            c10 = c11;
                        } else {
                            c11 = '\n';
                        }
                        lineWidth = layoutC.getLineWidth(lineForOffset);
                        if (z13) {
                            lineRight = fCeil - lineWidth;
                        } else {
                            lineRight = layoutC.getLineRight(lineForOffset) - f12;
                        }
                        c10 = c11;
                    } else {
                        c10 = '\n';
                        float primaryHorizontal = z13 == zIsRtlCharAt ? layoutC.getPrimaryHorizontal(spanStart) : layoutC.getSecondaryHorizontal(spanStart);
                        float lineRight2 = (!z13 || zIsRtlCharAt) ? primaryHorizontal : fCeil - (layoutC.getLineRight(lineForOffset) - primaryHorizontal);
                        lineRight = zIsRtlCharAt ? lineRight2 - f12 : lineRight2;
                    }
                    int i17 = i15 * 2;
                    fArr[i17] = C1950e0.f(layoutC.getLineBaseline(lineForOffset) - f13);
                    z10 = true;
                    fArr[i17 + 1] = C1950e0.f(lineRight);
                    i15++;
                } else {
                    c10 = c12;
                    z10 = z11;
                }
                i16++;
                z11 = z10;
                i10 = 0;
                c12 = c10;
                i11 = -1;
            }
            i14 = iNextSpanTransition;
        }
        float f14 = C1950e0.f(fCeil);
        float f15 = C1950e0.f(lineBottom);
        if (f25970a) {
            M4.a.m(f25971b, "TextMeasure call ('" + ((Object) spannable) + "'): w: " + fCeil + " px - h: " + lineBottom + " px - w : " + f14 + " sp - h: " + f15 + " sp");
        }
        return com.facebook.yoga.q.a(f14, f15);
    }

    public static void o(int i10, Spannable spannable) {
        if (f25970a) {
            M4.a.m(f25971b, "Set cached spannable for tag[" + i10 + "]: " + spannable.toString());
        }
        f25973d.put(Integer.valueOf(i10), spannable);
    }

    private static void p(TextPaint textPaint, m mVar, Context context) {
        textPaint.reset();
        textPaint.setAntiAlias(true);
        if (mVar.b() != -1) {
            textPaint.setTextSize(mVar.b());
        }
        if (mVar.e() == -1 && mVar.f() == -1 && mVar.d() == null) {
            textPaint.setTypeface(null);
            return;
        }
        Typeface typefaceA = k.a(null, mVar.e(), mVar.f(), mVar.d(), context.getAssets());
        textPaint.setTypeface(typefaceA);
        if (mVar.e() == -1 || mVar.e() == typefaceA.getStyle()) {
            return;
        }
        int iE = mVar.e() & (~typefaceA.getStyle());
        textPaint.setFakeBoldText((iE & 1) != 0);
        textPaint.setTextSkewX((iE & 2) != 0 ? -0.25f : 0.0f);
    }
}
