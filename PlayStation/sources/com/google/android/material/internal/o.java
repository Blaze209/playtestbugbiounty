package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f27892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f27893d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private G8.d f27896g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f27890a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G8.f f27891b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f27894e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<b> f27895f = new WeakReference<>(null);

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    class a extends G8.f {
        a() {
        }

        @Override // G8.f
        public void a(int i10) {
            o.this.f27894e = true;
            b bVar = (b) o.this.f27895f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // G8.f
        public void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            o.this.f27894e = true;
            b bVar = (b) o.this.f27895f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public o(b bVar) {
        j(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f27890a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f27890a.measureText(charSequence, 0, charSequence.length());
    }

    private void i(String str) {
        this.f27892c = d(str);
        this.f27893d = c(str);
        this.f27894e = false;
    }

    public G8.d e() {
        return this.f27896g;
    }

    public float f(String str) {
        if (!this.f27894e) {
            return this.f27893d;
        }
        i(str);
        return this.f27893d;
    }

    public TextPaint g() {
        return this.f27890a;
    }

    public float h(String str) {
        if (!this.f27894e) {
            return this.f27892c;
        }
        i(str);
        return this.f27892c;
    }

    public void j(b bVar) {
        this.f27895f = new WeakReference<>(bVar);
    }

    public void k(G8.d dVar, Context context) {
        if (this.f27896g != dVar) {
            this.f27896g = dVar;
            if (dVar != null) {
                dVar.o(context, this.f27890a, this.f27891b);
                b bVar = this.f27895f.get();
                if (bVar != null) {
                    this.f27890a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f27890a, this.f27891b);
                this.f27894e = true;
            }
            b bVar2 = this.f27895f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void l(boolean z10) {
        this.f27894e = z10;
    }

    public void m(boolean z10) {
        this.f27894e = z10;
    }

    public void n(Context context) {
        this.f27896g.n(context, this.f27890a, this.f27891b);
    }
}
