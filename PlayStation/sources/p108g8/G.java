package p108g8;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class G implements InterfaceC2540r0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient Set f34139q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient Map f34140u;

    G() {
    }

    @Override // p108g8.InterfaceC2540r0
    public final Set J() {
        Set set = this.f34139q;
        if (set != null) {
            return set;
        }
        Set setD = d();
        this.f34139q = setD;
        return setD;
    }

    @Override // p108g8.InterfaceC2540r0
    public final Map b0() {
        Map map = this.f34140u;
        if (map != null) {
            return map;
        }
        Map mapC = c();
        this.f34140u = mapC;
        return mapC;
    }

    abstract Map c();

    abstract Set d();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC2540r0) {
            return b0().equals(((InterfaceC2540r0) obj).b0());
        }
        return false;
    }

    public final int hashCode() {
        return b0().hashCode();
    }

    public final String toString() {
        return b0().toString();
    }
}
