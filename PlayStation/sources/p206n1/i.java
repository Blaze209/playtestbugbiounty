package p206n1;

import android.net.Uri;
import p037c1.K;

/* JADX INFO: compiled from: RangedUri.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f40561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40562d;

    public i(String str, long j10, long j11) {
        this.f40561c = str == null ? "" : str;
        this.f40559a = j10;
        this.f40560b = j11;
    }

    public i a(i iVar, String str) {
        String strC = c(str);
        if (iVar != null && strC.equals(iVar.c(str))) {
            long j10 = this.f40560b;
            if (j10 != -1) {
                long j11 = this.f40559a;
                if (j11 + j10 == iVar.f40559a) {
                    long j12 = iVar.f40560b;
                    return new i(strC, j11, j12 != -1 ? j10 + j12 : -1L);
                }
            }
            long j13 = iVar.f40560b;
            if (j13 != -1) {
                long j14 = iVar.f40559a;
                if (j14 + j13 == this.f40559a) {
                    return new i(strC, j14, j10 != -1 ? j13 + j10 : -1L);
                }
            }
        }
        return null;
    }

    public Uri b(String str) {
        return K.f(str, this.f40561c);
    }

    public String c(String str) {
        return K.e(str, this.f40561c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f40559a == iVar.f40559a && this.f40560b == iVar.f40560b && this.f40561c.equals(iVar.f40561c);
    }

    public int hashCode() {
        if (this.f40562d == 0) {
            this.f40562d = ((((527 + ((int) this.f40559a)) * 31) + ((int) this.f40560b)) * 31) + this.f40561c.hashCode();
        }
        return this.f40562d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f40561c + ", start=" + this.f40559a + ", length=" + this.f40560b + ")";
    }
}
