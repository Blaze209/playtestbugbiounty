package p044c8;

import java.util.Comparator;

/* JADX INFO: renamed from: c8.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1830s0 implements Comparator {
    C1830s0() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        A0 a10 = (A0) obj;
        A0 a11 = (A0) obj2;
        C1828r0 c1828r0 = new C1828r0(a10);
        C1828r0 c1828r1 = new C1828r0(a11);
        while (c1828r0.hasNext() && c1828r1.hasNext()) {
            int iCompareTo = Integer.valueOf(c1828r0.zza() & 255).compareTo(Integer.valueOf(c1828r1.zza() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(a10.f()).compareTo(Integer.valueOf(a11.f()));
    }
}
