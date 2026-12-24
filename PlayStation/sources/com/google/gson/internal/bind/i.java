package com.google.gson.internal.bind;

import com.google.gson.w;
import com.google.gson.x;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ObjectTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends y<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z f28963c = f(w.f29100q);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.f f28964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f28965b;

    /* JADX INFO: compiled from: ObjectTypeAdapter.java */
    class a implements z {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x f28966q;

        a(x xVar) {
            this.f28966q = xVar;
        }

        @Override // com.google.gson.z
        public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            a aVar2 = null;
            if (aVar.getRawType() == Object.class) {
                return new i(fVar, this.f28966q, aVar2);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ObjectTypeAdapter.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28967a;

        static {
            int[] iArr = new int[B9.b.values().length];
            f28967a = iArr;
            try {
                iArr[B9.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28967a[B9.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28967a[B9.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28967a[B9.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28967a[B9.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28967a[B9.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ i(com.google.gson.f fVar, x xVar, a aVar) {
        this(fVar, xVar);
    }

    public static z e(x xVar) {
        return xVar == w.f29100q ? f28963c : f(xVar);
    }

    private static z f(x xVar) {
        return new a(xVar);
    }

    private Object g(B9.a aVar, B9.b bVar) throws IOException {
        int i10 = b.f28967a[bVar.ordinal()];
        if (i10 == 3) {
            return aVar.u1();
        }
        if (i10 == 4) {
            return this.f28965b.b(aVar);
        }
        if (i10 == 5) {
            return Boolean.valueOf(aVar.L0());
        }
        if (i10 == 6) {
            aVar.n1();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + bVar);
    }

    private Object h(B9.a aVar, B9.b bVar) throws IOException {
        int i10 = b.f28967a[bVar.ordinal()];
        if (i10 == 1) {
            aVar.c();
            return new ArrayList();
        }
        if (i10 != 2) {
            return null;
        }
        aVar.p();
        return new p379y9.h();
    }

    @Override // com.google.gson.y
    public Object b(B9.a aVar) throws IOException {
        B9.b bVarJ1 = aVar.J1();
        Object objH = h(aVar, bVarJ1);
        if (objH == null) {
            return g(aVar, bVarJ1);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.j0()) {
                String strB1 = objH instanceof Map ? aVar.b1() : null;
                B9.b bVarJ2 = aVar.J1();
                Object objH2 = h(aVar, bVarJ2);
                boolean z10 = objH2 != null;
                if (objH2 == null) {
                    objH2 = g(aVar, bVarJ2);
                }
                if (objH instanceof List) {
                    ((List) objH).add(objH2);
                } else {
                    ((Map) objH).put(strB1, objH2);
                }
                if (z10) {
                    arrayDeque.addLast(objH);
                    objH = objH2;
                }
            } else {
                if (objH instanceof List) {
                    aVar.I();
                } else {
                    aVar.S();
                }
                if (arrayDeque.isEmpty()) {
                    return objH;
                }
                objH = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.y
    public void d(B9.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.v0();
            return;
        }
        y yVarM = this.f28964a.m(obj.getClass());
        if (!(yVarM instanceof i)) {
            yVarM.d(cVar, obj);
        } else {
            cVar.t();
            cVar.I();
        }
    }

    private i(com.google.gson.f fVar, x xVar) {
        this.f28964a = fVar;
        this.f28965b = xVar;
    }
}
