package p388z3;

import F3.j;
import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public class l implements m, j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f50554d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f50556f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f50551a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f50552b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f50553c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<m> f50555e = new ArrayList();

    /* JADX INFO: compiled from: MergePathsContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f50557a;

        static {
            int[] iArr = new int[j.a.values().length];
            f50557a = iArr;
            try {
                iArr[j.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50557a[j.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50557a[j.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50557a[j.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50557a[j.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(j jVar) {
        this.f50554d = jVar.c();
        this.f50556f = jVar;
    }

    private void a() {
        for (int i10 = 0; i10 < this.f50555e.size(); i10++) {
            this.f50553c.addPath(this.f50555e.get(i10).m());
        }
    }

    @TargetApi(19)
    private void d(Path.Op op) {
        this.f50552b.reset();
        this.f50551a.reset();
        for (int size = this.f50555e.size() - 1; size >= 1; size--) {
            m mVar = this.f50555e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List<m> listK = dVar.k();
                for (int size2 = listK.size() - 1; size2 >= 0; size2--) {
                    Path pathM = listK.get(size2).m();
                    pathM.transform(dVar.l());
                    this.f50552b.addPath(pathM);
                }
            } else {
                this.f50552b.addPath(mVar.m());
            }
        }
        m mVar2 = this.f50555e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> listK2 = dVar2.k();
            for (int i10 = 0; i10 < listK2.size(); i10++) {
                Path pathM2 = listK2.get(i10).m();
                pathM2.transform(dVar2.l());
                this.f50551a.addPath(pathM2);
            }
        } else {
            this.f50551a.set(mVar2.m());
        }
        this.f50553c.op(this.f50551a, this.f50552b, op);
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < this.f50555e.size(); i10++) {
            this.f50555e.get(i10).c(list, list2);
        }
    }

    @Override // p388z3.j
    public void g(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f50555e.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // p388z3.m
    public Path m() {
        this.f50553c.reset();
        if (this.f50556f.d()) {
            return this.f50553c;
        }
        int i10 = a.f50557a[this.f50556f.b().ordinal()];
        if (i10 == 1) {
            a();
        } else if (i10 == 2) {
            d(Path.Op.UNION);
        } else if (i10 == 3) {
            d(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            d(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            d(Path.Op.XOR);
        }
        return this.f50553c;
    }
}
