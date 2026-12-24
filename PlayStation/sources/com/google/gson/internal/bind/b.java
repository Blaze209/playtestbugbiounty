package com.google.gson.internal.bind;

import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: CollectionTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p379y9.c f28929q;

    /* JADX INFO: compiled from: CollectionTypeAdapterFactory.java */
    private static final class a<E> extends y<Collection<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y<E> f28930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p379y9.j<? extends Collection<E>> f28931b;

        public a(com.google.gson.f fVar, Type type, y<E> yVar, p379y9.j<? extends Collection<E>> jVar) {
            this.f28930a = new m(fVar, yVar, type);
            this.f28931b = jVar;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<E> b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            Collection<E> collectionA = this.f28931b.a();
            aVar.c();
            while (aVar.j0()) {
                collectionA.add(this.f28930a.b(aVar));
            }
            aVar.I();
            return collectionA;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.v0();
                return;
            }
            cVar.p();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f28930a.d(cVar, it.next());
            }
            cVar.D();
        }
    }

    public b(p379y9.c cVar) {
        this.f28929q = cVar;
    }

    @Override // com.google.gson.z
    public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeH = p379y9.b.h(type, rawType);
        return new a(fVar, typeH, fVar.l(com.google.gson.reflect.a.get(typeH)), this.f28929q.b(aVar));
    }
}
