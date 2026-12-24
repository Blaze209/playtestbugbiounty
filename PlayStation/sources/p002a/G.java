package p002a;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1442l;
import androidx.p018lifecycle.InterfaceC1444n;
import app.notifee.core.event.NotificationEvent;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2926j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.E;
import p277rc.C3174h;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u000436!\u001dB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0007¢\u0006\u0004\b#\u0010\u000fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00107¨\u0006:"}, d2 = {"La/G;", "", "Ljava/lang/Runnable;", "fallbackOnBackPressed", "Lw0/a;", "", "onHasEnabledCallbacksChanged", "<init>", "(Ljava/lang/Runnable;Lw0/a;)V", "(Ljava/lang/Runnable;)V", "shouldBeRegistered", "Lqc/E;", "o", "(Z)V", "p", "()V", "La/b;", "backEvent", "m", "(La/b;)V", "l", "j", "Landroid/window/OnBackInvokedDispatcher;", "invoker", "n", "(Landroid/window/OnBackInvokedDispatcher;)V", "La/F;", "onBackPressedCallback", "La/c;", "i", "(La/F;)La/c;", "Landroidx/lifecycle/n;", "owner", "h", "(Landroidx/lifecycle/n;La/F;)V", "k", "a", "Ljava/lang/Runnable;", "b", "Lw0/a;", "Lrc/h;", "c", "Lrc/h;", "onBackPressedCallbacks", "d", "La/F;", "inProgressCallback", "Landroid/window/OnBackInvokedCallback;", "e", "Landroid/window/OnBackInvokedCallback;", "onBackInvokedCallback", "f", "Landroid/window/OnBackInvokedDispatcher;", "invokedDispatcher", "g", "Z", "backInvokedCallbackRegistered", "hasEnabledCallbacks", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Runnable fallbackOnBackPressed;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p340w0.a<Boolean> onHasEnabledCallbacksChanged;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C3174h<F> onBackPressedCallbacks;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private F inProgressCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private OnBackInvokedCallback onBackInvokedCallback;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private OnBackInvokedDispatcher invokedDispatcher;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean backInvokedCallbackRegistered;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean hasEnabledCallbacks;

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"La/b;", "backEvent", "Lqc/E;", "a", "(La/b;)V"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class a extends n implements Function1<C1283b, E> {
        a() {
            super(1);
        }

        public final void a(C1283b backEvent) {
            l.g(backEvent, "backEvent");
            G.this.m(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(C1283b c1283b) {
            a(c1283b);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"La/b;", "backEvent", "Lqc/E;", "a", "(La/b;)V"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class b extends n implements Function1<C1283b, E> {
        b() {
            super(1);
        }

        public final void a(C1283b backEvent) {
            l.g(backEvent, "backEvent");
            G.this.l(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(C1283b c1283b) {
            a(c1283b);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class c extends n implements Fc.a<E> {
        c() {
            super(0);
        }

        @Override // Fc.a
        public /* bridge */ /* synthetic */ E invoke() {
            invoke2();
            return E.f45250a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            G.this.k();
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class d extends n implements Fc.a<E> {
        d() {
            super(0);
        }

        @Override // Fc.a
        public /* bridge */ /* synthetic */ E invoke() {
            invoke2();
            return E.f45250a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            G.this.j();
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class e extends n implements Fc.a<E> {
        e() {
            super(0);
        }

        @Override // Fc.a
        public /* bridge */ /* synthetic */ E invoke() {
            invoke2();
            return E.f45250a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            G.this.k();
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"La/G$f;", "", "<init>", "()V", "dispatcher", "", "priority", "callback", "Lqc/E;", "d", "(Ljava/lang/Object;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function0;", "onBackInvoked", "Landroid/window/OnBackInvokedCallback;", "b", "(LFc/a;)Landroid/window/OnBackInvokedCallback;", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f12878a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Fc.a onBackInvoked) {
            l.g(onBackInvoked, "$onBackInvoked");
            onBackInvoked.invoke();
        }

        public final OnBackInvokedCallback b(final Fc.a<E> onBackInvoked) {
            l.g(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: a.H
                public final void onBackInvoked() {
                    G.f.c(onBackInvoked);
                }
            };
        }

        public final void d(Object dispatcher, int priority, Object callback) {
            l.g(dispatcher, "dispatcher");
            l.g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(priority, (OnBackInvokedCallback) callback);
        }

        public final void e(Object dispatcher, Object callback) {
            l.g(dispatcher, "dispatcher");
            l.g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\r\u001a\u00020\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"La/G$g;", "", "<init>", "()V", "Lkotlin/Function1;", "La/b;", "Lqc/E;", "onBackStarted", "onBackProgressed", "Lkotlin/Function0;", "onBackInvoked", "onBackCancelled", "Landroid/window/OnBackInvokedCallback;", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LFc/a;LFc/a;)Landroid/window/OnBackInvokedCallback;", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f12879a = new g();

        /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"a/G$g$a", "Landroid/window/OnBackAnimationCallback;", "Landroid/window/BackEvent;", "backEvent", "Lqc/E;", "onBackStarted", "(Landroid/window/BackEvent;)V", "onBackProgressed", "onBackInvoked", "()V", "onBackCancelled", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function1<C1283b, E> f12880a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<C1283b, E> f12881b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Fc.a<E> f12882c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Fc.a<E> f12883d;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super C1283b, E> function1, Function1<? super C1283b, E> function2, Fc.a<E> aVar, Fc.a<E> aVar2) {
                this.f12880a = function1;
                this.f12881b = function2;
                this.f12882c = aVar;
                this.f12883d = aVar2;
            }

            public void onBackCancelled() {
                this.f12883d.invoke();
            }

            public void onBackInvoked() {
                this.f12882c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                l.g(backEvent, "backEvent");
                this.f12881b.invoke(new C1283b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                l.g(backEvent, "backEvent");
                this.f12880a.invoke(new C1283b(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(Function1<? super C1283b, E> onBackStarted, Function1<? super C1283b, E> onBackProgressed, Fc.a<E> onBackInvoked, Fc.a<E> onBackCancelled) {
            l.g(onBackStarted, "onBackStarted");
            l.g(onBackProgressed, "onBackProgressed");
            l.g(onBackInvoked, "onBackInvoked");
            l.g(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"La/G$h;", "Landroidx/lifecycle/l;", "La/c;", "Landroidx/lifecycle/j;", "lifecycle", "La/F;", "onBackPressedCallback", "<init>", "(La/G;Landroidx/lifecycle/j;La/F;)V", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "Lqc/E;", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "cancel", "()V", "q", "Landroidx/lifecycle/j;", "u", "La/F;", "v", "La/c;", "currentCancellable", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class h implements InterfaceC1442l, InterfaceC1284c {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final AbstractC1440j lifecycle;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final F onBackPressedCallback;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private InterfaceC1284c currentCancellable;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ G f12887w;

        public h(G g10, AbstractC1440j lifecycle, F onBackPressedCallback) {
            l.g(lifecycle, "lifecycle");
            l.g(onBackPressedCallback, "onBackPressedCallback");
            this.f12887w = g10;
            this.lifecycle = lifecycle;
            this.onBackPressedCallback = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // p002a.InterfaceC1284c
        public void cancel() {
            this.lifecycle.c(this);
            this.onBackPressedCallback.i(this);
            InterfaceC1284c interfaceC1284c = this.currentCancellable;
            if (interfaceC1284c != null) {
                interfaceC1284c.cancel();
            }
            this.currentCancellable = null;
        }

        @Override // androidx.p018lifecycle.InterfaceC1442l
        public void p(InterfaceC1444n source, AbstractC1440j.a event) {
            l.g(source, "source");
            l.g(event, "event");
            if (event == AbstractC1440j.a.ON_START) {
                this.currentCancellable = this.f12887w.i(this.onBackPressedCallback);
                return;
            }
            if (event != AbstractC1440j.a.ON_STOP) {
                if (event == AbstractC1440j.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC1284c interfaceC1284c = this.currentCancellable;
                if (interfaceC1284c != null) {
                    interfaceC1284c.cancel();
                }
            }
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"La/G$i;", "La/c;", "La/F;", "onBackPressedCallback", "<init>", "(La/G;La/F;)V", "Lqc/E;", "cancel", "()V", "q", "La/F;", "activity_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class i implements InterfaceC1284c {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final F onBackPressedCallback;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ G f12889u;

        public i(G g10, F onBackPressedCallback) {
            l.g(onBackPressedCallback, "onBackPressedCallback");
            this.f12889u = g10;
            this.onBackPressedCallback = onBackPressedCallback;
        }

        @Override // p002a.InterfaceC1284c
        public void cancel() {
            this.f12889u.onBackPressedCallbacks.remove(this.onBackPressedCallback);
            if (l.c(this.f12889u.inProgressCallback, this.onBackPressedCallback)) {
                this.onBackPressedCallback.c();
                this.f12889u.inProgressCallback = null;
            }
            this.onBackPressedCallback.i(this);
            Fc.a<E> aVarB = this.onBackPressedCallback.b();
            if (aVarB != null) {
                aVarB.invoke();
            }
            this.onBackPressedCallback.k(null);
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    /* synthetic */ class j extends C2926j implements Fc.a<E> {
        j(Object obj) {
            super(0, obj, G.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void h() {
            ((G) this.receiver).p();
        }

        @Override // Fc.a
        public /* bridge */ /* synthetic */ E invoke() {
            h();
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    /* synthetic */ class k extends C2926j implements Fc.a<E> {
        k(Object obj) {
            super(0, obj, G.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void h() {
            ((G) this.receiver).p();
        }

        @Override // Fc.a
        public /* bridge */ /* synthetic */ E invoke() {
            h();
            return E.f45250a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public G() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        F fPrevious;
        F f10 = this.inProgressCallback;
        if (f10 == null) {
            C3174h<F> c3174h = this.onBackPressedCallbacks;
            ListIterator<F> listIterator = c3174h.listIterator(c3174h.size());
            do {
                if (!listIterator.hasPrevious()) {
                    fPrevious = null;
                    break;
                }
                fPrevious = listIterator.previous();
            } while (!fPrevious.getIsEnabled());
            f10 = fPrevious;
        }
        this.inProgressCallback = null;
        if (f10 != null) {
            f10.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C1283b backEvent) {
        F fPrevious;
        F f10 = this.inProgressCallback;
        if (f10 == null) {
            C3174h<F> c3174h = this.onBackPressedCallbacks;
            ListIterator<F> listIterator = c3174h.listIterator(c3174h.size());
            do {
                if (!listIterator.hasPrevious()) {
                    fPrevious = null;
                    break;
                }
                fPrevious = listIterator.previous();
            } while (!fPrevious.getIsEnabled());
            f10 = fPrevious;
        }
        if (f10 != null) {
            f10.e(backEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(C1283b backEvent) {
        F fPrevious;
        C3174h<F> c3174h = this.onBackPressedCallbacks;
        ListIterator<F> listIterator = c3174h.listIterator(c3174h.size());
        do {
            if (!listIterator.hasPrevious()) {
                fPrevious = null;
                break;
            }
            fPrevious = listIterator.previous();
        } while (!fPrevious.getIsEnabled());
        F f10 = fPrevious;
        if (this.inProgressCallback != null) {
            j();
        }
        this.inProgressCallback = f10;
        if (f10 != null) {
            f10.f(backEvent);
        }
    }

    private final void o(boolean shouldBeRegistered) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.invokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback = this.onBackInvokedCallback;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (shouldBeRegistered && !this.backInvokedCallbackRegistered) {
            f.f12878a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.backInvokedCallbackRegistered = true;
        } else {
            if (shouldBeRegistered || !this.backInvokedCallbackRegistered) {
                return;
            }
            f.f12878a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.backInvokedCallbackRegistered = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z10 = this.hasEnabledCallbacks;
        C3174h<F> c3174h = this.onBackPressedCallbacks;
        boolean z11 = false;
        if (c3174h == null || !c3174h.isEmpty()) {
            Iterator<F> it = c3174h.iterator();
            while (it.hasNext()) {
                if (it.next().getIsEnabled()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.hasEnabledCallbacks = z11;
        if (z11 != z10) {
            p340w0.a<Boolean> aVar = this.onHasEnabledCallbacksChanged;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z11);
            }
        }
    }

    public final void h(InterfaceC1444n owner, F onBackPressedCallback) {
        l.g(owner, "owner");
        l.g(onBackPressedCallback, "onBackPressedCallback");
        AbstractC1440j abstractC1440jP = owner.p();
        if (abstractC1440jP.getState() == AbstractC1440j.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.a(new h(this, abstractC1440jP, onBackPressedCallback));
        p();
        onBackPressedCallback.k(new j(this));
    }

    public final InterfaceC1284c i(F onBackPressedCallback) {
        l.g(onBackPressedCallback, "onBackPressedCallback");
        this.onBackPressedCallbacks.add(onBackPressedCallback);
        i iVar = new i(this, onBackPressedCallback);
        onBackPressedCallback.a(iVar);
        p();
        onBackPressedCallback.k(new k(this));
        return iVar;
    }

    public final void k() {
        F fPrevious;
        F f10 = this.inProgressCallback;
        if (f10 == null) {
            C3174h<F> c3174h = this.onBackPressedCallbacks;
            ListIterator<F> listIterator = c3174h.listIterator(c3174h.size());
            do {
                if (!listIterator.hasPrevious()) {
                    fPrevious = null;
                    break;
                }
                fPrevious = listIterator.previous();
            } while (!fPrevious.getIsEnabled());
            f10 = fPrevious;
        }
        this.inProgressCallback = null;
        if (f10 != null) {
            f10.d();
            return;
        }
        Runnable runnable = this.fallbackOnBackPressed;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher invoker) {
        l.g(invoker, "invoker");
        this.invokedDispatcher = invoker;
        o(this.hasEnabledCallbacks);
    }

    public G(Runnable runnable, p340w0.a<Boolean> aVar) {
        this.fallbackOnBackPressed = runnable;
        this.onHasEnabledCallbacksChanged = aVar;
        this.onBackPressedCallbacks = new C3174h<>();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.onBackInvokedCallback = i10 >= 34 ? g.f12879a.a(new a(), new b(), new c(), new d()) : f.f12878a.b(new e());
        }
    }

    public /* synthetic */ G(Runnable runnable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : runnable);
    }

    public G(Runnable runnable) {
        this(runnable, null);
    }
}
