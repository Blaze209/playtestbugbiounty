package com.google.gson.internal.bind;

import com.google.gson.s;
import com.google.gson.w;
import com.google.gson.x;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;

/* JADX INFO: compiled from: NumberTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends y<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z f28959b = f(w.f29101u);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f28960a;

    /* JADX INFO: compiled from: NumberTypeAdapter.java */
    class a implements z {
        a() {
        }

        @Override // com.google.gson.z
        public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == Number.class) {
                return h.this;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: NumberTypeAdapter.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28962a;

        static {
            int[] iArr = new int[B9.b.values().length];
            f28962a = iArr;
            try {
                iArr[B9.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28962a[B9.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28962a[B9.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private h(x xVar) {
        this.f28960a = xVar;
    }

    public static z e(x xVar) {
        return xVar == w.f29101u ? f28959b : f(xVar);
    }

    private static z f(x xVar) {
        return new h(xVar).new a();
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(B9.a aVar) throws IOException {
        B9.b bVarJ1 = aVar.J1();
        int i10 = b.f28962a[bVarJ1.ordinal()];
        if (i10 == 1) {
            aVar.n1();
            return null;
        }
        if (i10 == 2 || i10 == 3) {
            return this.f28960a.b(aVar);
        }
        throw new s("Expecting number, got: " + bVarJ1 + "; at path " + aVar.m());
    }

    @Override // com.google.gson.y
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(B9.c cVar, Number number) throws IOException {
        cVar.K1(number);
    }
}
