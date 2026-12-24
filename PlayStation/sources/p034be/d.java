package p034be;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p017ae.A0;
import p017ae.C1300c0;
import p017ae.InterfaceC1317l;
import p017ae.W;
import p262qc.E;
import p352wc.g;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00100\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lbe/d;", "Lbe/e;", "Lae/W;", "Landroid/os/Handler;", "handler", "", "name", "", "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "Lwc/g;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lqc/E;", "Q1", "(Lwc/g;Ljava/lang/Runnable;)V", "K1", "(Lwc/g;)Z", "J1", "", "timeMillis", "Lae/l;", "continuation", "v0", "(JLae/l;)V", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "v", "Landroid/os/Handler;", "w", "Ljava/lang/String;", "x", "Z", "y", "Lbe/d;", "R1", "()Lbe/d;", "immediate", "kotlinx-coroutines-android"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends e implements W {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean invokeImmediately;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final d immediate;

    /* JADX INFO: compiled from: Runnable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC1317l f22372q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d f22373u;

        public a(InterfaceC1317l interfaceC1317l, d dVar) {
            this.f22372q = interfaceC1317l;
            this.f22373u = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f22372q.i(this.f22373u, E.f45250a);
        }
    }

    private d(Handler handler, String str, boolean z10) {
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z10;
        this.immediate = z10 ? this : new d(handler, str, true);
    }

    private final void Q1(g context, Runnable block) {
        A0.c(context, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C1300c0.b().J1(context, block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E S1(d dVar, Runnable runnable, Throwable th) {
        dVar.handler.removeCallbacks(runnable);
        return E.f45250a;
    }

    @Override // p017ae.J
    public void J1(g context, Runnable block) {
        if (this.handler.post(block)) {
            return;
        }
        Q1(context, block);
    }

    @Override // p017ae.J
    public boolean K1(g context) {
        return (this.invokeImmediately && l.c(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    @Override // p017ae.H0
    /* JADX INFO: renamed from: R1, reason: from getter and merged with bridge method [inline-methods] */
    public d N1() {
        return this.immediate;
    }

    public boolean equals(Object other) {
        if (other instanceof d) {
            d dVar = (d) other;
            if (dVar.handler == this.handler && dVar.invokeImmediately == this.invokeImmediately) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.handler) ^ (this.invokeImmediately ? 1231 : 1237);
    }

    @Override // p017ae.H0, p017ae.J
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String strO1 = O1();
        if (strO1 != null) {
            return strO1;
        }
        String string = this.name;
        if (string == null) {
            string = this.handler.toString();
        }
        if (!this.invokeImmediately) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // p017ae.W
    public void v0(long timeMillis, InterfaceC1317l<? super E> continuation) {
        final a aVar = new a(continuation, this);
        if (this.handler.postDelayed(aVar, Lc.g.i(timeMillis, 4611686018427387903L))) {
            continuation.m(new Function1() { // from class: be.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return d.S1(this.f22366q, aVar, (Throwable) obj);
                }
            });
        } else {
            Q1(continuation.getContext(), aVar);
        }
    }

    public /* synthetic */ d(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
