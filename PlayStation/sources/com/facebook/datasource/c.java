package com.facebook.datasource;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface c<T> {
    boolean a();

    boolean b();

    Throwable c();

    boolean close();

    float d();

    boolean e();

    void f(e<T> eVar, Executor executor);

    Map<String, Object> getExtras();

    T getResult();
}
