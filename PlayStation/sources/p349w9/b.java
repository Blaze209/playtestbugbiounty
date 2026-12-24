package p349w9;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.i;

/* JADX INFO: compiled from: ComponentMonitor.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements i {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c(String str, C1738c c1738c, InterfaceC1739d interfaceC1739d) {
        try {
            c.b(str);
            return c1738c.h().a(interfaceC1739d);
        } finally {
            c.a();
        }
    }

    @Override // p029b9.i
    public List<C1738c<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C1738c<?> c1738cT : componentRegistrar.getComponents()) {
            final String strI = c1738cT.i();
            if (strI != null) {
                c1738cT = c1738cT.t(new g() { // from class: w9.a
                    @Override // p029b9.g
                    public final Object a(InterfaceC1739d interfaceC1739d) {
                        return b.c(strI, c1738cT, interfaceC1739d);
                    }
                });
            }
            arrayList.add(c1738cT);
        }
        return arrayList;
    }
}
