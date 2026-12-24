package p119h4;

import Z3.v;
import p284s4.j;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements v<byte[]> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f35484q;

    public b(byte[] bArr) {
        this.f35484q = (byte[]) j.d(bArr);
    }

    @Override // Z3.v
    public int a() {
        return this.f35484q.length;
    }

    @Override // Z3.v
    public Class<byte[]> b() {
        return byte[].class;
    }

    @Override // Z3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f35484q;
    }

    @Override // Z3.v
    public void recycle() {
    }
}
