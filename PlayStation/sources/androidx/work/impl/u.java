package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21408a = G2.i.i("Schedulers");

    static t a(Context context, E e10) {
        androidx.work.impl.background.systemjob.e eVar = new androidx.work.impl.background.systemjob.e(context, e10);
        M2.p.a(context, SystemJobService.class, true);
        G2.i.e().a(f21408a, "Created SystemJobScheduler and enabled SystemJobService");
        return eVar;
    }

    public static void b(androidx.work.a aVar, WorkDatabase workDatabase, List<t> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        L2.v vVarJ = workDatabase.J();
        workDatabase.e();
        try {
            List<L2.u> listH = vVarJ.h(aVar.h());
            List<L2.u> listW = vVarJ.w(200);
            if (listH != null && listH.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<L2.u> it = listH.iterator();
                while (it.hasNext()) {
                    vVarJ.d(it.next().id, jCurrentTimeMillis);
                }
            }
            workDatabase.B();
            workDatabase.i();
            if (listH != null && listH.size() > 0) {
                L2.u[] uVarArr = (L2.u[]) listH.toArray(new L2.u[listH.size()]);
                for (t tVar : list) {
                    if (tVar.c()) {
                        tVar.f(uVarArr);
                    }
                }
            }
            if (listW == null || listW.size() <= 0) {
                return;
            }
            L2.u[] uVarArr2 = (L2.u[]) listW.toArray(new L2.u[listW.size()]);
            for (t tVar2 : list) {
                if (!tVar2.c()) {
                    tVar2.f(uVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.i();
            throw th;
        }
    }
}
