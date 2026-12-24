package com.playstation.party.notification;

import Fc.o;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p017ae.C1311i;
import p017ae.C1326p0;
import p017ae.J;
import p017ae.M;
import p262qc.E;
import p262qc.p;
import p352wc.d;
import p352wc.g;
import p367xc.b;

/* JADX INFO: compiled from: NativeNotification.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/playstation/party/notification/NativeNotification;", "Lae/M;", "Lra/a;", "observerNative", "Lae/J;", "dispatcher", "", "loadsNativeLibrary", "<init>", "(Lra/a;Lae/J;Z)V", "", "callNativeInitialize", "()J", "nativeInitialize", "", "json", "Lqc/E;", "onReceiveNotification", "(Ljava/lang/String;)V", "Lra/a;", "Lae/J;", "Ljava/lang/Object;", "lock", "Ljava/lang/Object;", "getLock", "()Ljava/lang/Object;", "Lwc/g;", "getCoroutineContext", "()Lwc/g;", "coroutineContext", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NativeNotification implements M {
    private final J dispatcher;
    private final Object lock;
    private final p275ra.a observerNative;

    /* JADX INFO: compiled from: NativeNotification.kt */
    @f(c = "com.playstation.party.notification.NativeNotification$onReceiveNotification$1", f = "NativeNotification.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends l implements o<M, d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29500q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29502v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, d<? super a> dVar) {
            super(2, dVar);
            this.f29502v = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            return NativeNotification.this.new a(this.f29502v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, d<? super E> dVar) {
            return ((a) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.e();
            if (this.f29500q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            NativeNotification.this.observerNative.a(this.f29502v);
            return E.f45250a;
        }
    }

    public NativeNotification(p275ra.a observerNative, J dispatcher, boolean z10) {
        kotlin.jvm.internal.l.g(observerNative, "observerNative");
        kotlin.jvm.internal.l.g(dispatcher, "dispatcher");
        this.observerNative = observerNative;
        this.dispatcher = dispatcher;
        this.lock = new Object();
        if (z10) {
            System.loadLibrary("miranda_notification");
            callNativeInitialize();
        }
    }

    private final long callNativeInitialize() {
        return nativeInitialize();
    }

    @Override // p017ae.M
    public g getCoroutineContext() {
        return this.dispatcher;
    }

    public final Object getLock() {
        return this.lock;
    }

    public final native long nativeInitialize();

    public final void onReceiveNotification(String json) {
        kotlin.jvm.internal.l.g(json, "json");
        C1311i.d(this, null, null, new a(json, null), 3, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NativeNotification(p275ra.a aVar, J j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            j10 = C1326p0.c(executorServiceNewSingleThreadExecutor);
        }
        this(aVar, j10, (i10 & 4) != 0 ? true : z10);
    }
}
