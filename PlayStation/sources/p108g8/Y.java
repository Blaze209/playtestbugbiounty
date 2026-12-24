package p108g8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
class Y extends Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f34879a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f34880b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f34881c;

    Y(int i10) {
    }

    private final void d(int i10) {
        Object[] objArr = this.f34879a;
        int length = objArr.length;
        if (length >= i10) {
            if (this.f34881c) {
                this.f34879a = (Object[]) objArr.clone();
                this.f34881c = false;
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
        this.f34879a = Arrays.copyOf(objArr, i11);
        this.f34881c = false;
    }

    public final Y b(Object obj) {
        obj.getClass();
        d(this.f34880b + 1);
        Object[] objArr = this.f34879a;
        int i10 = this.f34880b;
        this.f34880b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    public final Z c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            d(this.f34880b + collection.size());
            if (collection instanceof AbstractC2347a0) {
                this.f34880b = ((AbstractC2347a0) collection).b(this.f34879a, this.f34880b);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }
}
