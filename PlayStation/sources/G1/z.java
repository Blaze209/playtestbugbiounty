package G1;

/* JADX INFO: compiled from: ForwardingExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
public class z implements InterfaceC0716q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0716q f2911a;

    public z(InterfaceC0716q interfaceC0716q) {
        this.f2911a = interfaceC0716q;
    }

    @Override // G1.InterfaceC0716q
    public int b(int i10) {
        return this.f2911a.b(i10);
    }

    @Override // G1.InterfaceC0716q
    public boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f2911a.c(bArr, i10, i11, z10);
    }

    @Override // G1.InterfaceC0716q
    public boolean d(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f2911a.d(bArr, i10, i11, z10);
    }

    @Override // G1.InterfaceC0716q
    public long e() {
        return this.f2911a.e();
    }

    @Override // G1.InterfaceC0716q
    public void f(int i10) {
        this.f2911a.f(i10);
    }

    @Override // G1.InterfaceC0716q
    public int g(byte[] bArr, int i10, int i11) {
        return this.f2911a.g(bArr, i10, i11);
    }

    @Override // G1.InterfaceC0716q
    public long getLength() {
        return this.f2911a.getLength();
    }

    @Override // G1.InterfaceC0716q
    public long getPosition() {
        return this.f2911a.getPosition();
    }

    @Override // G1.InterfaceC0716q
    public void i() {
        this.f2911a.i();
    }

    @Override // G1.InterfaceC0716q
    public void j(int i10) {
        this.f2911a.j(i10);
    }

    @Override // G1.InterfaceC0716q
    public boolean l(int i10, boolean z10) {
        return this.f2911a.l(i10, z10);
    }

    @Override // G1.InterfaceC0716q
    public void n(byte[] bArr, int i10, int i11) {
        this.f2911a.n(bArr, i10, i11);
    }

    @Override // G1.InterfaceC0716q, Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        return this.f2911a.read(bArr, i10, i11);
    }

    @Override // G1.InterfaceC0716q
    public void readFully(byte[] bArr, int i10, int i11) {
        this.f2911a.readFully(bArr, i10, i11);
    }
}
