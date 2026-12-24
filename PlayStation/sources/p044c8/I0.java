package p044c8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class I0 extends R0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A f22630q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f22631u;

    I0(A a10) throws H0 {
        a10.getClass();
        this.f22630q = a10;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            A a11 = this.f22630q;
            if (i10 >= a11.size()) {
                break;
            }
            int iD = ((R0) a11.get(i10)).d();
            if (i11 < iD) {
                i11 = iD;
            }
            i10++;
        }
        int i12 = i11 + 1;
        this.f22631u = i12;
        if (i12 > 4) {
            throw new H0("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p044c8.R0
    protected final int b() {
        return R0.f((byte) -128);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        R0 r10 = (R0) obj;
        if (R0.f((byte) -128) != r10.b()) {
            return R0.f((byte) -128) - r10.b();
        }
        I0 i10 = (I0) r10;
        A a10 = this.f22630q;
        int size = a10.size();
        A a11 = i10.f22630q;
        if (size != a11.size()) {
            return a10.size() - a11.size();
        }
        int i11 = 0;
        while (true) {
            A a12 = this.f22630q;
            if (i11 >= a12.size()) {
                return 0;
            }
            int iCompareTo = ((R0) a12.get(i11)).compareTo((R0) i10.f22630q.get(i11));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i11++;
        }
    }

    @Override // p044c8.R0
    protected final int d() {
        return this.f22631u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && I0.class == obj.getClass()) {
            return this.f22630q.equals(((I0) obj).f22630q);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(R0.f((byte) -128)), this.f22630q});
    }

    public final String toString() {
        if (this.f22630q.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        A a10 = this.f22630q;
        int size = a10.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((R0) a10.get(i10)).toString().replace("\n", "\n  "));
        }
        C1808h c1808hA = C1808h.a(",\n  ");
        StringBuilder sb2 = new StringBuilder("[\n  ");
        try {
            c1808hA.b(sb2, arrayList.iterator());
            sb2.append("\n]");
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
