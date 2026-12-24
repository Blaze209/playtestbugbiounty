package com.facebook.react.bridge.queue;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
@p042c6.a
public interface MessageQueueThread {
    @p042c6.a
    void assertIsOnThread();

    @p042c6.a
    void assertIsOnThread(String str);

    @p042c6.a
    <T> Future<T> callOnQueue(Callable<T> callable);

    @p042c6.a
    MessageQueueThreadPerfStats getPerfStats();

    @p042c6.a
    boolean isIdle();

    @p042c6.a
    boolean isOnThread();

    @p042c6.a
    void quitSynchronous();

    @p042c6.a
    void resetPerfStats();

    @p042c6.a
    boolean runOnQueue(Runnable runnable);
}
