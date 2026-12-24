package Md;

/* JADX INFO: compiled from: TypeProjectionBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class F0 implements E0 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E0)) {
            return false;
        }
        E0 e10 = (E0) obj;
        return b() == e10.b() && a() == e10.a() && getType().equals(e10.getType());
    }

    public int hashCode() {
        int iHashCode = a().hashCode();
        if (M0.w(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (b() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (b()) {
            return "*";
        }
        if (a() == Q0.INVARIANT) {
            return getType().toString();
        }
        return a() + " " + getType();
    }
}
