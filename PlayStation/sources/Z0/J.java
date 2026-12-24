package Z0;

import java.io.IOException;

/* JADX INFO: compiled from: ParserException.java */
/* JADX INFO: loaded from: classes.dex */
public class J extends IOException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f11927q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f11928u;

    protected J(String str, Throwable th, boolean z10, int i10) {
        super(str, th);
        this.f11927q = z10;
        this.f11928u = i10;
    }

    public static J a(String str, Throwable th) {
        return new J(str, th, true, 1);
    }

    public static J b(String str, Throwable th) {
        return new J(str, th, true, 0);
    }

    public static J c(String str, Throwable th) {
        return new J(str, th, true, 4);
    }

    public static J d(String str) {
        return new J(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.f11927q + ", dataType=" + this.f11928u + "}";
    }
}
