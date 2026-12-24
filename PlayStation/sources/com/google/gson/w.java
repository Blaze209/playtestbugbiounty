package com.google.gson;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ToNumberPolicy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w implements x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final w f29100q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final w f29101u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final w f29102v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final w f29103w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ w[] f29104x;

    /* JADX INFO: compiled from: ToNumberPolicy.java */
    final enum a extends w {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.x
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Double b(B9.a aVar) {
            return Double.valueOf(aVar.T0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f29100q = aVar;
        w wVar = new w("LAZILY_PARSED_NUMBER", 1) { // from class: com.google.gson.w.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.x
            public Number b(B9.a aVar2) {
                return new p379y9.g(aVar2.u1());
            }
        };
        f29101u = wVar;
        w wVar2 = new w("LONG_OR_DOUBLE", 2) { // from class: com.google.gson.w.c
            {
                a aVar2 = null;
            }

            private Number d(String str, B9.a aVar2) throws B9.d {
                try {
                    Double dValueOf = Double.valueOf(str);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!aVar2.m0()) {
                            throw new B9.d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar2.e0());
                        }
                    }
                    return dValueOf;
                } catch (NumberFormatException e10) {
                    throw new o("Cannot parse " + str + "; at path " + aVar2.e0(), e10);
                }
            }

            @Override // com.google.gson.x
            public Number b(B9.a aVar2) throws IOException {
                String strU1 = aVar2.u1();
                if (strU1.indexOf(46) >= 0) {
                    return d(strU1, aVar2);
                }
                try {
                    return Long.valueOf(Long.parseLong(strU1));
                } catch (NumberFormatException unused) {
                    return d(strU1, aVar2);
                }
            }
        };
        f29102v = wVar2;
        w wVar3 = new w("BIG_DECIMAL", 3) { // from class: com.google.gson.w.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.x
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public BigDecimal b(B9.a aVar2) throws IOException {
                String strU1 = aVar2.u1();
                try {
                    return p379y9.i.b(strU1);
                } catch (NumberFormatException e10) {
                    throw new o("Cannot parse " + strU1 + "; at path " + aVar2.e0(), e10);
                }
            }
        };
        f29103w = wVar3;
        f29104x = new w[]{aVar, wVar, wVar2, wVar3};
    }

    private w(String str, int i10) {
        super(str, i10);
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f29104x.clone();
    }

    /* synthetic */ w(String str, int i10, a aVar) {
        this(str, i10);
    }
}
