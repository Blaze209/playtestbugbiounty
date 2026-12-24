package androidx.work.impl.background.systemalarm;

import G2.i;
import L2.u;
import L2.x;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ConstraintsCommandHandler.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f21295e = i.i("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f21298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final I2.e f21299d;

    c(Context context, int i10, g gVar) {
        this.f21296a = context;
        this.f21297b = i10;
        this.f21298c = gVar;
        this.f21299d = new I2.e(gVar.g().u(), (I2.c) null);
    }

    void a() {
        List<u> listI = this.f21298c.g().v().J().i();
        ConstraintProxy.a(this.f21296a, listI);
        this.f21299d.a(listI);
        ArrayList<u> arrayList = new ArrayList(listI.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (u uVar : listI) {
            String str = uVar.id;
            if (jCurrentTimeMillis >= uVar.c() && (!uVar.h() || this.f21299d.d(str))) {
                arrayList.add(uVar);
            }
        }
        for (u uVar2 : arrayList) {
            String str2 = uVar2.id;
            Intent intentC = b.c(this.f21296a, x.a(uVar2));
            i.e().a(f21295e, "Creating a delay_met command for workSpec with id (" + str2 + ")");
            this.f21298c.f().a().execute(new g.b(this.f21298c, intentC, this.f21297b));
        }
        this.f21299d.reset();
    }
}
