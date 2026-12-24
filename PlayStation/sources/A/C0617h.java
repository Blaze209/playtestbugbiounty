package A;

/* JADX INFO: renamed from: A.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Identifier.java */
/* JADX INFO: loaded from: classes.dex */
final class C0617h extends AbstractC0636q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f239a;

    C0617h(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f239a = obj;
    }

    @Override // A.AbstractC0636q0
    public Object b() {
        return this.f239a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0636q0) {
            return this.f239a.equals(((AbstractC0636q0) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f239a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f239a + "}";
    }
}
