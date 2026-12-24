package com.google.gson.internal.bind;

import com.google.gson.p;
import com.google.gson.s;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: MapTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p379y9.c f28953q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final boolean f28954u;

    /* JADX INFO: compiled from: MapTypeAdapterFactory.java */
    private final class a<K, V> extends y<Map<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y<K> f28955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y<V> f28956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p379y9.j<? extends Map<K, V>> f28957c;

        public a(com.google.gson.f fVar, Type type, y<K> yVar, Type type2, y<V> yVar2, p379y9.j<? extends Map<K, V>> jVar) {
            this.f28955a = new m(fVar, yVar, type);
            this.f28956b = new m(fVar, yVar2, type2);
            this.f28957c = jVar;
        }

        private String e(com.google.gson.k kVar) {
            if (!kVar.p()) {
                if (kVar.n()) {
                    return "null";
                }
                throw new AssertionError();
            }
            p pVarF = kVar.f();
            if (pVarF.A()) {
                return String.valueOf(pVarF.w());
            }
            if (pVarF.y()) {
                return Boolean.toString(pVarF.s());
            }
            if (pVarF.B()) {
                return pVarF.x();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(B9.a aVar) throws IOException {
            B9.b bVarJ1 = aVar.J1();
            if (bVarJ1 == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            Map<K, V> mapA = this.f28957c.a();
            if (bVarJ1 == B9.b.BEGIN_ARRAY) {
                aVar.c();
                while (aVar.j0()) {
                    aVar.c();
                    K kB = this.f28955a.b(aVar);
                    if (mapA.put(kB, this.f28956b.b(aVar)) != null) {
                        throw new s("duplicate key: " + kB);
                    }
                    aVar.I();
                }
                aVar.I();
            } else {
                aVar.p();
                while (aVar.j0()) {
                    p379y9.f.f50015a.a(aVar);
                    K kB2 = this.f28955a.b(aVar);
                    if (mapA.put(kB2, this.f28956b.b(aVar)) != null) {
                        throw new s("duplicate key: " + kB2);
                    }
                }
                aVar.S();
            }
            return mapA;
        }

        @Override // com.google.gson.y
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(B9.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.v0();
                return;
            }
            if (!g.this.f28954u) {
                cVar.t();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.j0(String.valueOf(entry.getKey()));
                    this.f28956b.d(cVar, entry.getValue());
                }
                cVar.I();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z10 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                com.google.gson.k kVarC = this.f28955a.c(entry2.getKey());
                arrayList.add(kVarC);
                arrayList2.add(entry2.getValue());
                z10 |= kVarC.m() || kVarC.o();
            }
            if (!z10) {
                cVar.t();
                int size = arrayList.size();
                while (i10 < size) {
                    cVar.j0(e((com.google.gson.k) arrayList.get(i10)));
                    this.f28956b.d(cVar, (V) arrayList2.get(i10));
                    i10++;
                }
                cVar.I();
                return;
            }
            cVar.p();
            int size2 = arrayList.size();
            while (i10 < size2) {
                cVar.p();
                p379y9.n.b((com.google.gson.k) arrayList.get(i10), cVar);
                this.f28956b.d(cVar, (V) arrayList2.get(i10));
                cVar.D();
                i10++;
            }
            cVar.D();
        }
    }

    public g(p379y9.c cVar, boolean z10) {
        this.f28953q = cVar;
        this.f28954u = z10;
    }

    private y<?> b(com.google.gson.f fVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? n.f29034f : fVar.l(com.google.gson.reflect.a.get(type));
    }

    @Override // com.google.gson.z
    public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArrJ = p379y9.b.j(type, rawType);
        return new a(fVar, typeArrJ[0], b(fVar, typeArrJ[0]), typeArrJ[1], fVar.l(com.google.gson.reflect.a.get(typeArrJ[1])), this.f28953q.b(aVar));
    }
}
