package p177l2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p021b1.a;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: WebvttSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class j implements p054d2.j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<d> f39039q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long[] f39040u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long[] f39041v;

    public j(List<d> list) {
        this.f39039q = Collections.unmodifiableList(new ArrayList(list));
        this.f39040u = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f39040u;
            jArr[i11] = dVar.f39010b;
            jArr[i11 + 1] = dVar.f39011c;
        }
        long[] jArr2 = this.f39040u;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f39041v = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int c(d dVar, d dVar2) {
        return Long.compare(dVar.f39010b, dVar2.f39010b);
    }

    @Override // p054d2.j
    public int b(long j10) {
        int iG = S.g(this.f39041v, j10, false, false);
        if (iG < this.f39041v.length) {
            return iG;
        }
        return -1;
    }

    @Override // p054d2.j
    public long d(int i10) {
        C1774a.a(i10 >= 0);
        C1774a.a(i10 < this.f39041v.length);
        return this.f39041v[i10];
    }

    @Override // p054d2.j
    public List<a> e(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f39039q.size(); i10++) {
            long[] jArr = this.f39040u;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = this.f39039q.get(i10);
                a aVar = dVar.f39009a;
                if (aVar.f21750e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: l2.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return j.c((d) obj, (d) obj2);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((d) arrayList2.get(i12)).f39009a.a().h((-1) - i12, 1).a());
        }
        return arrayList;
    }

    @Override // p054d2.j
    public int f() {
        return this.f39041v.length;
    }
}
