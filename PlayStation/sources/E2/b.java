package E2;

import java.util.Objects;

/* JADX INFO: compiled from: WebMessageCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c[] f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f2007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2008d;

    public b(String str, c[] cVarArr) {
        this.f2006b = str;
        this.f2007c = null;
        this.f2005a = cVarArr;
        this.f2008d = 0;
    }

    private void a(int i10) {
        if (i10 == this.f2008d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + c(this.f2008d) + " expected, but got " + c(i10));
    }

    private String c(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "Unknown" : "ArrayBuffer";
        }
        return "String";
    }

    public String b() {
        a(0);
        return this.f2006b;
    }

    public b(byte[] bArr, c[] cVarArr) {
        Objects.requireNonNull(bArr);
        this.f2007c = bArr;
        this.f2006b = null;
        this.f2005a = cVarArr;
        this.f2008d = 1;
    }
}
