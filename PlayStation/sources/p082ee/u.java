package p082ee;

import kotlin.Metadata;
import p017ae.InterfaceC1317l;
import p017ae.J;
import p017ae.T;
import p017ae.W;
import p262qc.E;
import p352wc.g;

/* JADX INFO: compiled from: NamedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\bH\u0097A¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lee/u;", "Lae/J;", "Lae/W;", "dispatcher", "", "name", "<init>", "(Lae/J;Ljava/lang/String;)V", "", "timeMillis", "Lae/l;", "Lqc/E;", "continuation", "v0", "(JLae/l;)V", "Lwc/g;", "context", "", "K1", "(Lwc/g;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "J1", "(Lwc/g;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "time", "delay", "(J)V", "w", "Lae/J;", "x", "Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u extends J implements W {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final /* synthetic */ W f32325v;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final J dispatcher;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public u(J j10, String str) {
        W w10 = j10 instanceof W ? (W) j10 : null;
        this.f32325v = w10 == null ? T.a() : w10;
        this.dispatcher = j10;
        this.name = str;
    }

    @Override // p017ae.J
    public void J1(g context, Runnable block) {
        this.dispatcher.J1(context, block);
    }

    @Override // p017ae.J
    public boolean K1(g context) {
        return this.dispatcher.K1(context);
    }

    @Override // p017ae.J
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }

    @Override // p017ae.W
    public void v0(long timeMillis, InterfaceC1317l<? super E> continuation) {
        this.f32325v.v0(timeMillis, continuation);
    }
}
