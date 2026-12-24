package p017ae;

import Fc.o;
import com.facebook.react.modules.appstate.AppStateModule;
import kotlin.Metadata;
import p352wc.d;
import p352wc.g;

/* JADX INFO: renamed from: ae.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JG\u0010*\u001a\u00020\u000e\"\u0004\b\u0001\u0010$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190(¢\u0006\u0004\b*\u0010+R\u001d\u00102\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lae/a;", "T", "Lae/D0;", "Lae/x0;", "Lwc/d;", "Lae/M;", "Lwc/g;", "parentContext", "", "initParentJob", AppStateModule.APP_STATE_ACTIVE, "<init>", "(Lwc/g;ZZ)V", "value", "Lqc/E;", "x0", "(Ljava/lang/Object;)V", "", "cause", "handled", "w0", "(Ljava/lang/Throwable;Z)V", "", "s", "()Ljava/lang/String;", "", "state", "a0", "Lqc/o;", "result", "resumeWith", "v0", "exception", "M", "(Ljava/lang/Throwable;)V", "V", "R", "Lae/O;", "start", "receiver", "Lkotlin/Function2;", "block", "y0", "(Lae/O;Ljava/lang/Object;LFc/o;)V", "v", "Lwc/g;", "getContext", "()Lwc/g;", "getContext$annotations", "()V", "context", "getCoroutineContext", "coroutineContext", "c", "()Z", "isActive", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC1295a<T> extends D0 implements InterfaceC1341x0, d<T>, M {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final g context;

    public AbstractC1295a(g gVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            N((InterfaceC1341x0) gVar.b(InterfaceC1341x0.INSTANCE));
        }
        this.context = gVar.j0(this);
    }

    @Override // p017ae.D0
    public final void M(Throwable exception) {
        L.a(this.context, exception);
    }

    @Override // p017ae.D0
    public String V() {
        String strG = H.g(this.context);
        if (strG == null) {
            return super.V();
        }
        return '\"' + strG + "\":" + super.V();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p017ae.D0
    protected final void a0(Object state) {
        if (!(state instanceof A)) {
            x0(state);
        } else {
            A a10 = (A) state;
            w0(a10.cause, a10.a());
        }
    }

    @Override // p017ae.D0, p017ae.InterfaceC1341x0
    public boolean c() {
        return super.c();
    }

    @Override // p352wc.d
    public final g getContext() {
        return this.context;
    }

    @Override // p017ae.M
    public g getCoroutineContext() {
        return this.context;
    }

    @Override // p352wc.d
    public final void resumeWith(Object result) {
        Object objU = U(C.b(result));
        if (objU == E0.f13429b) {
            return;
        }
        v0(objU);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p017ae.D0
    public String s() {
        return Q.a(this) + " was cancelled";
    }

    protected void v0(Object state) {
        g(state);
    }

    public final <R> void y0(O start, R receiver, o<? super R, ? super d<? super T>, ? extends Object> block) {
        start.d(block, receiver, this);
    }

    protected void x0(T value) {
    }

    protected void w0(Throwable cause, boolean handled) {
    }
}
