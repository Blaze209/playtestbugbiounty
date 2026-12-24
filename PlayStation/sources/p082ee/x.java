package p082ee;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.e;
import p017ae.AbstractC1295a;
import p017ae.C;
import p352wc.d;
import p352wc.g;
import p367xc.b;

/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0015\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lee/x;", "T", "Lae/a;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lwc/g;", "context", "Lwc/d;", "uCont", "<init>", "(Lwc/g;Lwc/d;)V", "", "state", "Lqc/E;", "g", "(Ljava/lang/Object;)V", "v0", "w", "Lwc/d;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "", "P", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class x<T> extends AbstractC1295a<T> implements e {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final d<T> uCont;

    /* JADX WARN: Multi-variable type inference failed */
    public x(g gVar, d<? super T> dVar) {
        super(gVar, true, true);
        this.uCont = dVar;
    }

    @Override // p017ae.D0
    protected final boolean P() {
        return true;
    }

    @Override // p017ae.D0
    protected void g(Object state) {
        C2166i.b(b.c(this.uCont), C.a(state, this.uCont));
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public final e getCallerFrame() {
        d<T> dVar = this.uCont;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @Override // p017ae.AbstractC1295a
    protected void v0(Object state) {
        d<T> dVar = this.uCont;
        dVar.resumeWith(C.a(state, dVar));
    }
}
