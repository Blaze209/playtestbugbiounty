package app.notifee.core.database;

import android.content.Context;
import com.google.common.util.concurrent.s;
import com.google.common.util.concurrent.t;
import java.util.concurrent.Executors;
import p297t2.q;
import p297t2.r;
import p312u2.b;
import p357x2.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotifeeCoreDatabase extends r {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile NotifeeCoreDatabase f21491p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f21492q = t.b(Executors.newCachedThreadPool());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f21493r = new a(1, 2);

    public class a extends b {
        public a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p312u2.b
        public void a(g gVar) {
            gVar.E("ALTER TABLE work_data ADD COLUMN with_alarm_manager INTEGER NOT NULL DEFAULT 0");
        }
    }

    public static NotifeeCoreDatabase D(Context context) {
        if (f21491p == null) {
            synchronized (NotifeeCoreDatabase.class) {
                try {
                    if (f21491p == null) {
                        f21491p = (NotifeeCoreDatabase) q.a(context.getApplicationContext(), NotifeeCoreDatabase.class, "notifee_core_database").b(f21493r).d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f21491p;
    }

    public abstract je.t E();
}
