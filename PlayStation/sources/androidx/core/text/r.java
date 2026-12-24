package androidx.core.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: PrecomputedTextCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements Spannable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Object f16280w = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Spannable f16281q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f16282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final PrecomputedText f16283v;

    public a a() {
        return this.f16282u;
    }

    public PrecomputedText b() {
        if (d.a(this.f16281q)) {
            return e.a(this.f16281q);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f16281q.charAt(i10);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f16281q.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f16281q.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f16281q.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f16283v.getSpans(i10, i11, cls) : (T[]) this.f16281q.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f16281q.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f16281q.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f16283v.removeSpan(obj);
        } else {
            this.f16281q.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f16283v.setSpan(obj, i10, i11, i12);
        } else {
            this.f16281q.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f16281q.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f16281q.toString();
    }

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f16284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f16285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f16287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f16288e;

        /* JADX INFO: renamed from: androidx.core.text.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrecomputedTextCompat.java */
        public static class C0207a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f16289a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f16291c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f16292d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f16290b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0207a(TextPaint textPaint) {
                this.f16289a = textPaint;
            }

            public a a() {
                return new a(this.f16289a, this.f16290b, this.f16291c, this.f16292d);
            }

            public C0207a b(int i10) {
                this.f16291c = i10;
                return this;
            }

            public C0207a c(int i10) {
                this.f16292d = i10;
                return this;
            }

            public C0207a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f16290b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f16288e = q.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f16288e = null;
            }
            this.f16284a = textPaint;
            this.f16285b = textDirectionHeuristic;
            this.f16286c = i10;
            this.f16287d = i11;
        }

        public boolean a(a aVar) {
            if (this.f16286c != aVar.b() || this.f16287d != aVar.c() || this.f16284a.getTextSize() != aVar.e().getTextSize() || this.f16284a.getTextScaleX() != aVar.e().getTextScaleX() || this.f16284a.getTextSkewX() != aVar.e().getTextSkewX() || this.f16284a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f16284a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f16284a.getFlags() != aVar.e().getFlags() || !this.f16284a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f16284a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f16284a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f16286c;
        }

        public int c() {
            return this.f16287d;
        }

        public TextDirectionHeuristic d() {
            return this.f16285b;
        }

        public TextPaint e() {
            return this.f16284a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f16285b == aVar.d();
        }

        public int hashCode() {
            return p340w0.b.b(Float.valueOf(this.f16284a.getTextSize()), Float.valueOf(this.f16284a.getTextScaleX()), Float.valueOf(this.f16284a.getTextSkewX()), Float.valueOf(this.f16284a.getLetterSpacing()), Integer.valueOf(this.f16284a.getFlags()), this.f16284a.getTextLocales(), this.f16284a.getTypeface(), Boolean.valueOf(this.f16284a.isElegantTextHeight()), this.f16285b, Integer.valueOf(this.f16286c), Integer.valueOf(this.f16287d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f16284a.getTextSize());
            sb2.append(", textScaleX=" + this.f16284a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f16284a.getTextSkewX());
            sb2.append(", letterSpacing=" + this.f16284a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f16284a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f16284a.getTextLocales());
            sb2.append(", typeface=" + this.f16284a.getTypeface());
            sb2.append(", variationSettings=" + this.f16284a.getFontVariationSettings());
            sb2.append(", textDir=" + this.f16285b);
            sb2.append(", breakStrategy=" + this.f16286c);
            sb2.append(", hyphenationFrequency=" + this.f16287d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f16284a = params.getTextPaint();
            this.f16285b = params.getTextDirection();
            this.f16286c = params.getBreakStrategy();
            this.f16287d = params.getHyphenationFrequency();
            this.f16288e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
