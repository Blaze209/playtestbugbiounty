package p004a1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: SonicAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f13049c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f13050d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f13051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b.a f13052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.a f13053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f13054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f13056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f13057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortBuffer f13058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f13059m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f13060n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f13061o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13062p;

    public f() {
        b.a aVar = b.a.f13013e;
        this.f13051e = aVar;
        this.f13052f = aVar;
        this.f13053g = aVar;
        this.f13054h = aVar;
        ByteBuffer byteBuffer = b.f13012a;
        this.f13057k = byteBuffer;
        this.f13058l = byteBuffer.asShortBuffer();
        this.f13059m = byteBuffer;
        this.f13048b = -1;
    }

    public final long a(long j10) {
        if (this.f13061o < 1024) {
            return (long) (((double) this.f13049c) * j10);
        }
        long jL = this.f13060n - ((long) ((e) C1774a.f(this.f13056j)).l());
        int i10 = this.f13054h.f13014a;
        int i11 = this.f13053g.f13014a;
        return i10 == i11 ? S.r1(j10, jL, this.f13061o) : S.r1(j10, jL * ((long) i10), this.f13061o * ((long) i11));
    }

    public final void b(float f10) {
        if (this.f13050d != f10) {
            this.f13050d = f10;
            this.f13055i = true;
        }
    }

    @Override // p004a1.b
    public final boolean c() {
        return this.f13052f.f13014a != -1 && (Math.abs(this.f13049c - 1.0f) >= 1.0E-4f || Math.abs(this.f13050d - 1.0f) >= 1.0E-4f || this.f13052f.f13014a != this.f13051e.f13014a);
    }

    @Override // p004a1.b
    public final ByteBuffer d() {
        int iK;
        e eVar = this.f13056j;
        if (eVar != null && (iK = eVar.k()) > 0) {
            if (this.f13057k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f13057k = byteBufferOrder;
                this.f13058l = byteBufferOrder.asShortBuffer();
            } else {
                this.f13057k.clear();
                this.f13058l.clear();
            }
            eVar.j(this.f13058l);
            this.f13061o += (long) iK;
            this.f13057k.limit(iK);
            this.f13059m = this.f13057k;
        }
        ByteBuffer byteBuffer = this.f13059m;
        this.f13059m = b.f13012a;
        return byteBuffer;
    }

    @Override // p004a1.b
    public final void e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            e eVar = (e) C1774a.f(this.f13056j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f13060n += (long) iRemaining;
            eVar.t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // p004a1.b
    public final boolean f() {
        e eVar;
        return this.f13062p && ((eVar = this.f13056j) == null || eVar.k() == 0);
    }

    @Override // p004a1.b
    public final void flush() {
        if (c()) {
            b.a aVar = this.f13051e;
            this.f13053g = aVar;
            b.a aVar2 = this.f13052f;
            this.f13054h = aVar2;
            if (this.f13055i) {
                this.f13056j = new e(aVar.f13014a, aVar.f13015b, this.f13049c, this.f13050d, aVar2.f13014a);
            } else {
                e eVar = this.f13056j;
                if (eVar != null) {
                    eVar.i();
                }
            }
        }
        this.f13059m = b.f13012a;
        this.f13060n = 0L;
        this.f13061o = 0L;
        this.f13062p = false;
    }

    @Override // p004a1.b
    public final b.a g(b.a aVar) throws b.C0179b {
        if (aVar.f13016c != 2) {
            throw new b.C0179b(aVar);
        }
        int i10 = this.f13048b;
        if (i10 == -1) {
            i10 = aVar.f13014a;
        }
        this.f13051e = aVar;
        b.a aVar2 = new b.a(i10, aVar.f13015b, 2);
        this.f13052f = aVar2;
        this.f13055i = true;
        return aVar2;
    }

    @Override // p004a1.b
    public final void h() {
        e eVar = this.f13056j;
        if (eVar != null) {
            eVar.s();
        }
        this.f13062p = true;
    }

    public final void i(float f10) {
        if (this.f13049c != f10) {
            this.f13049c = f10;
            this.f13055i = true;
        }
    }

    @Override // p004a1.b
    public final void reset() {
        this.f13049c = 1.0f;
        this.f13050d = 1.0f;
        b.a aVar = b.a.f13013e;
        this.f13051e = aVar;
        this.f13052f = aVar;
        this.f13053g = aVar;
        this.f13054h = aVar;
        ByteBuffer byteBuffer = b.f13012a;
        this.f13057k = byteBuffer;
        this.f13058l = byteBuffer.asShortBuffer();
        this.f13059m = byteBuffer;
        this.f13048b = -1;
        this.f13055i = false;
        this.f13056j = null;
        this.f13060n = 0L;
        this.f13061o = 0L;
        this.f13062p = false;
    }
}
