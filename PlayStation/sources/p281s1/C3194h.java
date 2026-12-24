package p281s1;

import java.nio.ByteBuffer;
import p037c1.C1774a;
import p131i1.f;

/* JADX INFO: renamed from: s1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BatchBuffer.java */
/* JADX INFO: loaded from: classes.dex */
final class C3194h extends f {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f45981C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f45982D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f45983E;

    public C3194h() {
        super(2);
        this.f45983E = 32;
    }

    private boolean A(f fVar) {
        ByteBuffer byteBuffer;
        if (!E()) {
            return true;
        }
        if (this.f45982D >= this.f45983E) {
            return false;
        }
        ByteBuffer byteBuffer2 = fVar.f36815w;
        return byteBuffer2 == null || (byteBuffer = this.f36815w) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public long B() {
        return this.f36817y;
    }

    public long C() {
        return this.f45981C;
    }

    public int D() {
        return this.f45982D;
    }

    public boolean E() {
        return this.f45982D > 0;
    }

    public void F(int i10) {
        C1774a.a(i10 > 0);
        this.f45983E = i10;
    }

    @Override // p131i1.f, p131i1.a
    public void j() {
        super.j();
        this.f45982D = 0;
    }

    public boolean z(f fVar) {
        C1774a.a(!fVar.w());
        C1774a.a(!fVar.l());
        C1774a.a(!fVar.m());
        if (!A(fVar)) {
            return false;
        }
        int i10 = this.f45982D;
        this.f45982D = i10 + 1;
        if (i10 == 0) {
            this.f36817y = fVar.f36817y;
            if (fVar.o()) {
                q(1);
            }
        }
        ByteBuffer byteBuffer = fVar.f36815w;
        if (byteBuffer != null) {
            u(byteBuffer.remaining());
            this.f36815w.put(byteBuffer);
        }
        this.f45981C = fVar.f36817y;
        return true;
    }
}
