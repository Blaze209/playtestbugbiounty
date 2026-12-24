package p082ee;

import Yd.l;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import p017ae.H0;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lee/r;", "", "<init>", "()V", "Lae/H0;", "a", "()Lae/H0;", "b", "Lae/H0;", "dispatcher", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f32323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final H0 dispatcher;

    static {
        r rVar = new r();
        f32323a = rVar;
        B.f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = rVar.a();
    }

    private r() {
    }

    private final H0 a() {
        Object next;
        H0 h0E;
        try {
            List listI = l.I(l.c(ServiceLoader.load(q.class, q.class.getClassLoader()).iterator()));
            Iterator it = listI.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((q) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((q) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            q qVar = (q) next;
            if (qVar != null && (h0E = s.e(qVar, listI)) != null) {
                return h0E;
            }
            s.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            s.b(th, null, 2, null);
            return null;
        }
    }
}
