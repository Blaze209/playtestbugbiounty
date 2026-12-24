package p224o4;

import X3.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ResourceEncoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f41662a = new ArrayList();

    /* JADX INFO: compiled from: ResourceEncoderRegistry.java */
    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f41663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l<T> f41664b;

        a(Class<T> cls, l<T> lVar) {
            this.f41663a = cls;
            this.f41664b = lVar;
        }

        boolean a(Class<?> cls) {
            return this.f41663a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(Class<Z> cls, l<Z> lVar) {
        this.f41662a.add(new a<>(cls, lVar));
    }

    public synchronized <Z> l<Z> b(Class<Z> cls) {
        int size = this.f41662a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a<?> aVar = this.f41662a.get(i10);
            if (aVar.a(cls)) {
                return (l<Z>) aVar.f41664b;
            }
        }
        return null;
    }
}
