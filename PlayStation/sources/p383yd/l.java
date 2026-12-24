package p383yd;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.a0;
import Vc.m0;
import java.util.Comparator;

/* JADX INFO: compiled from: MemberComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements Comparator<InterfaceC1174m> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l f50087q = new l();

    private l() {
    }

    private static Integer b(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        int iC = c(interfaceC1174m2) - c(interfaceC1174m);
        if (iC != 0) {
            return Integer.valueOf(iC);
        }
        if (i.B(interfaceC1174m) && i.B(interfaceC1174m2)) {
            return 0;
        }
        int iCompareTo = interfaceC1174m.getName().compareTo(interfaceC1174m2.getName());
        if (iCompareTo != 0) {
            return Integer.valueOf(iCompareTo);
        }
        return null;
    }

    private static int c(InterfaceC1174m interfaceC1174m) {
        if (i.B(interfaceC1174m)) {
            return 8;
        }
        if (interfaceC1174m instanceof InterfaceC1173l) {
            return 7;
        }
        if (interfaceC1174m instanceof a0) {
            return ((a0) interfaceC1174m).j0() == null ? 6 : 5;
        }
        if (interfaceC1174m instanceof InterfaceC1186z) {
            return ((InterfaceC1186z) interfaceC1174m).j0() == null ? 4 : 3;
        }
        if (interfaceC1174m instanceof InterfaceC1166e) {
            return 2;
        }
        return interfaceC1174m instanceof m0 ? 1 : 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        Integer numB = b(interfaceC1174m, interfaceC1174m2);
        if (numB != null) {
            return numB.intValue();
        }
        return 0;
    }
}
