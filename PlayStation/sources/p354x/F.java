package p354x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p340w0.f;

/* JADX INFO: compiled from: FocusMeteringAction.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C3242j0> f48445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<C3242j0> f48446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<C3242j0> f48447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f48448d;

    /* JADX INFO: compiled from: FocusMeteringAction.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<C3242j0> f48449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List<C3242j0> f48450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<C3242j0> f48451c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f48452d;

        public a(C3242j0 c3242j0) {
            this(c3242j0, 7);
        }

        public a a(C3242j0 c3242j0, int i10) {
            boolean z10 = false;
            f.b(c3242j0 != null, "Point cannot be null.");
            if (i10 >= 1 && i10 <= 7) {
                z10 = true;
            }
            f.b(z10, "Invalid metering mode " + i10);
            if ((i10 & 1) != 0) {
                this.f48449a.add(c3242j0);
            }
            if ((i10 & 2) != 0) {
                this.f48450b.add(c3242j0);
            }
            if ((i10 & 4) != 0) {
                this.f48451c.add(c3242j0);
            }
            return this;
        }

        public F b() {
            return new F(this);
        }

        public a c(int i10) {
            if ((i10 & 1) != 0) {
                this.f48449a.clear();
            }
            if ((i10 & 2) != 0) {
                this.f48450b.clear();
            }
            if ((i10 & 4) != 0) {
                this.f48451c.clear();
            }
            return this;
        }

        public a(C3242j0 c3242j0, int i10) {
            this.f48449a = new ArrayList();
            this.f48450b = new ArrayList();
            this.f48451c = new ArrayList();
            this.f48452d = 5000L;
            a(c3242j0, i10);
        }

        public a(F f10) {
            ArrayList arrayList = new ArrayList();
            this.f48449a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f48450b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f48451c = arrayList3;
            this.f48452d = 5000L;
            arrayList.addAll(f10.c());
            arrayList2.addAll(f10.b());
            arrayList3.addAll(f10.d());
            this.f48452d = f10.a();
        }
    }

    F(a aVar) {
        this.f48445a = Collections.unmodifiableList(aVar.f48449a);
        this.f48446b = Collections.unmodifiableList(aVar.f48450b);
        this.f48447c = Collections.unmodifiableList(aVar.f48451c);
        this.f48448d = aVar.f48452d;
    }

    public long a() {
        return this.f48448d;
    }

    public List<C3242j0> b() {
        return this.f48446b;
    }

    public List<C3242j0> c() {
        return this.f48445a;
    }

    public List<C3242j0> d() {
        return this.f48447c;
    }

    public boolean e() {
        return this.f48448d > 0;
    }
}
