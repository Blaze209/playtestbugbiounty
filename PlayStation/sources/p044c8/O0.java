package p044c8;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class O0 extends R0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22642q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final H f22643u;

    O0(H h10) throws H0 {
        h10.getClass();
        this.f22643u = h10;
        AbstractC1799c0 it = h10.c().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iD = ((R0) entry.getKey()).d();
            i10 = i10 < iD ? iD : i10;
            int iD2 = ((R0) entry.getValue()).d();
            if (i10 < iD2) {
                i10 = iD2;
            }
        }
        int i11 = i10 + 1;
        this.f22642q = i11;
        if (i11 > 4) {
            throw new H0("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p044c8.R0
    protected final int b() {
        return R0.f((byte) -96);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int iCompareTo;
        int size;
        int size2;
        R0 r10 = (R0) obj;
        if (R0.f((byte) -96) != r10.b()) {
            size2 = r10.b();
            size = R0.f((byte) -96);
        } else {
            O0 o10 = (O0) r10;
            if (this.f22643u.size() == o10.f22643u.size()) {
                AbstractC1799c0 it = this.f22643u.c().iterator();
                AbstractC1799c0 it2 = o10.f22643u.c().iterator();
                do {
                    if (!it.hasNext() && !it2.hasNext()) {
                        return 0;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    int iCompareTo2 = ((R0) entry.getKey()).compareTo((R0) entry2.getKey());
                    if (iCompareTo2 != 0) {
                        return iCompareTo2;
                    }
                    iCompareTo = ((R0) entry.getValue()).compareTo((R0) entry2.getValue());
                } while (iCompareTo == 0);
                return iCompareTo;
            }
            size = this.f22643u.size();
            size2 = o10.f22643u.size();
        }
        return size - size2;
    }

    @Override // p044c8.R0
    protected final int d() {
        return this.f22642q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O0.class == obj.getClass()) {
            return this.f22643u.equals(((O0) obj).f22643u);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(R0.f((byte) -96)), this.f22643u});
    }

    public final H p() {
        return this.f22643u;
    }

    public final String toString() {
        if (this.f22643u.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC1799c0 it = this.f22643u.c().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(((R0) entry.getKey()).toString().replace("\n", "\n  "), ((R0) entry.getValue()).toString().replace("\n", "\n  "));
        }
        C1808h c1808hA = C1808h.a(",\n  ");
        StringBuilder sb2 = new StringBuilder("{\n  ");
        try {
            C1806g.a(sb2, linkedHashMap.entrySet().iterator(), c1808hA, " : ");
            sb2.append("\n}");
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
