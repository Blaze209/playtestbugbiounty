package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p029b9.C1738c;
import p029b9.D;
import p029b9.InterfaceC1739d;
import p029b9.w;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final w<ScheduledExecutorService> f28560a = new w<>(new p199m9.b() { // from class: c9.a
        @Override // p199m9.b
        public final Object get() {
            return ExecutorsRegistrar.p();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final w<ScheduledExecutorService> f28561b = new w<>(new p199m9.b() { // from class: c9.b
        @Override // p199m9.b
        public final Object get() {
            return ExecutorsRegistrar.q();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final w<ScheduledExecutorService> f28562c = new w<>(new p199m9.b() { // from class: c9.c
        @Override // p199m9.b
        public final Object get() {
            return ExecutorsRegistrar.r();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final w<ScheduledExecutorService> f28563d = new w<>(new p199m9.b() { // from class: c9.d
        @Override // p199m9.b
        public final Object get() {
            return ExecutorsRegistrar.s();
        }
    });

    private static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    private static ThreadFactory j(String str, int i10) {
        return new b(str, i10, null);
    }

    private static ThreadFactory k(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i10, threadPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService l(InterfaceC1739d interfaceC1739d) {
        return f28560a.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService m(InterfaceC1739d interfaceC1739d) {
        return f28562c.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService n(InterfaceC1739d interfaceC1739d) {
        return f28561b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Executor o(InterfaceC1739d interfaceC1739d) {
        return p045c9.k.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService p() {
        return u(Executors.newFixedThreadPool(4, k("Firebase Background", 10, i())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService q() {
        return u(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), k("Firebase Lite", 0, t())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService r() {
        return u(Executors.newCachedThreadPool(j("Firebase Blocking", 11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService s() {
        return Executors.newSingleThreadScheduledExecutor(j("Firebase Scheduler", 0));
    }

    private static StrictMode.ThreadPolicy t() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    private static ScheduledExecutorService u(ExecutorService executorService) {
        return new o(executorService, f28563d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1738c<?>> getComponents() {
        return Arrays.asList(C1738c.d(D.a(p012a9.a.class, ScheduledExecutorService.class), D.a(p012a9.a.class, ExecutorService.class), D.a(p012a9.a.class, Executor.class)).e(new p029b9.g() { // from class: c9.e
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return ExecutorsRegistrar.l(interfaceC1739d);
            }
        }).d(), C1738c.d(D.a(p012a9.b.class, ScheduledExecutorService.class), D.a(p012a9.b.class, ExecutorService.class), D.a(p012a9.b.class, Executor.class)).e(new p029b9.g() { // from class: c9.f
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return ExecutorsRegistrar.m(interfaceC1739d);
            }
        }).d(), C1738c.d(D.a(p012a9.c.class, ScheduledExecutorService.class), D.a(p012a9.c.class, ExecutorService.class), D.a(p012a9.c.class, Executor.class)).e(new p029b9.g() { // from class: c9.g
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return ExecutorsRegistrar.n(interfaceC1739d);
            }
        }).d(), C1738c.c(D.a(p012a9.d.class, Executor.class)).e(new p029b9.g() { // from class: c9.h
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return ExecutorsRegistrar.o(interfaceC1739d);
            }
        }).d());
    }
}
