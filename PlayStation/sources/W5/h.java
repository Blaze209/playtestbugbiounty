package W5;

/* JADX INFO: compiled from: SimpleImageTranscoderFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10290a;

    public h(int i10) {
        this.f10290a = i10;
    }

    @Override // W5.d
    public c createImageTranscoder(B5.c cVar, boolean z10) {
        return new g(z10, this.f10290a);
    }
}
