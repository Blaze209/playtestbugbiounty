package p044c8;

import java.math.RoundingMode;

/* JADX INFO: renamed from: c8.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class C1809h0 extends AbstractC1811i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final C1803e0 f22713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Character f22714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile AbstractC1811i0 f22715h;

    C1809h0(C1803e0 c1803e0, Character ch) {
        this.f22713f = c1803e0;
        if (ch != null && c1803e0.c('=')) {
            throw new IllegalArgumentException(r.a("Padding character %s was already in alphabet", ch));
        }
        this.f22714g = ch;
    }

    @Override // p044c8.AbstractC1811i0
    void a(Appendable appendable, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        C1826q.e(0, i11, bArr.length);
        while (i12 < i11) {
            g(appendable, bArr, i12, Math.min(this.f22713f.f22707f, i11 - i12));
            i12 += this.f22713f.f22707f;
        }
    }

    @Override // p044c8.AbstractC1811i0
    final int b(int i10) {
        C1803e0 c1803e0 = this.f22713f;
        return c1803e0.f22706e * C1815k0.a(i10, c1803e0.f22707f, RoundingMode.CEILING);
    }

    @Override // p044c8.AbstractC1811i0
    public final AbstractC1811i0 c() {
        AbstractC1811i0 abstractC1811i0F = this.f22715h;
        if (abstractC1811i0F == null) {
            C1803e0 c1803e0B = this.f22713f.b();
            abstractC1811i0F = c1803e0B == this.f22713f ? this : f(c1803e0B, this.f22714g);
            this.f22715h = abstractC1811i0F;
        }
        return abstractC1811i0F;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1809h0) {
            C1809h0 c1809h0 = (C1809h0) obj;
            if (this.f22713f.equals(c1809h0.f22713f)) {
                Character ch = this.f22714g;
                Character ch2 = c1809h0.f22714g;
                if (ch == ch2) {
                    return true;
                }
                if (ch != null && ch.equals(ch2)) {
                    return true;
                }
            }
        }
        return false;
    }

    AbstractC1811i0 f(C1803e0 c1803e0, Character ch) {
        return new C1809h0(c1803e0, ch);
    }

    final void g(Appendable appendable, byte[] bArr, int i10, int i11) {
        C1826q.e(i10, i10 + i11, bArr.length);
        int i12 = 0;
        C1826q.c(i11 <= this.f22713f.f22707f);
        long j10 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
        }
        int i14 = ((i11 + 1) * 8) - this.f22713f.f22705d;
        while (i12 < i11 * 8) {
            C1803e0 c1803e0 = this.f22713f;
            appendable.append(c1803e0.a(c1803e0.f22704c & ((int) (j10 >>> (i14 - i12)))));
            i12 += this.f22713f.f22705d;
        }
        if (this.f22714g != null) {
            while (i12 < this.f22713f.f22707f * 8) {
                this.f22714g.charValue();
                appendable.append('=');
                i12 += this.f22713f.f22705d;
            }
        }
    }

    public final int hashCode() {
        int iHashCode = this.f22713f.hashCode();
        Character ch = this.f22714g;
        return iHashCode ^ (ch == null ? 0 : ch.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        sb2.append(this.f22713f);
        if (8 % this.f22713f.f22705d != 0) {
            if (this.f22714g == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(this.f22714g);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    C1809h0(String str, String str2, Character ch) {
        this(new C1803e0(str, str2.toCharArray()), ch);
    }
}
