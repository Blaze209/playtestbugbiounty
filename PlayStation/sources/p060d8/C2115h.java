package p060d8;

import java.util.Arrays;

/* JADX INFO: renamed from: d8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2115h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f31057a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f31058b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C2114g f31059c;

    public final C2115h a(Object obj, Object obj2) {
        int i10 = this.f31058b + 1;
        Object[] objArr = this.f31057a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.f31057a = Arrays.copyOf(objArr, C2109b.a(length, i11));
        }
        b0.a(obj, obj2);
        Object[] objArr2 = this.f31057a;
        int i12 = this.f31058b;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f31058b = i12 + 1;
        return this;
    }

    public final AbstractC2116i b() {
        C2114g c2114g = this.f31059c;
        if (c2114g != null) {
            throw c2114g.a();
        }
        C2124q c2124qH = C2124q.h(this.f31058b, this.f31057a, this);
        C2114g c2114g2 = this.f31059c;
        if (c2114g2 == null) {
            return c2124qH;
        }
        throw c2114g2.a();
    }
}
