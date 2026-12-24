package p354x;

import A.C0649x0;
import A.J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p340w0.f;

/* JADX INFO: renamed from: x.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3252q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3252q f48619c = new a().c(0).b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3252q f48620d = new a().c(1).b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<InterfaceC3249n> f48621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f48622b;

    /* JADX INFO: renamed from: x.q$a */
    /* JADX INFO: compiled from: CameraSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedHashSet<InterfaceC3249n> f48623a = new LinkedHashSet<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f48624b;

        public a a(InterfaceC3249n interfaceC3249n) {
            this.f48623a.add(interfaceC3249n);
            return this;
        }

        public C3252q b() {
            return new C3252q(this.f48623a, this.f48624b);
        }

        public a c(int i10) {
            f.j(i10 != -1, "The specified lens facing is invalid.");
            this.f48623a.add(new C0649x0(i10));
            return this;
        }
    }

    C3252q(LinkedHashSet<InterfaceC3249n> linkedHashSet, String str) {
        this.f48621a = linkedHashSet;
        this.f48622b = str;
    }

    public LinkedHashSet<J> a(LinkedHashSet<J> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<J> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().d());
        }
        List<InterfaceC3250o> listB = b(arrayList);
        LinkedHashSet<J> linkedHashSet2 = new LinkedHashSet<>();
        for (J j10 : linkedHashSet) {
            if (listB.contains(j10.d())) {
                linkedHashSet2.add(j10);
            }
        }
        return linkedHashSet2;
    }

    public List<InterfaceC3250o> b(List<InterfaceC3250o> list) {
        List<InterfaceC3250o> arrayList = new ArrayList<>(list);
        Iterator<InterfaceC3249n> it = this.f48621a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet<InterfaceC3249n> c() {
        return this.f48621a;
    }

    public Integer d() {
        Integer num = null;
        for (InterfaceC3249n interfaceC3249n : this.f48621a) {
            if (interfaceC3249n instanceof C0649x0) {
                Integer numValueOf = Integer.valueOf(((C0649x0) interfaceC3249n).c());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public J e(LinkedHashSet<J> linkedHashSet) {
        Iterator<J> it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
