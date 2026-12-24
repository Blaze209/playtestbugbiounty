package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
/* JADX INFO: loaded from: classes.dex */
class E {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f14398l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f14399m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14400a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14401b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f14402c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f14403d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f14404e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f14405f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14406g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f14407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f14408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f14409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f14410k;

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class b extends d {
        b() {
        }

        @Override // androidx.appcompat.widget.E.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) E.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.E.b, androidx.appcompat.widget.E.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.E.d
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class d {
        d() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        boolean b(TextView textView) {
            return ((Boolean) E.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    E(TextView textView) {
        this.f14408i = textView;
        this.f14409j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f14410k = new c();
        } else {
            this.f14410k = new b();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        return iArr2;
    }

    private void c() {
        this.f14400a = 0;
        this.f14403d = -1.0f;
        this.f14404e = -1.0f;
        this.f14402c = -1.0f;
        this.f14405f = new int[0];
        this.f14401b = false;
    }

    private int e(RectF rectF) {
        int length = this.f14405f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (x(this.f14405f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f14405f[i12];
    }

    private static Method k(String str) {
        try {
            Method declaredMethod = f14399m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                f14399m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    static <T> T m(Object obj, String str, T t10) {
        try {
            return (T) k(str).invoke(obj, new Object[0]);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return t10;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    private void s(float f10) {
        if (f10 != this.f14408i.getPaint().getTextSize()) {
            this.f14408i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.f14408i.isInLayout();
            if (this.f14408i.getLayout() != null) {
                this.f14401b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f14408i, new Object[0]);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zIsInLayout) {
                    this.f14408i.forceLayout();
                } else {
                    this.f14408i.requestLayout();
                }
                this.f14408i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f14400a == 1) {
            if (!this.f14406g || this.f14405f.length == 0) {
                int iFloor = ((int) Math.floor((this.f14404e - this.f14403d) / this.f14402c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f14403d + (i10 * this.f14402c));
                }
                this.f14405f = b(iArr);
            }
            this.f14401b = true;
        } else {
            this.f14401b = false;
        }
        return this.f14401b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f14405f = b(iArr);
            w();
        }
    }

    private boolean w() {
        int[] iArr = this.f14405f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f14406g = z10;
        if (z10) {
            this.f14400a = 1;
            this.f14403d = iArr[0];
            this.f14404e = iArr[length - 1];
            this.f14402c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f14408i.getText();
        TransformationMethod transformationMethod = this.f14408i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f14408i)) != null) {
            text = transformation;
        }
        int maxLines = this.f14408i.getMaxLines();
        l(i10);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f14408i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f14408i instanceof C1357l);
    }

    private void z(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f14400a = 1;
        this.f14403d = f10;
        this.f14404e = f11;
        this.f14402c = f12;
        this.f14406g = false;
    }

    void a() {
        if (n()) {
            if (this.f14401b) {
                if (this.f14408i.getMeasuredHeight() <= 0 || this.f14408i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f14410k.b(this.f14408i) ? 1048576 : (this.f14408i.getMeasuredWidth() - this.f14408i.getTotalPaddingLeft()) - this.f14408i.getTotalPaddingRight();
                int height = (this.f14408i.getHeight() - this.f14408i.getCompoundPaddingBottom()) - this.f14408i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f14398l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f14408i.getTextSize()) {
                            t(0, fE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f14401b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return a.a(charSequence, alignment, i10, i11, this.f14408i, this.f14407h, this.f14410k);
    }

    int f() {
        return Math.round(this.f14404e);
    }

    int g() {
        return Math.round(this.f14403d);
    }

    int h() {
        return Math.round(this.f14402c);
    }

    int[] i() {
        return this.f14405f;
    }

    int j() {
        return this.f14400a;
    }

    void l(int i10) {
        TextPaint textPaint = this.f14407h;
        if (textPaint == null) {
            this.f14407h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f14407h.set(this.f14408i.getPaint());
        this.f14407h.setTextSize(i10);
    }

    boolean n() {
        return y() && this.f14400a != 0;
    }

    void o(AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f14409j.obtainStyledAttributes(attributeSet, p067e.j.f31570g0, i10, 0);
        TextView textView = this.f14408i;
        C1382f0.l0(textView, textView.getContext(), p067e.j.f31570g0, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(p067e.j.f31595l0)) {
            this.f14400a = typedArrayObtainStyledAttributes.getInt(p067e.j.f31595l0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(p067e.j.f31590k0) ? typedArrayObtainStyledAttributes.getDimension(p067e.j.f31590k0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(p067e.j.f31580i0) ? typedArrayObtainStyledAttributes.getDimension(p067e.j.f31580i0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(p067e.j.f31575h0) ? typedArrayObtainStyledAttributes.getDimension(p067e.j.f31575h0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(p067e.j.f31585j0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(p067e.j.f31585j0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f14400a = 0;
            return;
        }
        if (this.f14400a == 1) {
            if (!this.f14406g) {
                DisplayMetrics displayMetrics = this.f14409j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i10, int i11, int i12, int i13) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f14409j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i10) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f14409j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f14405f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f14406g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i10) {
        if (y()) {
            if (i10 == 0) {
                c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.f14409j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i10, float f10) {
        Context context = this.f14409j;
        s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
