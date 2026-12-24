package C1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: SlidingPercentile.java */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<b> f1250h = new Comparator() { // from class: C1.o
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return q.g((q.b) obj, (q.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<b> f1251i = new Comparator() { // from class: C1.p
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return q.h((q.b) obj, (q.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1252a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1258g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f1254c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f1253b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1255d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SlidingPercentile.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1261c;

        private b() {
        }
    }

    public q(int i10) {
        this.f1252a = i10;
    }

    private void d() {
        if (this.f1255d != 1) {
            Collections.sort(this.f1253b, f1250h);
            this.f1255d = 1;
        }
    }

    private void e() {
        if (this.f1255d != 0) {
            Collections.sort(this.f1253b, f1251i);
            this.f1255d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int g(b bVar, b bVar2) {
        return bVar.f1259a - bVar2.f1259a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(b bVar, b bVar2) {
        return Float.compare(bVar.f1261c, bVar2.f1261c);
    }

    public void c(int i10, float f10) {
        b bVar;
        d();
        int i11 = this.f1258g;
        if (i11 > 0) {
            b[] bVarArr = this.f1254c;
            int i12 = i11 - 1;
            this.f1258g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f1256e;
        this.f1256e = i13 + 1;
        bVar.f1259a = i13;
        bVar.f1260b = i10;
        bVar.f1261c = f10;
        this.f1253b.add(bVar);
        this.f1257f += i10;
        while (true) {
            int i14 = this.f1257f;
            int i15 = this.f1252a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = this.f1253b.get(0);
            int i17 = bVar2.f1260b;
            if (i17 <= i16) {
                this.f1257f -= i17;
                this.f1253b.remove(0);
                int i18 = this.f1258g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f1254c;
                    this.f1258g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f1260b = i17 - i16;
                this.f1257f -= i16;
            }
        }
    }

    public float f(float f10) {
        e();
        float f11 = f10 * this.f1257f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f1253b.size(); i11++) {
            b bVar = this.f1253b.get(i11);
            i10 += bVar.f1260b;
            if (i10 >= f11) {
                return bVar.f1261c;
            }
        }
        if (this.f1253b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.f1253b;
        return arrayList.get(arrayList.size() - 1).f1261c;
    }

    public void i() {
        this.f1253b.clear();
        this.f1255d = -1;
        this.f1256e = 0;
        this.f1257f = 0;
    }
}
