package p092f8;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class i5 extends j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f33274a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f33275b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f33276c;

    i5(int i10) {
    }

    private final void b(int i10) {
        Object[] objArr = this.f33274a;
        int length = objArr.length;
        if (length >= i10) {
            if (this.f33276c) {
                this.f33274a = (Object[]) objArr.clone();
                this.f33276c = false;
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
        this.f33274a = Arrays.copyOf(objArr, i11);
        this.f33276c = false;
    }

    public final i5 a(Object obj) {
        obj.getClass();
        b(this.f33275b + 1);
        Object[] objArr = this.f33274a;
        int i10 = this.f33275b;
        this.f33275b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }
}
