package app.notifee.core.database;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import je.t;
import je.u;
import p297t2.f;
import p297t2.m;
import p297t2.r;
import p312u2.b;
import p327v2.e;
import p357x2.g;
import p357x2.h;

/* JADX INFO: loaded from: classes.dex */
public final class NotifeeCoreDatabase_Impl extends NotifeeCoreDatabase {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile t f21494s;

    @Override // app.notifee.core.database.NotifeeCoreDatabase
    public t E() {
        t tVar;
        if (this.f21494s != null) {
            return this.f21494s;
        }
        synchronized (this) {
            try {
                if (this.f21494s == null) {
                    this.f21494s = new u(this);
                }
                tVar = this.f21494s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    @Override // p297t2.r
    public m g() {
        return new m(this, new HashMap(0), new HashMap(0), "work_data");
    }

    @Override // p297t2.r
    public h h(f fVar) {
        return fVar.sqliteOpenHelperFactory.a(h.b.a(fVar.context).d(fVar.name).c(new p297t2.t(fVar, new a(2), "24b2477514809255df232947ce7928c4", "1ddaa4b892e61b0f7010597ddc582ed3")).b());
    }

    @Override // p297t2.r
    public List<b> j(Map<Class<? extends p312u2.a>, p312u2.a> map) {
        return Arrays.asList(new b[0]);
    }

    @Override // p297t2.r
    public Set<Class<? extends p312u2.a>> o() {
        return new HashSet();
    }

    @Override // p297t2.r
    public Map<Class<?>, List<Class<?>>> p() {
        HashMap map = new HashMap();
        map.put(t.class, Collections.emptyList());
        return map;
    }

    public class a extends t2.t.b {
        public a(int i10) {
            super(i10);
        }

        @Override // t2.t.b
        public void a(g gVar) {
            gVar.E("CREATE TABLE IF NOT EXISTS `work_data` (`id` TEXT NOT NULL, `notification` BLOB, `trigger` BLOB, `with_alarm_manager` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))");
            gVar.E("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.E("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '24b2477514809255df232947ce7928c4')");
        }

        @Override // t2.t.b
        public void b(g gVar) {
            gVar.E("DROP TABLE IF EXISTS `work_data`");
            if (((r) NotifeeCoreDatabase_Impl.this).mCallbacks != null) {
                int size = ((r) NotifeeCoreDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((r.b) ((r) NotifeeCoreDatabase_Impl.this).mCallbacks.get(i10)).b(gVar);
                }
            }
        }

        @Override // t2.t.b
        public void c(g gVar) {
            if (((r) NotifeeCoreDatabase_Impl.this).mCallbacks != null) {
                int size = ((r) NotifeeCoreDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((r.b) ((r) NotifeeCoreDatabase_Impl.this).mCallbacks.get(i10)).a(gVar);
                }
            }
        }

        @Override // t2.t.b
        public void d(g gVar) {
            ((r) NotifeeCoreDatabase_Impl.this).mDatabase = gVar;
            NotifeeCoreDatabase_Impl.this.u(gVar);
            if (((r) NotifeeCoreDatabase_Impl.this).mCallbacks != null) {
                int size = ((r) NotifeeCoreDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((r.b) ((r) NotifeeCoreDatabase_Impl.this).mCallbacks.get(i10)).c(gVar);
                }
            }
        }

        @Override // t2.t.b
        public void f(g gVar) throws IOException {
            p327v2.b.a(gVar);
        }

        @Override // t2.t.b
        public t2.t.c g(g gVar) {
            HashMap map = new HashMap(4);
            map.put("id", new e.a("id", "TEXT", true, 1, null, 1));
            map.put("notification", new e.a("notification", "BLOB", false, 0, null, 1));
            map.put("trigger", new e.a("trigger", "BLOB", false, 0, null, 1));
            map.put("with_alarm_manager", new e.a("with_alarm_manager", "INTEGER", true, 0, "0", 1));
            e eVar = new e("work_data", map, new HashSet(0), new HashSet(0));
            e eVarA = e.a(gVar, "work_data");
            if (eVar.equals(eVarA)) {
                return new t2.t.c(true, null);
            }
            return new t2.t.c(false, "work_data(app.notifee.core.database.WorkDataEntity).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
        }

        @Override // t2.t.b
        public void e(g gVar) {
        }
    }
}
