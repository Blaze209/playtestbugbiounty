package Dd;

import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.h0;
import Yc.K;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p128hd.k;
import p277rc.C3181o;

/* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f> f1647b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(List<? extends f> inner) {
        l.g(inner, "inner");
        this.f1647b = inner;
    }

    @Override // Dd.f
    public void a(InterfaceC1166e thisDescriptor, p323ud.f name, List<InterfaceC1166e> result, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(name, "name");
        l.g(result, "result");
        l.g(c10, "c");
        Iterator<T> it = this.f1647b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(thisDescriptor, name, result, c10);
        }
    }

    @Override // Dd.f
    public K b(InterfaceC1166e thisDescriptor, K propertyDescriptor, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(propertyDescriptor, "propertyDescriptor");
        l.g(c10, "c");
        Iterator<T> it = this.f1647b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((f) it.next()).b(thisDescriptor, propertyDescriptor, c10);
        }
        return propertyDescriptor;
    }

    @Override // Dd.f
    public void c(InterfaceC1166e thisDescriptor, List<InterfaceC1165d> result, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(result, "result");
        l.g(c10, "c");
        Iterator<T> it = this.f1647b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).c(thisDescriptor, result, c10);
        }
    }

    @Override // Dd.f
    public List<p323ud.f> d(InterfaceC1166e thisDescriptor, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(c10, "c");
        List<f> list = this.f1647b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C3181o.C(arrayList, ((f) it.next()).d(thisDescriptor, c10));
        }
        return arrayList;
    }

    @Override // Dd.f
    public void e(InterfaceC1166e thisDescriptor, p323ud.f name, Collection<h0> result, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(name, "name");
        l.g(result, "result");
        l.g(c10, "c");
        Iterator<T> it = this.f1647b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).e(thisDescriptor, name, result, c10);
        }
    }

    @Override // Dd.f
    public List<p323ud.f> f(InterfaceC1166e thisDescriptor, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(c10, "c");
        List<f> list = this.f1647b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C3181o.C(arrayList, ((f) it.next()).f(thisDescriptor, c10));
        }
        return arrayList;
    }

    @Override // Dd.f
    public List<p323ud.f> g(InterfaceC1166e thisDescriptor, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(c10, "c");
        List<f> list = this.f1647b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C3181o.C(arrayList, ((f) it.next()).g(thisDescriptor, c10));
        }
        return arrayList;
    }

    @Override // Dd.f
    public void h(InterfaceC1166e thisDescriptor, p323ud.f name, Collection<h0> result, k c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(name, "name");
        l.g(result, "result");
        l.g(c10, "c");
        Iterator<T> it = this.f1647b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).h(thisDescriptor, name, result, c10);
        }
    }
}
