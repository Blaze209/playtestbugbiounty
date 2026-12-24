package p167k7;

import X3.i;
import X3.k;
import Z3.v;
import java.nio.ByteBuffer;
import p027b7.d;
import p075e7.c;
import p137i7.g;
import p137i7.h;
import p212n7.l;
import p212n7.m;

/* JADX INFO: compiled from: ByteBufferAnimationDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements k<ByteBuffer, com.github.penfeizhou.animation.decode.b> {

    /* JADX INFO: compiled from: ByteBufferAnimationDecoder.java */
    class a extends p182l7.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f38121a;

        a(ByteBuffer byteBuffer) {
            this.f38121a = byteBuffer;
        }

        @Override // p182l7.a
        public ByteBuffer b() {
            this.f38121a.position(0);
            return this.f38121a;
        }
    }

    /* JADX INFO: renamed from: k7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferAnimationDecoder.java */
    private static class C0429b implements v<com.github.penfeizhou.animation.decode.b> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final com.github.penfeizhou.animation.decode.b f38123q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f38124u;

        C0429b(com.github.penfeizhou.animation.decode.b bVar, int i10) {
            this.f38123q = bVar;
            this.f38124u = i10;
        }

        @Override // Z3.v
        public int a() {
            return this.f38124u;
        }

        @Override // Z3.v
        public Class<com.github.penfeizhou.animation.decode.b> b() {
            return com.github.penfeizhou.animation.decode.b.class;
        }

        @Override // Z3.v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.github.penfeizhou.animation.decode.b get() {
            return this.f38123q;
        }

        @Override // Z3.v
        public void recycle() {
            this.f38123q.R();
        }
    }

    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<com.github.penfeizhou.animation.decode.b> a(ByteBuffer byteBuffer, int i10, int i11, i iVar) {
        com.github.penfeizhou.animation.decode.b aVar;
        a aVar2 = new a(byteBuffer);
        if (m.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new l(aVar2, null);
        } else if (d.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new p027b7.b(aVar2, null);
        } else if (h.b(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new g(aVar2, null);
        } else {
            if (!c.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
                return null;
            }
            aVar = new p075e7.a(aVar2, null);
        }
        return new C0429b(aVar, byteBuffer.limit());
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, i iVar) {
        return (!((Boolean) iVar.c(p167k7.a.f38117b)).booleanValue() && m.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) || (!((Boolean) iVar.c(p167k7.a.f38118c)).booleanValue() && d.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) || ((!((Boolean) iVar.c(p167k7.a.f38116a)).booleanValue() && h.b(new com.github.penfeizhou.animation.io.a(byteBuffer))) || (!((Boolean) iVar.c(p167k7.a.f38120e)).booleanValue() && c.a(new com.github.penfeizhou.animation.io.a(byteBuffer))));
    }
}
