package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.core.text.r;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
/* JADX INFO: loaded from: classes.dex */
class p implements Spannable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f16645q = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Spannable f16646u;

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    private static class a {
        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            return charSequence instanceof r;
        }
    }

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.p.b
        boolean a(CharSequence charSequence) {
            return androidx.core.text.d.a(charSequence) || (charSequence instanceof r);
        }
    }

    p(Spannable spannable) {
        this.f16646u = spannable;
    }

    private void a() {
        Spannable spannable = this.f16646u;
        if (!this.f16645q && c().a(spannable)) {
            this.f16646u = new SpannableString(spannable);
        }
        this.f16645q = true;
    }

    static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    Spannable b() {
        return this.f16646u;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f16646u.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f16646u);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f16646u);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f16646u.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f16646u.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f16646u.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f16646u.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f16646u.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f16646u.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f16646u.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f16646u.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f16646u.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f16646u.toString();
    }

    p(CharSequence charSequence) {
        this.f16646u = new SpannableString(charSequence);
    }
}
