package A;

import java.util.ArrayList;
import java.util.List;
import p354x.InterfaceC3249n;
import p354x.InterfaceC3250o;

/* JADX INFO: renamed from: A.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LensFacingCameraFilter.java */
/* JADX INFO: loaded from: classes.dex */
public class C0649x0 implements InterfaceC3249n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f414b;

    public C0649x0(int i10) {
        this.f414b = i10;
    }

    @Override // p354x.InterfaceC3249n
    public List<InterfaceC3250o> b(List<InterfaceC3250o> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC3250o interfaceC3250o : list) {
            p340w0.f.b(interfaceC3250o instanceof I, "The camera info doesn't contain internal implementation.");
            if (interfaceC3250o.k() == this.f414b) {
                arrayList.add(interfaceC3250o);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f414b;
    }
}
