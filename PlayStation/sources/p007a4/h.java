package p007a4;

/* JADX INFO: compiled from: IntegerArrayAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements a<int[]> {
    @Override // p007a4.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int q(int[] iArr) {
        return iArr.length;
    }

    @Override // p007a4.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i10) {
        return new int[i10];
    }

    @Override // p007a4.a
    public String o() {
        return "IntegerArrayPool";
    }

    @Override // p007a4.a
    public int p() {
        return 4;
    }
}
