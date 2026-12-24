package com.facebook.datasource;

import L4.k;

/* JADX INFO: compiled from: SimpleDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public class i<T> extends a<T> {
    private i() {
    }

    public static <T> i<T> w() {
        return new i<>();
    }

    @Override // com.facebook.datasource.a
    public boolean o(Throwable th) {
        return super.o((Throwable) k.g(th));
    }
}
