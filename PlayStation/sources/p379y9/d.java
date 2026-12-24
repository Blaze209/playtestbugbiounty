package p379y9;

import B9.c;
import com.google.gson.b;
import com.google.gson.f;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p364x9.e;

/* JADX INFO: compiled from: Excluder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements z, Cloneable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final d f50001z = new d();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f50005w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f50002q = -1.0d;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f50003u = 136;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f50004v = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<com.google.gson.a> f50006x = Collections.emptyList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<com.google.gson.a> f50007y = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Excluder.java */
    class a<T> extends y<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile y<T> f50008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f50009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f50010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f50011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.gson.reflect.a f50012e;

        a(boolean z10, boolean z11, f fVar, com.google.gson.reflect.a aVar) {
            this.f50009b = z10;
            this.f50010c = z11;
            this.f50011d = fVar;
            this.f50012e = aVar;
        }

        private y<T> e() {
            y<T> yVar = this.f50008a;
            if (yVar != null) {
                return yVar;
            }
            y<T> yVarN = this.f50011d.n(d.this, this.f50012e);
            this.f50008a = yVarN;
            return yVarN;
        }

        @Override // com.google.gson.y
        public T b(B9.a aVar) throws IOException {
            if (!this.f50009b) {
                return e().b(aVar);
            }
            aVar.T1();
            return null;
        }

        @Override // com.google.gson.y
        public void d(c cVar, T t10) throws IOException {
            if (this.f50010c) {
                cVar.v0();
            } else {
                e().d(cVar, t10);
            }
        }
    }

    private static boolean g(Class<?> cls) {
        return cls.isMemberClass() && !A9.a.n(cls);
    }

    private boolean h(p364x9.d dVar) {
        if (dVar != null) {
            return this.f50002q >= dVar.value();
        }
        return true;
    }

    private boolean i(e eVar) {
        if (eVar != null) {
            return this.f50002q < eVar.value();
        }
        return true;
    }

    private boolean j(p364x9.d dVar, e eVar) {
        return h(dVar) && i(eVar);
    }

    @Override // com.google.gson.z
    public <T> y<T> a(f fVar, com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        boolean zE = e(rawType, true);
        boolean zE2 = e(rawType, false);
        if (zE || zE2) {
            return new a(zE2, zE, fVar, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean e(Class<?> cls, boolean z10) {
        if (this.f50002q != -1.0d && !j((p364x9.d) cls.getAnnotation(p364x9.d.class), (e) cls.getAnnotation(e.class))) {
            return true;
        }
        if (!this.f50004v && g(cls)) {
            return true;
        }
        if (!z10 && !Enum.class.isAssignableFrom(cls) && A9.a.l(cls)) {
            return true;
        }
        Iterator<com.google.gson.a> it = (z10 ? this.f50006x : this.f50007y).iterator();
        while (it.hasNext()) {
            if (it.next().b(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(Field field, boolean z10) {
        p364x9.a aVar;
        if ((this.f50003u & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f50002q != -1.0d && !j((p364x9.d) field.getAnnotation(p364x9.d.class), (e) field.getAnnotation(e.class))) || field.isSynthetic()) {
            return true;
        }
        if ((this.f50005w && ((aVar = (p364x9.a) field.getAnnotation(p364x9.a.class)) == null || (!z10 ? aVar.deserialize() : aVar.serialize()))) || e(field.getType(), z10)) {
            return true;
        }
        List<com.google.gson.a> list = z10 ? this.f50006x : this.f50007y;
        if (list.isEmpty()) {
            return false;
        }
        b bVar = new b(field);
        Iterator<com.google.gson.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().a(bVar)) {
                return true;
            }
        }
        return false;
    }
}
