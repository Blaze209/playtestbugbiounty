package com.google.gson.internal.bind;

import com.google.gson.y;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
final class m<T> extends y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.f f29002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y<T> f29003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f29004c;

    m(com.google.gson.f fVar, y<T> yVar, Type type) {
        this.f29002a = fVar;
        this.f29003b = yVar;
        this.f29004c = type;
    }

    private static Type e(Type type, Object obj) {
        if (obj != null) {
            return ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type;
        }
        return type;
    }

    private static boolean f(y<?> yVar) {
        y<?> yVarE;
        while ((yVar instanceof k) && (yVarE = ((k) yVar).e()) != yVar) {
            yVar = yVarE;
        }
        return yVar instanceof j.c;
    }

    @Override // com.google.gson.y
    public T b(B9.a aVar) {
        return this.f29003b.b(aVar);
    }

    @Override // com.google.gson.y
    public void d(B9.c cVar, T t10) {
        y<T> yVarL = this.f29003b;
        Type typeE = e(this.f29004c, t10);
        if (typeE != this.f29004c) {
            yVarL = this.f29002a.l(com.google.gson.reflect.a.get(typeE));
            if ((yVarL instanceof j.c) && !f(this.f29003b)) {
                yVarL = this.f29003b;
            }
        }
        yVarL.d(cVar, t10);
    }
}
