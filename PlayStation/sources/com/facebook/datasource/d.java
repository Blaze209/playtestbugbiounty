package com.facebook.datasource;

import L4.n;

/* JADX INFO: compiled from: DataSources.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: DataSources.java */
    class a<T> implements n<c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f23490a;

        a(Throwable th) {
            this.f23490a = th;
        }

        @Override // L4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c<T> get() {
            return d.b(this.f23490a);
        }
    }

    public static <T> n<c<T>> a(Throwable th) {
        return new a(th);
    }

    public static <T> c<T> b(Throwable th) {
        i iVarW = i.w();
        iVarW.o(th);
        return iVarW;
    }
}
