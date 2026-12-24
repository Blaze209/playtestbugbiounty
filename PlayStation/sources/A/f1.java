package A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SurfaceCombination.java */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<g1> f197a = new ArrayList();

    private static void b(List<int[]> list, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    iArr[i11] = i12;
                    b(list, i10, iArr, i11 + 1);
                    break;
                } else if (i12 == iArr[i13]) {
                    break;
                } else {
                    i13++;
                }
            }
        }
    }

    private List<int[]> c(int i10) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public boolean a(g1 g1Var) {
        return this.f197a.add(g1Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public List<g1> d(List<g1> list) {
        int i10;
        boolean zG;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f197a.size()) {
            return null;
        }
        List<int[]> listC = c(this.f197a.size());
        g1[] g1VarArr = new g1[list.size()];
        Iterator<int[]> it = listC.iterator();
        do {
            i10 = 0;
            if (it.hasNext()) {
                int[] next = it.next();
                zG = true;
                while (i10 < this.f197a.size()) {
                    if (next[i10] < list.size()) {
                        zG &= this.f197a.get(i10).g(list.get(next[i10]));
                        if (!zG) {
                            break;
                        }
                        g1VarArr[next[i10]] = this.f197a.get(i10);
                    }
                    i10++;
                }
            }
            if (i10 != 0) {
                return Arrays.asList(g1VarArr);
            }
            return null;
        } while (!zG);
        i10 = 1;
        if (i10 != 0) {
            return Arrays.asList(g1VarArr);
        }
        return null;
    }
}
