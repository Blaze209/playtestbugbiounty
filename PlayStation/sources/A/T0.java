package A;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Quirks.java */
/* JADX INFO: loaded from: classes.dex */
public class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<P0> f81a;

    public T0(List<P0> list) {
        this.f81a = new ArrayList(list);
    }

    public static String d(T0 t10) {
        ArrayList arrayList = new ArrayList();
        Iterator<P0> it = t10.f81a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public boolean a(Class<? extends P0> cls) {
        Iterator<P0> it = this.f81a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }

    public <T extends P0> T b(Class<T> cls) {
        Iterator<P0> it = this.f81a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    public <T extends P0> List<T> c(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (P0 p10 : this.f81a) {
            if (cls.isAssignableFrom(p10.getClass())) {
                arrayList.add(p10);
            }
        }
        return arrayList;
    }
}
