package com.google.gson;

import java.io.IOException;

/* JADX INFO: compiled from: TypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y<T> {

    /* JADX INFO: compiled from: TypeAdapter.java */
    class a extends y<T> {
        a() {
        }

        @Override // com.google.gson.y
        public T b(B9.a aVar) throws IOException {
            if (aVar.J1() != B9.b.NULL) {
                return (T) y.this.b(aVar);
            }
            aVar.n1();
            return null;
        }

        @Override // com.google.gson.y
        public void d(B9.c cVar, T t10) throws IOException {
            if (t10 == null) {
                cVar.v0();
            } else {
                y.this.d(cVar, t10);
            }
        }
    }

    public final y<T> a() {
        return new a();
    }

    public abstract T b(B9.a aVar);

    public final k c(T t10) {
        try {
            com.google.gson.internal.bind.f fVar = new com.google.gson.internal.bind.f();
            d(fVar, t10);
            return fVar.O1();
        } catch (IOException e10) {
            throw new l(e10);
        }
    }

    public abstract void d(B9.c cVar, T t10);
}
