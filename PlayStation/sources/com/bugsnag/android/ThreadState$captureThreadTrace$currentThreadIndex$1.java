package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ThreadState.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Thread;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
final class ThreadState$captureThreadTrace$currentThreadIndex$1 extends kotlin.jvm.internal.n implements Function1<java.lang.Thread, Integer> {
    final /* synthetic */ java.lang.Thread $currentThread;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ThreadState$captureThreadTrace$currentThreadIndex$1(java.lang.Thread thread) {
        super(1);
        this.$currentThread = thread;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(java.lang.Thread thread) {
        return Integer.valueOf(invoke2(thread));
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final int invoke2(java.lang.Thread thread) {
        return kotlin.jvm.internal.l.i(thread.getId(), this.$currentThread.getId());
    }
}
