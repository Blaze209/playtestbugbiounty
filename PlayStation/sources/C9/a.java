package C9;

import M7.C0860j;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f1343q;

    public a(String str, int i10) {
        super(C0860j.g(str, "Provided message must not be empty."));
        this.f1343q = i10;
    }

    public int a() {
        return this.f1343q;
    }

    public a(String str, int i10, Throwable th) {
        super(C0860j.g(str, "Provided message must not be empty."), th);
        this.f1343q = i10;
    }
}
