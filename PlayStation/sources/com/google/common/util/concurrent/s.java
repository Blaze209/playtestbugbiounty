package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: ListeningExecutorService.java */
/* JADX INFO: loaded from: classes2.dex */
public interface s extends ExecutorService {
    <T> q<T> submit(Callable<T> callable);
}
