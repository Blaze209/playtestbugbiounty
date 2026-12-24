package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.producers.D;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes2.dex */
public interface Y<FETCH_STATE extends D> {

    /* JADX INFO: compiled from: NetworkFetcher.java */
    public interface a {
        void a(Throwable th);

        void b();

        void c(InputStream inputStream, int i10);
    }

    void a(FETCH_STATE fetch_state, int i10);

    boolean b(FETCH_STATE fetch_state);

    Map<String, String> c(FETCH_STATE fetch_state, int i10);

    void d(FETCH_STATE fetch_state, a aVar);

    FETCH_STATE e(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var);
}
