package p201mb;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;
import p141ib.i;
import p171kb.a;

/* JADX INFO: compiled from: DelegateStateContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<a, a> f40277c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f40278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f40279b;

    static {
        HashMap map = new HashMap();
        f40277c = map;
        e eVar = new e();
        map.put(eVar.a(), eVar);
        f fVar = new f();
        map.put(fVar.a(), fVar);
        d dVar = new d();
        map.put(dVar.a(), dVar);
        c cVar = new c();
        map.put(cVar.a(), cVar);
    }

    public b(a aVar, i iVar) {
        this.f40278a = f40277c.get(aVar);
        this.f40279b = iVar;
    }

    public synchronized a a() {
        return this.f40278a.a();
    }

    public synchronized void b(a aVar, Bundle bundle) {
        if (!this.f40278a.a().equals(aVar)) {
            a aVar2 = this.f40278a;
            a aVar3 = f40277c.get(aVar);
            aVar2.c(this, aVar3.a(), bundle);
            this.f40278a = aVar3;
            aVar3.b(this, aVar2.a(), bundle);
        }
    }

    i c() {
        return this.f40279b;
    }
}
