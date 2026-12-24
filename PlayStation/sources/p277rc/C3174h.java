package p277rc;

import Lc.g;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: rc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001NB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00028\u0000¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00028\u0000¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00028\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b)\u0010(J\r\u0010*\u001a\u00028\u0000¢\u0006\u0004\b*\u0010(J\u0017\u0010+\u001a\u00020 2\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b+\u0010-J\u001d\u0010.\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b.\u0010/J%\u0010.\u001a\u00020 2\u0006\u0010\f\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b.\u00100J\u0018\u00101\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b1\u00102J \u00103\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010#\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020 2\u0006\u0010#\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b5\u0010,J\u0017\u00106\u001a\u00020\u00052\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00052\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u00107J\u0017\u00109\u001a\u00020 2\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b9\u0010,J\u0017\u0010:\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b:\u00102J\u001d\u0010;\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b;\u0010/J\u001d\u0010<\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b<\u0010/J\u000f\u0010=\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010\u0004J)\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00010?\"\u0004\b\u0001\u0010>2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0?H\u0016¢\u0006\u0004\bA\u0010DJ\u001f\u0010E\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0014¢\u0006\u0004\bE\u0010\u001aR\u0016\u0010G\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010FR\u001e\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010HR$\u0010M\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b)\u0010F\u001a\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lrc/h;", "E", "Lrc/e;", "<init>", "()V", "", "minCapacity", "Lqc/E;", "p", "(I)V", "newCapacity", "n", "index", "t", "(I)I", "r", "q", "o", "internalIndex", "", "elements", "m", "(ILjava/util/Collection;)V", "fromIndex", "toIndex", "w", "(II)V", "x", "internalFromIndex", "internalToIndex", "s", "u", "", "isEmpty", "()Z", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "()Ljava/lang/Object;", "v", "removeLast", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "c", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", "I", "head", "[Ljava/lang/Object;", "elementData", "<set-?>", "b", "()I", "size", "a", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3174h<E> extends AbstractC3171e<E> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Object[] f45793x = new Object[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int head;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private Object[] elementData = f45793x;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int size;

    private final void m(int internalIndex, Collection<? extends E> elements) {
        Iterator<? extends E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i10 = this.head;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.elementData[i11] = it.next();
        }
        this.size = size() + elements.size();
    }

    private final void n(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        C3175i.i(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i10 = this.head;
        C3175i.i(objArr3, objArr, length - i10, 0, i10);
        this.head = 0;
        this.elementData = objArr;
    }

    private final int o(int index) {
        return index == 0 ? C3175i.I(this.elementData) : index - 1;
    }

    private final void p(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f45793x) {
            this.elementData = new Object[g.d(minCapacity, 10)];
        } else {
            n(AbstractC3169c.INSTANCE.e(objArr.length, minCapacity));
        }
    }

    private final int q(int index) {
        if (index == C3175i.I(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    private final int r(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    private final void s(int internalFromIndex, int internalToIndex) {
        if (internalFromIndex < internalToIndex) {
            C3175i.o(this.elementData, null, internalFromIndex, internalToIndex);
            return;
        }
        Object[] objArr = this.elementData;
        C3175i.o(objArr, null, internalFromIndex, objArr.length);
        C3175i.o(this.elementData, null, 0, internalToIndex);
    }

    private final int t(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    private final void u() {
        ((AbstractList) this).modCount++;
    }

    private final void w(int fromIndex, int toIndex) {
        int iT = t(this.head + (fromIndex - 1));
        int iT2 = t(this.head + (toIndex - 1));
        while (fromIndex > 0) {
            int i10 = iT + 1;
            int iMin = Math.min(fromIndex, Math.min(i10, iT2 + 1));
            Object[] objArr = this.elementData;
            int i11 = iT2 - iMin;
            int i12 = iT - iMin;
            C3175i.i(objArr, objArr, i11 + 1, i12 + 1, i10);
            iT = r(i12);
            iT2 = r(i11);
            fromIndex -= iMin;
        }
    }

    private final void x(int fromIndex, int toIndex) {
        int iT = t(this.head + toIndex);
        int iT2 = t(this.head + fromIndex);
        int size = size();
        while (true) {
            size -= toIndex;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.elementData;
            toIndex = Math.min(size, Math.min(objArr.length - iT, objArr.length - iT2));
            Object[] objArr2 = this.elementData;
            int i10 = iT + toIndex;
            C3175i.i(objArr2, objArr2, iT2, iT, i10);
            iT = t(i10);
            iT2 = t(iT2 + toIndex);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        l.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        u();
        p(size() + elements.size());
        m(t(this.head + size()), elements);
        return true;
    }

    public final void addFirst(E element) {
        u();
        p(size() + 1);
        int iO = o(this.head);
        this.head = iO;
        this.elementData[iO] = element;
        this.size = size() + 1;
    }

    public final void addLast(E element) {
        u();
        p(size() + 1);
        this.elementData[t(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // p277rc.AbstractC3171e
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // p277rc.AbstractC3171e
    public E c(int index) {
        AbstractC3169c.INSTANCE.b(index, size());
        if (index == C3181o.n(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        u();
        int iT = t(this.head + index);
        E e10 = (E) this.elementData[iT];
        if (index < (size() >> 1)) {
            int i10 = this.head;
            if (iT >= i10) {
                Object[] objArr = this.elementData;
                C3175i.i(objArr, objArr, i10 + 1, i10, iT);
            } else {
                Object[] objArr2 = this.elementData;
                C3175i.i(objArr2, objArr2, 1, 0, iT);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i11 = this.head;
                C3175i.i(objArr3, objArr3, i11 + 1, i11, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i12 = this.head;
            objArr4[i12] = null;
            this.head = q(i12);
        } else {
            int iT2 = t(this.head + C3181o.n(this));
            if (iT <= iT2) {
                Object[] objArr5 = this.elementData;
                C3175i.i(objArr5, objArr5, iT, iT + 1, iT2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                C3175i.i(objArr6, objArr6, iT, iT + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                C3175i.i(objArr7, objArr7, 0, 1, iT2 + 1);
            }
            this.elementData[iT2] = null;
        }
        this.size = size() - 1;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            u();
            s(this.head, t(this.head + size()));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        AbstractC3169c.INSTANCE.b(index, size());
        return (E) this.elementData[t(this.head + index)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i10;
        int iT = t(this.head + size());
        int length = this.head;
        if (length < iT) {
            while (length < iT) {
                if (l.c(element, this.elementData[length])) {
                    i10 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iT) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (length < length2) {
            if (l.c(element, this.elementData[length])) {
                i10 = this.head;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iT; i11++) {
            if (l.c(element, this.elementData[i11])) {
                length = i11 + this.elementData.length;
                i10 = this.head;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int I10;
        int i10;
        int iT = t(this.head + size());
        int i11 = this.head;
        if (i11 < iT) {
            I10 = iT - 1;
            if (i11 <= I10) {
                while (!l.c(element, this.elementData[I10])) {
                    if (I10 != i11) {
                        I10--;
                    }
                }
                i10 = this.head;
                return I10 - i10;
            }
            return -1;
        }
        if (i11 > iT) {
            for (int i12 = iT - 1; -1 < i12; i12--) {
                if (l.c(element, this.elementData[i12])) {
                    I10 = i12 + this.elementData.length;
                    i10 = this.head;
                    return I10 - i10;
                }
            }
            I10 = C3175i.I(this.elementData);
            int i13 = this.head;
            if (i13 <= I10) {
                while (!l.c(element, this.elementData[I10])) {
                    if (I10 != i13) {
                        I10--;
                    }
                }
                i10 = this.head;
                return I10 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        int iT;
        l.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iT2 = t(this.head + size());
            int i10 = this.head;
            if (i10 < iT2) {
                iT = i10;
                while (i10 < iT2) {
                    Object obj = this.elementData[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.elementData[iT] = obj;
                        iT++;
                    }
                    i10++;
                }
                C3175i.o(this.elementData, null, iT, iT2);
            } else {
                int length = this.elementData.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.elementData[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iT = t(i11);
                for (int i12 = 0; i12 < iT2; i12++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.elementData[iT] = obj3;
                        iT = q(iT);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                u();
                this.size = r(iT - this.head);
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        u();
        Object[] objArr = this.elementData;
        int i10 = this.head;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.head = q(i10);
        this.size = size() - 1;
        return e10;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        u();
        int iT = t(this.head + C3181o.n(this));
        Object[] objArr = this.elementData;
        E e10 = (E) objArr[iT];
        objArr[iT] = null;
        this.size = size() - 1;
        return e10;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        AbstractC3169c.INSTANCE.d(fromIndex, toIndex, size());
        int i10 = toIndex - fromIndex;
        if (i10 == 0) {
            return;
        }
        if (i10 == size()) {
            clear();
            return;
        }
        if (i10 == 1) {
            remove(fromIndex);
            return;
        }
        u();
        if (fromIndex < size() - toIndex) {
            w(fromIndex, toIndex);
            int iT = t(this.head + i10);
            s(this.head, iT);
            this.head = iT;
        } else {
            x(fromIndex, toIndex);
            int iT2 = t(this.head + size());
            s(r(iT2 - i10), iT2);
        }
        this.size = size() - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        int iT;
        l.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iT2 = t(this.head + size());
            int i10 = this.head;
            if (i10 < iT2) {
                iT = i10;
                while (i10 < iT2) {
                    Object obj = this.elementData[i10];
                    if (elements.contains(obj)) {
                        this.elementData[iT] = obj;
                        iT++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                C3175i.o(this.elementData, null, iT, iT2);
            } else {
                int length = this.elementData.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iT = t(i11);
                for (int i12 = 0; i12 < iT2; i12++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iT] = obj3;
                        iT = q(iT);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                u();
                this.size = r(iT - this.head);
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        AbstractC3169c.INSTANCE.b(index, size());
        int iT = t(this.head + index);
        Object[] objArr = this.elementData;
        E e10 = (E) objArr[iT];
        objArr[iT] = element;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        l.g(array, "array");
        if (array.length < size()) {
            array = (T[]) C3176j.a(array, size());
        }
        int iT = t(this.head + size());
        int i10 = this.head;
        if (i10 < iT) {
            C3175i.l(this.elementData, array, 0, i10, iT, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            C3175i.i(objArr, array, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            C3175i.i(objArr2, array, objArr2.length - this.head, 0, iT);
        }
        return (T[]) C3181o.f(size(), array);
    }

    public final E v() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        AbstractC3169c.INSTANCE.c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        u();
        p(size() + 1);
        int iT = t(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iO = o(iT);
            int iO2 = o(this.head);
            int i10 = this.head;
            if (iO >= i10) {
                Object[] objArr = this.elementData;
                objArr[iO2] = objArr[i10];
                C3175i.i(objArr, objArr, i10, i10 + 1, iO + 1);
            } else {
                Object[] objArr2 = this.elementData;
                C3175i.i(objArr2, objArr2, i10 - 1, i10, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                C3175i.i(objArr3, objArr3, 0, 1, iO + 1);
            }
            this.elementData[iO] = element;
            this.head = iO2;
        } else {
            int iT2 = t(this.head + size());
            if (iT < iT2) {
                Object[] objArr4 = this.elementData;
                C3175i.i(objArr4, objArr4, iT + 1, iT, iT2);
            } else {
                Object[] objArr5 = this.elementData;
                C3175i.i(objArr5, objArr5, 1, 0, iT2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                C3175i.i(objArr6, objArr6, iT + 1, iT, objArr6.length - 1);
            }
            this.elementData[iT] = element;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        l.g(elements, "elements");
        AbstractC3169c.INSTANCE.c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        u();
        p(size() + elements.size());
        int iT = t(this.head + size());
        int iT2 = t(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i10 = this.head;
            int length = i10 - size;
            if (iT2 < i10) {
                Object[] objArr = this.elementData;
                C3175i.i(objArr, objArr, length, i10, objArr.length);
                if (size >= iT2) {
                    Object[] objArr2 = this.elementData;
                    C3175i.i(objArr2, objArr2, objArr2.length - size, 0, iT2);
                } else {
                    Object[] objArr3 = this.elementData;
                    C3175i.i(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    C3175i.i(objArr4, objArr4, 0, size, iT2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                C3175i.i(objArr5, objArr5, length, i10, iT2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i11 = iT2 - i10;
                int length2 = objArr6.length - length;
                if (length2 >= i11) {
                    C3175i.i(objArr6, objArr6, length, i10, iT2);
                } else {
                    C3175i.i(objArr6, objArr6, length, i10, i10 + length2);
                    Object[] objArr7 = this.elementData;
                    C3175i.i(objArr7, objArr7, 0, this.head + length2, iT2);
                }
            }
            this.head = length;
            m(r(iT2 - size), elements);
        } else {
            int i12 = iT2 + size;
            if (iT2 < iT) {
                int i13 = size + iT;
                Object[] objArr8 = this.elementData;
                if (i13 <= objArr8.length) {
                    C3175i.i(objArr8, objArr8, i12, iT2, iT);
                } else if (i12 >= objArr8.length) {
                    C3175i.i(objArr8, objArr8, i12 - objArr8.length, iT2, iT);
                } else {
                    int length3 = iT - (i13 - objArr8.length);
                    C3175i.i(objArr8, objArr8, 0, length3, iT);
                    Object[] objArr9 = this.elementData;
                    C3175i.i(objArr9, objArr9, i12, iT2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                C3175i.i(objArr10, objArr10, size, 0, iT);
                Object[] objArr11 = this.elementData;
                if (i12 >= objArr11.length) {
                    C3175i.i(objArr11, objArr11, i12 - objArr11.length, iT2, objArr11.length);
                } else {
                    C3175i.i(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    C3175i.i(objArr12, objArr12, i12, iT2, objArr12.length - size);
                }
            }
            m(iT2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
