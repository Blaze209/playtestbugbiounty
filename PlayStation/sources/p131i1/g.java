package p131i1;

/* JADX INFO: compiled from: DecoderOutputBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends p131i1.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f36821u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f36822v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f36823w;

    /* JADX INFO: compiled from: DecoderOutputBuffer.java */
    public interface a<S extends g> {
        void a(S s10);
    }

    @Override // p131i1.a
    public void j() {
        super.j();
        this.f36821u = 0L;
        this.f36822v = 0;
        this.f36823w = false;
    }

    public abstract void t();
}
