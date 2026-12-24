package p224o4;

import X3.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ResourceDecoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f41657a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f41658b = new HashMap();

    /* JADX INFO: compiled from: ResourceDecoderRegistry.java */
    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f41659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f41660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k<T, R> f41661c;

        public a(Class<T> cls, Class<R> cls2, k<T, R> kVar) {
            this.f41659a = cls;
            this.f41660b = cls2;
            this.f41661c = kVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f41659a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f41660b);
        }
    }

    private synchronized List<a<?, ?>> c(String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f41657a.contains(str)) {
                this.f41657a.add(str);
            }
            arrayList = this.f41658b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f41658b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized <T, R> void a(String str, k<T, R> kVar, Class<T> cls, Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, kVar));
    }

    public synchronized <T, R> List<k<T, R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f41657a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f41658b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f41661c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f41657a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f41658b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f41660b)) {
                        arrayList.add(aVar.f41660b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void e(String str, k<T, R> kVar, Class<T> cls, Class<R> cls2) {
        c(str).add(0, new a<>(cls, cls2, kVar));
    }

    public synchronized void f(List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f41657a);
            this.f41657a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f41657a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f41657a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
