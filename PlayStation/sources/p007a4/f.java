package p007a4;

/* JADX INFO: compiled from: ByteArrayAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements a<byte[]> {
    @Override // p007a4.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int q(byte[] bArr) {
        return bArr.length;
    }

    @Override // p007a4.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i10) {
        return new byte[i10];
    }

    @Override // p007a4.a
    public String o() {
        return "ByteArrayPool";
    }

    @Override // p007a4.a
    public int p() {
        return 1;
    }
}
