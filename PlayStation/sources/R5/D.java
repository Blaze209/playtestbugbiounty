package R5;

import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: PoolFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f7745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.facebook.imagepipeline.memory.f f7746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f7747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.facebook.imagepipeline.memory.f f7748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.imagepipeline.memory.d f7749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.facebook.imagepipeline.memory.f f7750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O4.i f7751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private O4.l f7752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O4.a f7753i;

    public D(B b10) {
        this.f7745a = (B) L4.k.g(b10);
    }

    private com.facebook.imagepipeline.memory.f a() {
        if (this.f7746b == null) {
            try {
                this.f7746b = (com.facebook.imagepipeline.memory.f) AshmemMemoryChunkPool.class.getConstructor(O4.d.class, E.class, F.class).newInstance(this.f7745a.i(), this.f7745a.g(), this.f7745a.h());
            } catch (ClassNotFoundException unused) {
                this.f7746b = null;
            } catch (IllegalAccessException unused2) {
                this.f7746b = null;
            } catch (InstantiationException unused3) {
                this.f7746b = null;
            } catch (NoSuchMethodException unused4) {
                this.f7746b = null;
            } catch (InvocationTargetException unused5) {
                this.f7746b = null;
            }
        }
        return this.f7746b;
    }

    private com.facebook.imagepipeline.memory.f f(int i10) {
        if (i10 == 0) {
            return g();
        }
        if (i10 == 1) {
            return c();
        }
        if (i10 == 2) {
            return a();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    public i b() {
        byte b10;
        if (this.f7747c == null) {
            switch (this.f7745a.e()) {
                case "legacy_default_params":
                    b10 = 3;
                    break;
                case "legacy":
                    b10 = 4;
                    break;
                case "experimental":
                    b10 = 2;
                    break;
                case "dummy_with_tracking":
                    b10 = 1;
                    break;
                case "dummy":
                    b10 = 0;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                this.f7747c = new r();
            } else if (b10 == 1) {
                this.f7747c = new s();
            } else if (b10 == 2) {
                this.f7747c = new t(this.f7745a.b(), this.f7745a.a(), z.h(), this.f7745a.m() ? this.f7745a.i() : null);
            } else if (b10 != 3) {
                this.f7747c = new com.facebook.imagepipeline.memory.c(this.f7745a.i(), this.f7745a.c(), this.f7745a.d(), this.f7745a.l());
            } else {
                this.f7747c = new com.facebook.imagepipeline.memory.c(this.f7745a.i(), n.a(), this.f7745a.d(), this.f7745a.l());
            }
        }
        return this.f7747c;
    }

    public com.facebook.imagepipeline.memory.f c() {
        if (this.f7748d == null) {
            try {
                this.f7748d = (com.facebook.imagepipeline.memory.f) BufferMemoryChunkPool.class.getConstructor(O4.d.class, E.class, F.class).newInstance(this.f7745a.i(), this.f7745a.g(), this.f7745a.h());
            } catch (ClassNotFoundException unused) {
                this.f7748d = null;
            } catch (IllegalAccessException unused2) {
                this.f7748d = null;
            } catch (InstantiationException unused3) {
                this.f7748d = null;
            } catch (NoSuchMethodException unused4) {
                this.f7748d = null;
            } catch (InvocationTargetException unused5) {
                this.f7748d = null;
            }
        }
        return this.f7748d;
    }

    public com.facebook.imagepipeline.memory.d d() {
        if (this.f7749e == null) {
            this.f7749e = new com.facebook.imagepipeline.memory.d(this.f7745a.i(), this.f7745a.f());
        }
        return this.f7749e;
    }

    public int e() {
        return this.f7745a.f().f7760g;
    }

    public com.facebook.imagepipeline.memory.f g() {
        if (this.f7750f == null) {
            try {
                this.f7750f = (com.facebook.imagepipeline.memory.f) NativeMemoryChunkPool.class.getConstructor(O4.d.class, E.class, F.class).newInstance(this.f7745a.i(), this.f7745a.g(), this.f7745a.h());
            } catch (ClassNotFoundException e10) {
                M4.a.n("PoolFactory", "", e10);
                this.f7750f = null;
            } catch (IllegalAccessException e11) {
                M4.a.n("PoolFactory", "", e11);
                this.f7750f = null;
            } catch (InstantiationException e12) {
                M4.a.n("PoolFactory", "", e12);
                this.f7750f = null;
            } catch (NoSuchMethodException e13) {
                M4.a.n("PoolFactory", "", e13);
                this.f7750f = null;
            } catch (InvocationTargetException e14) {
                M4.a.n("PoolFactory", "", e14);
                this.f7750f = null;
            }
        }
        return this.f7750f;
    }

    public O4.i h() {
        return i(!K5.y.a() ? 1 : 0);
    }

    public O4.i i(int i10) {
        if (this.f7751g == null) {
            com.facebook.imagepipeline.memory.f fVarF = f(i10);
            L4.k.h(fVarF, "failed to get pool for chunk type: " + i10);
            this.f7751g = new y(fVarF, j());
        }
        return this.f7751g;
    }

    public O4.l j() {
        if (this.f7752h == null) {
            this.f7752h = new O4.l(k());
        }
        return this.f7752h;
    }

    public O4.a k() {
        if (this.f7753i == null) {
            this.f7753i = new com.facebook.imagepipeline.memory.e(this.f7745a.i(), this.f7745a.j(), this.f7745a.k());
        }
        return this.f7753i;
    }
}
