package p224o4;

import X3.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0471a<?>> f41648a = new ArrayList();

    /* JADX INFO: renamed from: o4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C0471a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f41649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d<T> f41650b;

        C0471a(Class<T> cls, d<T> dVar) {
            this.f41649a = cls;
            this.f41650b = dVar;
        }

        boolean a(Class<?> cls) {
            return this.f41649a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, d<T> dVar) {
        this.f41648a.add(new C0471a<>(cls, dVar));
    }

    public synchronized <T> d<T> b(Class<T> cls) {
        for (C0471a<?> c0471a : this.f41648a) {
            if (c0471a.a(cls)) {
                return (d<T>) c0471a.f41650b;
            }
        }
        return null;
    }
}
