package p220o0;

import java.util.ArrayList;
import p205n0.c;

/* JADX INFO: compiled from: WidgetContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends e {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ArrayList<e> f41506w0 = new ArrayList<>();

    public void K0() {
        ArrayList<e> arrayList = this.f41506w0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f41506w0.get(i10);
            if (eVar instanceof m) {
                ((m) eVar).K0();
            }
        }
    }

    public void L0(e eVar) {
        this.f41506w0.remove(eVar);
        eVar.w0(null);
    }

    public void M0() {
        this.f41506w0.clear();
    }

    @Override // p220o0.e
    public void Y() {
        this.f41506w0.clear();
        super.Y();
    }

    @Override // p220o0.e
    public void a0(c cVar) {
        super.a0(cVar);
        int size = this.f41506w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f41506w0.get(i10).a0(cVar);
        }
    }

    public void b(e eVar) {
        this.f41506w0.add(eVar);
        if (eVar.G() != null) {
            ((m) eVar.G()).L0(eVar);
        }
        eVar.w0(this);
    }
}
