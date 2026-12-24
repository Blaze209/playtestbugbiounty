package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f16210e = new d(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16214d;

    /* JADX INFO: compiled from: Insets.java */
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private d(int i10, int i11, int i12, int i13) {
        this.f16211a = i10;
        this.f16212b = i11;
        this.f16213c = i12;
        this.f16214d = i13;
    }

    public static d a(d dVar, d dVar2) {
        return c(dVar.f16211a + dVar2.f16211a, dVar.f16212b + dVar2.f16212b, dVar.f16213c + dVar2.f16213c, dVar.f16214d + dVar2.f16214d);
    }

    public static d b(d dVar, d dVar2) {
        return c(Math.max(dVar.f16211a, dVar2.f16211a), Math.max(dVar.f16212b, dVar2.f16212b), Math.max(dVar.f16213c, dVar2.f16213c), Math.max(dVar.f16214d, dVar2.f16214d));
    }

    public static d c(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f16210e : new d(i10, i11, i12, i13);
    }

    public static d d(Rect rect) {
        return c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static d e(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f16214d == dVar.f16214d && this.f16211a == dVar.f16211a && this.f16213c == dVar.f16213c && this.f16212b == dVar.f16212b;
    }

    public Insets f() {
        return a.a(this.f16211a, this.f16212b, this.f16213c, this.f16214d);
    }

    public int hashCode() {
        return (((((this.f16211a * 31) + this.f16212b) * 31) + this.f16213c) * 31) + this.f16214d;
    }

    public String toString() {
        return "Insets{left=" + this.f16211a + ", top=" + this.f16212b + ", right=" + this.f16213c + ", bottom=" + this.f16214d + '}';
    }
}
