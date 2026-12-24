package kotlin.coroutines.jvm.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lkotlin/coroutines/jvm/internal/d;", "Lkotlin/coroutines/jvm/internal/a;", "Lwc/d;", "", "completion", "Lwc/g;", "_context", "<init>", "(Lwc/d;Lwc/g;)V", "(Lwc/d;)V", "intercepted", "()Lwc/d;", "Lqc/E;", "releaseIntercepted", "()V", "Lwc/g;", "Lwc/d;", "getContext", "()Lwc/g;", "context", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class d extends a {
    private final p352wc.g _context;
    private transient p352wc.d<Object> intercepted;

    public d(p352wc.d<Object> dVar, p352wc.g gVar) {
        super(dVar);
        this._context = gVar;
    }

    @Override // p352wc.d
    public p352wc.g getContext() {
        p352wc.g gVar = this._context;
        kotlin.jvm.internal.l.d(gVar);
        return gVar;
    }

    public final p352wc.d<Object> intercepted() {
        p352wc.d<Object> dVarT = this.intercepted;
        if (dVarT == null) {
            p352wc.e eVar = (p352wc.e) getContext().b(p352wc.e.INSTANCE);
            if (eVar == null || (dVarT = eVar.t(this)) == null) {
                dVarT = this;
            }
            this.intercepted = dVarT;
        }
        return dVarT;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        p352wc.d<?> dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            wc.g.b bVarB = getContext().b(p352wc.e.INSTANCE);
            kotlin.jvm.internal.l.d(bVarB);
            ((p352wc.e) bVarB).A(dVar);
        }
        this.intercepted = c.f38631q;
    }

    public d(p352wc.d<Object> dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }
}
