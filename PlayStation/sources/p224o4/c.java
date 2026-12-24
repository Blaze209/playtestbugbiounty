package p224o4;

import Z3.i;
import Z3.t;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p145j0.a;
import p179l4.g;

/* JADX INFO: compiled from: LoadPathCache.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t<?, ?, ?> f41652c = new t<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<p284s4.i, t<?, ?, ?>> f41653a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<p284s4.i> f41654b = new AtomicReference<>();

    private p284s4.i b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        p284s4.i andSet = this.f41654b.getAndSet(null);
        if (andSet == null) {
            andSet = new p284s4.i();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVar;
        p284s4.i iVarB = b(cls, cls2, cls3);
        synchronized (this.f41653a) {
            tVar = (t) this.f41653a.get(iVarB);
        }
        this.f41654b.set(iVarB);
        return tVar;
    }

    public boolean c(t<?, ?, ?> tVar) {
        return f41652c.equals(tVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, t<?, ?, ?> tVar) {
        synchronized (this.f41653a) {
            a<p284s4.i, t<?, ?, ?>> aVar = this.f41653a;
            p284s4.i iVar = new p284s4.i(cls, cls2, cls3);
            if (tVar == null) {
                tVar = f41652c;
            }
            aVar.put(iVar, tVar);
        }
    }
}
