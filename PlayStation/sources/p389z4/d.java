package p389z4;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: ReportRateLimiter.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<List<Object>> f50639a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static Date f50640b = new Date();

    static synchronized boolean a(c cVar) {
        boolean zContains;
        try {
            Date date = new Date();
            if ((date.getTime() / 1000) - (f50640b.getTime() / 1000) > 86400) {
                f50639a.clear();
                f50640b = date;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar.a());
            arrayList.add(cVar.b());
            arrayList.add(Integer.valueOf(cVar.c()));
            arrayList.add(cVar.d());
            arrayList.add(cVar.e());
            Set<List<Object>> set = f50639a;
            zContains = set.contains(arrayList);
            if (!zContains) {
                set.add(arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zContains;
    }
}
