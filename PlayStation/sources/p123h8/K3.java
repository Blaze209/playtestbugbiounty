package p123h8;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
class K3 extends C2720l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f35899a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f35900b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f35901c;

    K3(int i10) {
    }

    private final void b(int i10) {
        Object[] objArr = this.f35899a;
        int length = objArr.length;
        if (length >= i10) {
            if (this.f35901c) {
                this.f35899a = (Object[]) objArr.clone();
                this.f35901c = false;
                return;
            }
            return;
        }
        int i11 = length + (length >> 1) + 1;
        if (i11 < i10) {
            int iHighestOneBit = Integer.highestOneBit(i10 - 1);
            i11 = iHighestOneBit + iHighestOneBit;
        }
        if (i11 < 0) {
            i11 = Integer.MAX_VALUE;
        }
        this.f35899a = Arrays.copyOf(objArr, i11);
        this.f35901c = false;
    }

    public final K3 a(Object obj) {
        obj.getClass();
        b(this.f35900b + 1);
        Object[] objArr = this.f35899a;
        int i10 = this.f35900b;
        this.f35900b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }
}
