package p164k4;

import Z3.r;
import p134i4.b;

/* JADX INFO: compiled from: GifDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends b<c> implements r {
    public e(c cVar) {
        super(cVar);
    }

    @Override // Z3.v
    public int a() {
        return ((c) this.f36987q).i();
    }

    @Override // Z3.v
    public Class<c> b() {
        return c.class;
    }

    @Override // p134i4.b, Z3.r
    public void initialize() {
        ((c) this.f36987q).e().prepareToDraw();
    }

    @Override // Z3.v
    public void recycle() {
        ((c) this.f36987q).stop();
        ((c) this.f36987q).k();
    }
}
