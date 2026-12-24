package p082ee;

import kotlin.Metadata;
import p017ae.M;
import p352wc.g;

/* JADX INFO: renamed from: ee.d, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lee/d;", "Lae/M;", "Lwc/g;", "context", "<init>", "(Lwc/g;)V", "", "toString", "()Ljava/lang/String;", "q", "Lwc/g;", "getCoroutineContext", "()Lwc/g;", "coroutineContext", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoroutineScope implements M {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g coroutineContext;

    public CoroutineScope(g gVar) {
        this.coroutineContext = gVar;
    }

    @Override // p017ae.M
    public g getCoroutineContext() {
        return this.coroutineContext;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
