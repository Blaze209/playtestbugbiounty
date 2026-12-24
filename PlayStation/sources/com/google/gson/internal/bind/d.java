package com.google.gson.internal.bind;

import com.google.gson.r;
import com.google.gson.y;
import com.google.gson.z;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: JsonAdapterAnnotationTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements z {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final z f28937v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final z f28938w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p379y9.c f28939q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, z> f28940u = new ConcurrentHashMap();

    /* JADX INFO: compiled from: JsonAdapterAnnotationTypeAdapterFactory.java */
    private static class b implements z {
        private b() {
        }

        @Override // com.google.gson.z
        public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            throw new AssertionError("Factory should not be used");
        }
    }

    static {
        f28937v = new b();
        f28938w = new b();
    }

    public d(p379y9.c cVar) {
        this.f28939q = cVar;
    }

    private static Object b(p379y9.c cVar, Class<?> cls) {
        return cVar.b(com.google.gson.reflect.a.get((Class) cls)).a();
    }

    private static p364x9.b c(Class<?> cls) {
        return (p364x9.b) cls.getAnnotation(p364x9.b.class);
    }

    private z f(Class<?> cls, z zVar) {
        z zVarPutIfAbsent = this.f28940u.putIfAbsent(cls, zVar);
        return zVarPutIfAbsent != null ? zVarPutIfAbsent : zVar;
    }

    @Override // com.google.gson.z
    public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
        p364x9.b bVarC = c(aVar.getRawType());
        if (bVarC == null) {
            return null;
        }
        return (y<T>) d(this.f28939q, fVar, aVar, bVarC, true);
    }

    y<?> d(p379y9.c cVar, com.google.gson.f fVar, com.google.gson.reflect.a<?> aVar, p364x9.b bVar, boolean z10) {
        y<?> lVar;
        Object objB = b(cVar, bVar.value());
        boolean zNullSafe = bVar.nullSafe();
        if (objB instanceof y) {
            lVar = (y) objB;
        } else if (objB instanceof z) {
            z zVarF = (z) objB;
            if (z10) {
                zVarF = f(aVar.getRawType(), zVarF);
            }
            lVar = zVarF.a(fVar, aVar);
        } else {
            boolean z11 = objB instanceof r;
            if (!z11 && !(objB instanceof com.google.gson.j)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objB.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            lVar = new l<>(z11 ? (r) objB : null, objB instanceof com.google.gson.j ? (com.google.gson.j) objB : null, fVar, aVar, z10 ? f28937v : f28938w, zNullSafe);
            zNullSafe = false;
        }
        return (lVar == null || !zNullSafe) ? lVar : lVar.a();
    }

    public boolean e(com.google.gson.reflect.a<?> aVar, z zVar) {
        Objects.requireNonNull(aVar);
        Objects.requireNonNull(zVar);
        if (zVar == f28937v) {
            return true;
        }
        Class<? super Object> rawType = aVar.getRawType();
        z zVar2 = this.f28940u.get(rawType);
        if (zVar2 != null) {
            return zVar2 == zVar;
        }
        p364x9.b bVarC = c(rawType);
        if (bVarC == null) {
            return false;
        }
        Class<?> clsValue = bVarC.value();
        return z.class.isAssignableFrom(clsValue) && f(rawType, (z) b(this.f28939q, clsValue)) == zVar;
    }
}
