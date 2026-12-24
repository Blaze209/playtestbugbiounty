package p082ee;

import java.util.Iterator;
import kotlin.Metadata;
import p017ae.K;
import p017ae.L;
import p262qc.C3138a;
import p352wc.g;

/* JADX INFO: renamed from: ee.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwc/g;", "context", "", "exception", "Lqc/E;", "a", "(Lwc/g;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C2163f {
    public static final void a(g gVar, Throwable th) {
        Iterator<K> it = C2162e.a().iterator();
        while (it.hasNext()) {
            try {
                it.next().b0(gVar, th);
            } catch (Throwable th2) {
                C2162e.b(L.b(th, th2));
            }
        }
        try {
            C3138a.a(th, new C2164g(gVar));
        } catch (Throwable unused) {
        }
        C2162e.b(th);
    }
}
