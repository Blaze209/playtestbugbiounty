package De;

/* JADX INFO: compiled from: Subscription.java */
/* JADX INFO: loaded from: classes3.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f1754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f1755c = true;

    q(Object obj, o oVar) {
        this.f1753a = obj;
        this.f1754b = oVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f1753a == qVar.f1753a && this.f1754b.equals(qVar.f1754b);
    }

    public int hashCode() {
        return this.f1753a.hashCode() + this.f1754b.f1740f.hashCode();
    }
}
