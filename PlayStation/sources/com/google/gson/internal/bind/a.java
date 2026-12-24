package com.google.gson.internal.bind;

import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: ArrayTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a<E> extends y<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f28926c = new C0346a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<E> f28927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y<E> f28928b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayTypeAdapter.java */
    class C0346a implements z {
        C0346a() {
        }

        @Override // com.google.gson.z
        public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            Type type = aVar.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeG = p379y9.b.g(type);
            return new a(fVar, fVar.l(com.google.gson.reflect.a.get(typeG)), p379y9.b.k(typeG));
        }
    }

    public a(com.google.gson.f fVar, y<E> yVar, Class<E> cls) {
        this.f28928b = new m(fVar, yVar, cls);
        this.f28927a = cls;
    }

    @Override // com.google.gson.y
    public Object b(B9.a aVar) throws IOException {
        if (aVar.J1() == B9.b.NULL) {
            aVar.n1();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.c();
        while (aVar.j0()) {
            arrayList.add(this.f28928b.b(aVar));
        }
        aVar.I();
        int size = arrayList.size();
        if (!this.f28927a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f28927a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f28927a, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.y
    public void d(B9.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.v0();
            return;
        }
        cVar.p();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f28928b.d(cVar, (E) Array.get(obj, i10));
        }
        cVar.D();
    }
}
