package Na;

import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: CustomNativeBackStack.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Deque<za.b.a> f6285a = new ArrayDeque();

    boolean a() {
        za.b.a aVarPeekFirst = this.f6285a.peekFirst();
        if (aVarPeekFirst == null) {
            return false;
        }
        aVarPeekFirst.a();
        return true;
    }

    void b(za.b.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f6285a.contains(aVar)) {
            this.f6285a.remove(aVar);
        }
        this.f6285a.addFirst(aVar);
    }

    void c(za.b.a aVar) {
        if (aVar != null) {
            this.f6285a.remove(aVar);
        }
    }
}
