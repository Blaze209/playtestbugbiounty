package De;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PendingPost.java */
/* JADX INFO: loaded from: classes3.dex */
final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<j> f1725d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f1726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    q f1727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    j f1728c;

    private j(Object obj, q qVar) {
        this.f1726a = obj;
        this.f1727b = qVar;
    }

    static j a(q qVar, Object obj) {
        List<j> list = f1725d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new j(obj, qVar);
                }
                j jVarRemove = list.remove(size - 1);
                jVarRemove.f1726a = obj;
                jVarRemove.f1727b = qVar;
                jVarRemove.f1728c = null;
                return jVarRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void b(j jVar) {
        jVar.f1726a = null;
        jVar.f1727b = null;
        jVar.f1728c = null;
        List<j> list = f1725d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(jVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
