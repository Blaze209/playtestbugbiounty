package p242p7;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42464a;

    private c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f42464a = str;
    }

    public static c b(String str) {
        return new c(str);
    }

    public String a() {
        return this.f42464a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f42464a.equals(((c) obj).f42464a);
        }
        return false;
    }

    public int hashCode() {
        return this.f42464a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f42464a + "\"}";
    }
}
