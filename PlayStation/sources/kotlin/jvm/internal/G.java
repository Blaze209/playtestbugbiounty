package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: SpreadBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Object> f38644a;

    public G(int i10) {
        this.f38644a = new ArrayList<>(i10);
    }

    public void a(Object obj) {
        this.f38644a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f38644a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f38644a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f38644a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f38644a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f38644a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f38644a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f38644a.toArray(objArr);
    }
}
