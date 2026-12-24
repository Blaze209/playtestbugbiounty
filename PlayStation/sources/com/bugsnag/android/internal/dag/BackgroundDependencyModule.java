package com.bugsnag.android.internal.dag;

import Fc.a;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.BackgroundTaskService;
import com.bugsnag.android.internal.BackgroundTaskService$provider$task$1;
import com.bugsnag.android.internal.TaskType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DependencyModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\b2\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0086\b¢\u0006\u0004\b\n\u0010\fJB\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0014\b\u0004\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0080\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/bugsnag/android/internal/dag/BackgroundDependencyModule;", "Lcom/bugsnag/android/internal/dag/DependencyModule;", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "bgTaskService", "Lcom/bugsnag/android/internal/TaskType;", "taskType", "<init>", "(Lcom/bugsnag/android/internal/BackgroundTaskService;Lcom/bugsnag/android/internal/TaskType;)V", "R", "Lkotlin/Function0;", "provider", "Lcom/bugsnag/android/internal/dag/RunnableProvider;", "(LFc/a;)Lcom/bugsnag/android/internal/dag/RunnableProvider;", "E", "Lcom/bugsnag/android/internal/dag/Provider;", "Lkotlin/Function1;", "mapping", "map$bugsnag_android_core_release", "(Lcom/bugsnag/android/internal/dag/Provider;Lkotlin/jvm/functions/Function1;)Lcom/bugsnag/android/internal/dag/RunnableProvider;", "map", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "Lcom/bugsnag/android/internal/TaskType;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public abstract class BackgroundDependencyModule implements DependencyModule {
    public final BackgroundTaskService bgTaskService;
    public final TaskType taskType;

    public BackgroundDependencyModule(BackgroundTaskService backgroundTaskService, TaskType taskType) {
        this.bgTaskService = backgroundTaskService;
        this.taskType = taskType;
    }

    public final <E, R> RunnableProvider<R> map$bugsnag_android_core_release(final Provider<E> provider, final Function1<? super E, ? extends R> function1) {
        RunnableProvider<R> runnableProvider = new RunnableProvider<R>() { // from class: com.bugsnag.android.internal.dag.BackgroundDependencyModule$map$task$1
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public R invoke() {
                return function1.invoke((E) provider.get());
            }
        };
        this.bgTaskService.execute(this.taskType, runnableProvider);
        return runnableProvider;
    }

    public final <R> RunnableProvider<R> provider(a<? extends R> provider) {
        BackgroundTaskService backgroundTaskService = this.bgTaskService;
        TaskType taskType = this.taskType;
        BackgroundTaskService$provider$task$1 backgroundTaskService$provider$task$1 = new BackgroundTaskService$provider$task$1(provider);
        backgroundTaskService.execute(taskType, backgroundTaskService$provider$task$1);
        return backgroundTaskService$provider$task$1;
    }

    public /* synthetic */ BackgroundDependencyModule(BackgroundTaskService backgroundTaskService, TaskType taskType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(backgroundTaskService, (i10 & 2) != 0 ? TaskType.DEFAULT : taskType);
    }
}
