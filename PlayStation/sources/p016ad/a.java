package p016ad;

import Dd.d;
import Fd.k;
import Yc.C1248p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;
import p218nd.n;
import p218nd.w;
import p218nd.x;
import p277rc.C3181o;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: PackagePartScopeCache.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f13395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f13396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<b, k> f13397c;

    public a(n resolver, g kotlinClassFinder) {
        l.g(resolver, "resolver");
        l.g(kotlinClassFinder, "kotlinClassFinder");
        this.f13395a = resolver;
        this.f13396b = kotlinClassFinder;
        this.f13397c = new ConcurrentHashMap<>();
    }

    public final k a(f fileClass) {
        Collection collectionE;
        l.g(fileClass, "fileClass");
        ConcurrentHashMap<b, k> concurrentHashMap = this.f13397c;
        b bVarF = fileClass.f();
        k kVar = concurrentHashMap.get(bVarF);
        if (kVar == null) {
            c cVarF = fileClass.f().f();
            if (fileClass.a().c() == p233od.a.EnumC0474a.MULTIFILE_CLASS) {
                List<String> listF = fileClass.a().f();
                collectionE = new ArrayList();
                for (String str : listF) {
                    b.a aVar = b.f47541d;
                    c cVarE = d.d(str).e();
                    l.f(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    x xVarB = w.b(this.f13396b, aVar.c(cVarE), Wd.c.a(this.f13395a.f().g()));
                    if (xVarB != null) {
                        collectionE.add(xVarB);
                    }
                }
            } else {
                collectionE = C3181o.e(fileClass);
            }
            C1248p c1248p = new C1248p(this.f13395a.f().q(), cVarF);
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionE.iterator();
            while (it.hasNext()) {
                k kVarC = this.f13395a.c(c1248p, (x) it.next());
                if (kVarC != null) {
                    arrayList.add(kVarC);
                }
            }
            List listP0 = C3181o.P0(arrayList);
            k kVarA = Fd.b.f2553d.a("package " + cVarF + " (" + fileClass + ')', listP0);
            k kVarPutIfAbsent = concurrentHashMap.putIfAbsent(bVarF, kVarA);
            kVar = kVarPutIfAbsent == null ? kVarA : kVarPutIfAbsent;
        }
        l.f(kVar, "getOrPut(...)");
        return kVar;
    }
}
