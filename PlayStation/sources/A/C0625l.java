package A;

/* JADX INFO: renamed from: A.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StateObservable_ErrorWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class C0625l extends d1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f274a;

    C0625l(Throwable th) {
        if (th == null) {
            throw new NullPointerException("Null error");
        }
        this.f274a = th;
    }

    @Override // A.d1.a
    public Throwable a() {
        return this.f274a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d1.a) {
            return this.f274a.equals(((d1.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f274a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f274a + "}";
    }
}
