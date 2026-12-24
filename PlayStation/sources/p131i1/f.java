package p131i1;

import Z0.C1276u;
import Z0.F;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: DecoderInputBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends p131i1.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f36811A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f36812B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C1276u f36813u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f36814v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ByteBuffer f36815w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f36816x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f36817y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ByteBuffer f36818z;

    /* JADX INFO: compiled from: DecoderInputBuffer.java */
    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f36819q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final int f36820u;

        public a(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
            this.f36819q = i10;
            this.f36820u = i11;
        }
    }

    static {
        F.a("media3.decoder");
    }

    public f(int i10) {
        this(i10, 0);
    }

    private ByteBuffer t(int i10) {
        int i11 = this.f36811A;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f36815w;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public static f x() {
        return new f(0);
    }

    @Override // p131i1.a
    public void j() {
        super.j();
        ByteBuffer byteBuffer = this.f36815w;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f36818z;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f36816x = false;
    }

    public void u(int i10) {
        int i11 = i10 + this.f36812B;
        ByteBuffer byteBuffer = this.f36815w;
        if (byteBuffer == null) {
            this.f36815w = t(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f36815w = byteBuffer;
            return;
        }
        ByteBuffer byteBufferT = t(i12);
        byteBufferT.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferT.put(byteBuffer);
        }
        this.f36815w = byteBufferT;
    }

    public final void v() {
        ByteBuffer byteBuffer = this.f36815w;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f36818z;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean w() {
        return k(1073741824);
    }

    public void y(int i10) {
        ByteBuffer byteBuffer = this.f36818z;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f36818z = ByteBuffer.allocate(i10);
        } else {
            this.f36818z.clear();
        }
    }

    public f(int i10, int i11) {
        this.f36814v = new c();
        this.f36811A = i10;
        this.f36812B = i11;
    }
}
