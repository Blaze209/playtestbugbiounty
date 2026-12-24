package p044c8;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class P0 extends R0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f22644q;

    P0(String str) {
        this.f22644q = str;
    }

    @Override // p044c8.R0
    protected final int b() {
        return R0.f((byte) 96);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int length;
        int length2;
        R0 r10 = (R0) obj;
        if (R0.f((byte) 96) != r10.b()) {
            length2 = r10.b();
            length = R0.f((byte) 96);
        } else {
            String str = this.f22644q;
            int length3 = str.length();
            String str2 = ((P0) r10).f22644q;
            if (length3 == str2.length()) {
                return str.compareTo(str2);
            }
            length = str.length();
            length2 = str2.length();
        }
        return length - length2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && P0.class == obj.getClass()) {
            return this.f22644q.equals(((P0) obj).f22644q);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(R0.f((byte) 96)), this.f22644q});
    }

    public final String toString() {
        return "\"" + this.f22644q + "\"";
    }
}
