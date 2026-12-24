package T9;

import U9.b;
import java.util.Map;

/* JADX INFO: compiled from: PortalRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, b> f8777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, U9.a> f8778b;

    public a(Map<String, b> map, Map<String, U9.a> map2) {
        this.f8777a = map;
        this.f8778b = map2;
    }

    public U9.a a(String str) {
        return this.f8778b.get(str);
    }

    public b b(String str) {
        return this.f8777a.get(str);
    }

    public void c(U9.a aVar) {
        this.f8778b.put(aVar.getName(), aVar);
    }

    public void d(b bVar) {
        this.f8777a.put(bVar.getDestination(), bVar);
    }

    public void e(b bVar) {
        this.f8777a.remove(bVar);
    }
}
