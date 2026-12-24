package p054d2;

import java.nio.ByteBuffer;
import p037c1.C1774a;
import p131i1.h;

/* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends h<o, p, l> implements k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f30783o;

    /* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
    class a extends p {
        a() {
        }

        @Override // p131i1.g
        public void t() {
            i.this.t(this);
        }
    }

    protected i(String str) {
        super(new o[2], new p[2]);
        this.f30783o = str;
        w(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p131i1.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final l k(Throwable th) {
        return new l("Unexpected decode error", th);
    }

    protected abstract j B(byte[] bArr, int i10, boolean z10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p131i1.h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final l l(o oVar, p pVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(oVar.f36815w);
            pVar.u(oVar.f36817y, B(byteBuffer.array(), byteBuffer.limit(), z10), oVar.f30799C);
            pVar.f36823w = false;
            return null;
        } catch (l e10) {
            return e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p131i1.h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final o i() {
        return new o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p131i1.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final p j() {
        return new a();
    }

    @Override // p054d2.k
    public void d(long j10) {
    }
}
