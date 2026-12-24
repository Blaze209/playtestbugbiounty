package p004a1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: BaseAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b.a f13019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected b.a f13020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.a f13021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f13022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f13023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f13024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13025h;

    public d() {
        ByteBuffer byteBuffer = b.f13012a;
        this.f13023f = byteBuffer;
        this.f13024g = byteBuffer;
        b.a aVar = b.a.f13013e;
        this.f13021d = aVar;
        this.f13022e = aVar;
        this.f13019b = aVar;
        this.f13020c = aVar;
    }

    protected final boolean a() {
        return this.f13024g.hasRemaining();
    }

    protected abstract b.a b(b.a aVar);

    @Override // p004a1.b
    public boolean c() {
        return this.f13022e != b.a.f13013e;
    }

    @Override // p004a1.b
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.f13024g;
        this.f13024g = b.f13012a;
        return byteBuffer;
    }

    @Override // p004a1.b
    public boolean f() {
        return this.f13025h && this.f13024g == b.f13012a;
    }

    @Override // p004a1.b
    public final void flush() {
        this.f13024g = b.f13012a;
        this.f13025h = false;
        this.f13019b = this.f13021d;
        this.f13020c = this.f13022e;
        i();
    }

    @Override // p004a1.b
    public final b.a g(b.a aVar) {
        this.f13021d = aVar;
        this.f13022e = b(aVar);
        return c() ? this.f13022e : b.a.f13013e;
    }

    @Override // p004a1.b
    public final void h() {
        this.f13025h = true;
        j();
    }

    protected final ByteBuffer l(int i10) {
        if (this.f13023f.capacity() < i10) {
            this.f13023f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f13023f.clear();
        }
        ByteBuffer byteBuffer = this.f13023f;
        this.f13024g = byteBuffer;
        return byteBuffer;
    }

    @Override // p004a1.b
    public final void reset() {
        flush();
        this.f13023f = b.f13012a;
        b.a aVar = b.a.f13013e;
        this.f13021d = aVar;
        this.f13022e = aVar;
        this.f13019b = aVar;
        this.f13020c = aVar;
        k();
    }

    protected void i() {
    }

    protected void j() {
    }

    protected void k() {
    }
}
