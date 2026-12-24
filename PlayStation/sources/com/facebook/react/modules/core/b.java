package com.facebook.react.modules.core;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.b;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: ReactChoreographer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002\u0013\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/facebook/react/modules/core/b;", "", "Lm6/b;", "choreographerProvider", "<init>", "(Lm6/b;)V", "Lqc/E;", "l", "()V", "j", "Lcom/facebook/react/modules/core/b$a;", "type", "Landroid/view/Choreographer$FrameCallback;", "callback", "k", "(Lcom/facebook/react/modules/core/b$a;Landroid/view/Choreographer$FrameCallback;)V", "frameCallback", "n", "Lm6/b$a;", "a", "Lm6/b$a;", "choreographer", "", "Ljava/util/ArrayDeque;", "b", "[Ljava/util/ArrayDeque;", "callbackQueues", "", "c", "I", "totalCallbacks", "", "d", "Z", "hasPostedCallback", "e", "Landroid/view/Choreographer$FrameCallback;", "f", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static b f24808g;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private m6.b.a choreographer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<Choreographer.FrameCallback>[] callbackQueues;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int totalCallbacks;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean hasPostedCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Choreographer.FrameCallback frameCallback;

    /* JADX INFO: compiled from: ReactChoreographer.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/modules/core/b$a;", "", "", "order", "<init>", "(Ljava/lang/String;II)V", "q", "I", "e", "()I", "u", "v", "w", "x", "y", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        PERF_MARKERS(0),
        DISPATCH_UI(1),
        NATIVE_ANIMATED_MODULE(2),
        TIMERS_EVENTS(3),
        IDLE_EVENT(4);


        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f24814A = p382yc.a.a(b());

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final int order;

        a(int i10) {
            this.order = i10;
        }

        public static EnumEntries<a> d() {
            return f24814A;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getOrder() {
            return this.order;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.core.b$b, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ReactChoreographer.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/modules/core/b$b;", "", "<init>", "()V", "Lm6/b;", "choreographerProvider", "Lqc/E;", "b", "(Lm6/b;)V", "Lcom/facebook/react/modules/core/b;", "a", "()Lcom/facebook/react/modules/core/b;", "choreographer", "Lcom/facebook/react/modules/core/b;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a() {
            b bVar = b.f24808g;
            if (bVar != null) {
                return bVar;
            }
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }

        public final void b(p196m6.b choreographerProvider) {
            l.g(choreographerProvider, "choreographerProvider");
            if (b.f24808g == null) {
                b.f24808g = new b(choreographerProvider, null);
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ b(p196m6.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b bVar, p196m6.b bVar2) {
        bVar.choreographer = bVar2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, long j10) {
        synchronized (bVar.callbackQueues) {
            try {
                bVar.hasPostedCallback = false;
                int length = bVar.callbackQueues.length;
                for (int i10 = 0; i10 < length; i10++) {
                    ArrayDeque<Choreographer.FrameCallback> arrayDeque = bVar.callbackQueues[i10];
                    int size = arrayDeque.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        Choreographer.FrameCallback frameCallbackPollFirst = arrayDeque.pollFirst();
                        if (frameCallbackPollFirst != null) {
                            frameCallbackPollFirst.doFrame(j10);
                            bVar.totalCallbacks--;
                        } else {
                            M4.a.m("ReactNative", "Tried to execute non-existent frame callback");
                        }
                    }
                }
                bVar.j();
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final b h() {
        return INSTANCE.a();
    }

    public static final void i(p196m6.b bVar) {
        INSTANCE.b(bVar);
    }

    private final void j() {
        p009a6.a.a(this.totalCallbacks >= 0);
        if (this.totalCallbacks == 0 && this.hasPostedCallback) {
            m6.b.a aVar = this.choreographer;
            if (aVar != null) {
                aVar.b(this.frameCallback);
            }
            this.hasPostedCallback = false;
        }
    }

    private final void l() {
        if (this.hasPostedCallback) {
            return;
        }
        m6.b.a aVar = this.choreographer;
        if (aVar == null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: v6.j
                @Override // java.lang.Runnable
                public final void run() {
                    b.m(this.f47815q);
                }
            });
        } else {
            aVar.a(this.frameCallback);
            this.hasPostedCallback = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(b bVar) {
        synchronized (bVar.callbackQueues) {
            bVar.l();
            E e10 = E.f45250a;
        }
    }

    public final void k(a type, Choreographer.FrameCallback callback) {
        l.g(type, "type");
        l.g(callback, "callback");
        synchronized (this.callbackQueues) {
            this.callbackQueues[type.getOrder()].addLast(callback);
            boolean z10 = true;
            int i10 = this.totalCallbacks + 1;
            this.totalCallbacks = i10;
            if (i10 <= 0) {
                z10 = false;
            }
            p009a6.a.a(z10);
            l();
            E e10 = E.f45250a;
        }
    }

    public final void n(a type, Choreographer.FrameCallback frameCallback) {
        l.g(type, "type");
        synchronized (this.callbackQueues) {
            try {
                if (this.callbackQueues[type.getOrder()].removeFirstOccurrence(frameCallback)) {
                    this.totalCallbacks--;
                    j();
                } else {
                    M4.a.m("ReactNative", "Tried to remove non-existent frame callback");
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private b(final p196m6.b bVar) {
        int size = a.d().size();
        ArrayDeque<Choreographer.FrameCallback>[] arrayDequeArr = new ArrayDeque[size];
        for (int i10 = 0; i10 < size; i10++) {
            arrayDequeArr[i10] = new ArrayDeque<>();
        }
        this.callbackQueues = arrayDequeArr;
        this.frameCallback = new Choreographer.FrameCallback() { // from class: v6.h
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                b.g(this.f47812q, j10);
            }
        };
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: v6.i
            @Override // java.lang.Runnable
            public final void run() {
                b.d(this.f47813q, bVar);
            }
        });
    }
}
