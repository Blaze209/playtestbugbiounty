package A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: A.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCaptureCallbacks.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0635q {

    /* JADX INFO: renamed from: A.q$a */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    public static final class a extends AbstractC0633p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<AbstractC0633p> f309a = new ArrayList();

        a(List<AbstractC0633p> list) {
            for (AbstractC0633p abstractC0633p : list) {
                if (!(abstractC0633p instanceof b)) {
                    this.f309a.add(abstractC0633p);
                }
            }
        }

        @Override // A.AbstractC0633p
        public void a(int i10) {
            Iterator<AbstractC0633p> it = this.f309a.iterator();
            while (it.hasNext()) {
                it.next().a(i10);
            }
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
            Iterator<AbstractC0633p> it = this.f309a.iterator();
            while (it.hasNext()) {
                it.next().b(i10, interfaceC0652z);
            }
        }

        @Override // A.AbstractC0633p
        public void c(int i10, r rVar) {
            Iterator<AbstractC0633p> it = this.f309a.iterator();
            while (it.hasNext()) {
                it.next().c(i10, rVar);
            }
        }

        @Override // A.AbstractC0633p
        public void d(int i10, int i11) {
            Iterator<AbstractC0633p> it = this.f309a.iterator();
            while (it.hasNext()) {
                it.next().d(i10, i11);
            }
        }

        @Override // A.AbstractC0633p
        public void e(int i10) {
            Iterator<AbstractC0633p> it = this.f309a.iterator();
            while (it.hasNext()) {
                it.next().e(i10);
            }
        }

        public List<AbstractC0633p> f() {
            return this.f309a;
        }
    }

    static AbstractC0633p a(List<AbstractC0633p> list) {
        if (list.isEmpty()) {
            return c();
        }
        return list.size() == 1 ? list.get(0) : new a(list);
    }

    public static AbstractC0633p b(AbstractC0633p... abstractC0633pArr) {
        return a(Arrays.asList(abstractC0633pArr));
    }

    public static AbstractC0633p c() {
        return new b();
    }

    /* JADX INFO: renamed from: A.q$b */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    static final class b extends AbstractC0633p {
        b() {
        }

        @Override // A.AbstractC0633p
        public void e(int i10) {
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
        }

        @Override // A.AbstractC0633p
        public void c(int i10, r rVar) {
        }
    }
}
