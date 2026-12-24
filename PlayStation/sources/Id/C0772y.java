package Id;

/* JADX INFO: renamed from: Id.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IncompatibleVersionErrorData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0772y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f4083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f4084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f4085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T f4086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p323ud.b f4088f;

    public C0772y(T t10, T t11, T t12, T t13, String filePath, p323ud.b classId) {
        kotlin.jvm.internal.l.g(filePath, "filePath");
        kotlin.jvm.internal.l.g(classId, "classId");
        this.f4083a = t10;
        this.f4084b = t11;
        this.f4085c = t12;
        this.f4086d = t13;
        this.f4087e = filePath;
        this.f4088f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0772y)) {
            return false;
        }
        C0772y c0772y = (C0772y) obj;
        return kotlin.jvm.internal.l.c(this.f4083a, c0772y.f4083a) && kotlin.jvm.internal.l.c(this.f4084b, c0772y.f4084b) && kotlin.jvm.internal.l.c(this.f4085c, c0772y.f4085c) && kotlin.jvm.internal.l.c(this.f4086d, c0772y.f4086d) && kotlin.jvm.internal.l.c(this.f4087e, c0772y.f4087e) && kotlin.jvm.internal.l.c(this.f4088f, c0772y.f4088f);
    }

    public int hashCode() {
        T t10 = this.f4083a;
        int iHashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f4084b;
        int iHashCode2 = (iHashCode + (t11 == null ? 0 : t11.hashCode())) * 31;
        T t12 = this.f4085c;
        int iHashCode3 = (iHashCode2 + (t12 == null ? 0 : t12.hashCode())) * 31;
        T t13 = this.f4086d;
        return ((((iHashCode3 + (t13 != null ? t13.hashCode() : 0)) * 31) + this.f4087e.hashCode()) * 31) + this.f4088f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f4083a + ", compilerVersion=" + this.f4084b + ", languageVersion=" + this.f4085c + ", expectedVersion=" + this.f4086d + ", filePath=" + this.f4087e + ", classId=" + this.f4088f + ')';
    }
}
