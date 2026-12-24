package p030ba;

/* JADX INFO: renamed from: ba.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CounterPayloadGenerator.java */
/* JADX INFO: loaded from: classes2.dex */
class C1745e implements InterfaceC1764y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f22243a;

    C1745e() {
    }

    private long b() {
        long jMax = Math.max(this.f22243a + 1, 1L);
        this.f22243a = jMax;
        return jMax;
    }

    @Override // p030ba.InterfaceC1764y
    public byte[] a() {
        return C1760u.d(String.valueOf(b()));
    }
}
