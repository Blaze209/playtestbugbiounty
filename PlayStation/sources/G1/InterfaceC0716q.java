package G1;

import Z0.InterfaceC1267k;

/* JADX INFO: renamed from: G1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0716q extends InterfaceC1267k {
    int b(int i10);

    boolean c(byte[] bArr, int i10, int i11, boolean z10);

    boolean d(byte[] bArr, int i10, int i11, boolean z10);

    long e();

    void f(int i10);

    int g(byte[] bArr, int i10, int i11);

    long getLength();

    long getPosition();

    void i();

    void j(int i10);

    boolean l(int i10, boolean z10);

    void n(byte[] bArr, int i10, int i11);

    @Override // Z0.InterfaceC1267k
    int read(byte[] bArr, int i10, int i11);

    void readFully(byte[] bArr, int i10, int i11);
}
