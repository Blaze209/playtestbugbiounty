package p004a1;

import T8.AbstractC1093y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: AudioProcessingPipeline.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1093y<b> f13006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f13007b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f13008c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.a f13009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f13010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13011f;

    public a(AbstractC1093y<b> abstractC1093y) {
        this.f13006a = abstractC1093y;
        b.a aVar = b.a.f13013e;
        this.f13009d = aVar;
        this.f13010e = aVar;
        this.f13011f = false;
    }

    private int c() {
        return this.f13008c.length - 1;
    }

    private void g(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            for (int i10 = 0; i10 <= c(); i10++) {
                if (!this.f13008c[i10].hasRemaining()) {
                    b bVar = this.f13007b.get(i10);
                    if (!bVar.f()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f13008c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : b.f13012a;
                        long jRemaining = byteBuffer2.remaining();
                        bVar.e(byteBuffer2);
                        this.f13008c[i10] = bVar.d();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f13008c[i10].hasRemaining();
                    } else if (!this.f13008c[i10].hasRemaining() && i10 < c()) {
                        this.f13007b.get(i10 + 1).h();
                    }
                }
            }
        }
    }

    public b.a a(b.a aVar) throws b.C0179b {
        if (aVar.equals(b.a.f13013e)) {
            throw new b.C0179b(aVar);
        }
        for (int i10 = 0; i10 < this.f13006a.size(); i10++) {
            b bVar = this.f13006a.get(i10);
            b.a aVarG = bVar.g(aVar);
            if (bVar.c()) {
                C1774a.h(!aVarG.equals(b.a.f13013e));
                aVar = aVarG;
            }
        }
        this.f13010e = aVar;
        return aVar;
    }

    public void b() {
        this.f13007b.clear();
        this.f13009d = this.f13010e;
        this.f13011f = false;
        for (int i10 = 0; i10 < this.f13006a.size(); i10++) {
            b bVar = this.f13006a.get(i10);
            bVar.flush();
            if (bVar.c()) {
                this.f13007b.add(bVar);
            }
        }
        this.f13008c = new ByteBuffer[this.f13007b.size()];
        for (int i11 = 0; i11 <= c(); i11++) {
            this.f13008c[i11] = this.f13007b.get(i11).d();
        }
    }

    public ByteBuffer d() {
        if (!f()) {
            return b.f13012a;
        }
        ByteBuffer byteBuffer = this.f13008c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(b.f13012a);
        return this.f13008c[c()];
    }

    public boolean e() {
        return this.f13011f && this.f13007b.get(c()).f() && !this.f13008c[c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f13006a.size() != aVar.f13006a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f13006a.size(); i10++) {
            if (this.f13006a.get(i10) != aVar.f13006a.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return !this.f13007b.isEmpty();
    }

    public void h() {
        if (!f() || this.f13011f) {
            return;
        }
        this.f13011f = true;
        this.f13007b.get(0).h();
    }

    public int hashCode() {
        return this.f13006a.hashCode();
    }

    public void i(ByteBuffer byteBuffer) {
        if (!f() || this.f13011f) {
            return;
        }
        g(byteBuffer);
    }

    public void j() {
        for (int i10 = 0; i10 < this.f13006a.size(); i10++) {
            b bVar = this.f13006a.get(i10);
            bVar.flush();
            bVar.reset();
        }
        this.f13008c = new ByteBuffer[0];
        b.a aVar = b.a.f13013e;
        this.f13009d = aVar;
        this.f13010e = aVar;
        this.f13011f = false;
    }
}
