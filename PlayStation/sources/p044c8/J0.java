package p044c8;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 extends R0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f22634q;

    J0(boolean z10) {
        this.f22634q = z10;
    }

    @Override // p044c8.R0
    protected final int b() {
        return R0.f((byte) -32);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        R0 r10 = (R0) obj;
        if (R0.f((byte) -32) != r10.b()) {
            return R0.f((byte) -32) - r10.b();
        }
        return (true != this.f22634q ? 20 : 21) - (true != ((J0) r10).f22634q ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && J0.class == obj.getClass() && this.f22634q == ((J0) obj).f22634q;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(R0.f((byte) -32)), Boolean.valueOf(this.f22634q)});
    }

    public final String toString() {
        return Boolean.toString(this.f22634q);
    }
}
