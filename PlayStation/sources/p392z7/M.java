package p392z7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Provider;
import p272r7.h;
import p272r7.i;
import p272r7.o;
import p317u7.e;
import p317u7.f;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes2.dex */
public class M implements InterfaceC3351d, A7.b, InterfaceC3350c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final p242p7.c f50695y = p242p7.c.b("proto");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final U f50696q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final B7.a f50697u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final B7.a f50698v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AbstractC3352e f50699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Provider<String> f50700x;

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface b<T, U> {
        U apply(T t10);
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f50701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f50702b;

        private c(String str, String str2) {
            this.f50701a = str;
            this.f50702b = str2;
        }
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface d<T> {
        T a();
    }

    M(B7.a aVar, B7.a aVar2, AbstractC3352e abstractC3352e, U u10, Provider<String> provider) {
        this.f50696q = u10;
        this.f50697u = aVar;
        this.f50698v = aVar2;
        this.f50699w = abstractC3352e;
        this.f50700x = provider;
    }

    private static byte[] A2(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void B2(p317u7.a.C0548a c0548a, Map<String, List<p317u7.c>> map) {
        for (Map.Entry<String, List<p317u7.c>> entry : map.entrySet()) {
            c0548a.a(p317u7.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] C2(long j10) {
        return (byte[]) G2(Q1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: z7.B
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.r2((Cursor) obj);
            }
        });
    }

    private <T> T D2(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.f50698v.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f50698v.a() >= ((long) this.f50699w.b()) + jA) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static p242p7.c E2(String str) {
        return str == null ? f50695y : p242p7.c.b(str);
    }

    private static String F2(Iterable<AbstractC3358k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<AbstractC3358k> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    static <T> T G2(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private u7.c.b M1(int i10) {
        u7.c.b bVar = u7.c.b.REASON_UNKNOWN;
        if (i10 == bVar.a()) {
            return bVar;
        }
        u7.c.b bVar2 = u7.c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.a()) {
            return bVar2;
        }
        u7.c.b bVar3 = u7.c.b.CACHE_FULL;
        if (i10 == bVar3.a()) {
            return bVar3;
        }
        u7.c.b bVar4 = u7.c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.a()) {
            return bVar4;
        }
        u7.c.b bVar5 = u7.c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.a()) {
            return bVar5;
        }
        u7.c.b bVar6 = u7.c.b.INVALID_PAYLOD;
        if (i10 == bVar6.a()) {
            return bVar6;
        }
        u7.c.b bVar7 = u7.c.b.SERVER_ERROR;
        if (i10 == bVar7.a()) {
            return bVar7;
        }
        p332v7.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    private void N1(final SQLiteDatabase sQLiteDatabase) {
        D2(new d() { // from class: z7.l
            @Override // z7.M.d
            public final Object a() {
                return M.b2(sQLiteDatabase);
            }
        }, new b() { // from class: z7.w
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.c2((Throwable) obj);
            }
        });
    }

    private long O1(SQLiteDatabase sQLiteDatabase, o oVar) {
        Long lV1 = V1(sQLiteDatabase, oVar);
        if (lV1 != null) {
            return lV1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(C7.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private p317u7.b R1() {
        return p317u7.b.b().b(e.c().b(P1()).c(AbstractC3352e.f50734a.f()).a()).a();
    }

    private long S1() {
        return Q1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long T1() {
        return Q1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private f U1() {
        final long jA = this.f50697u.a();
        return (f) W1(new b() { // from class: z7.C
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.g2(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long V1(SQLiteDatabase sQLiteDatabase, o oVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(C7.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) G2(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: z7.x
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.h2((Cursor) obj);
            }
        });
    }

    private boolean X1() {
        return S1() * T1() >= this.f50699w.f();
    }

    private List<AbstractC3358k> Y1(List<AbstractC3358k> list, Map<Long, Set<c>> map) {
        ListIterator<AbstractC3358k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC3358k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                i.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.f50701a, cVar.f50702b);
                }
                listIterator.set(AbstractC3358k.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object Z1(Cursor cursor) {
        while (cursor.moveToNext()) {
            t(cursor.getInt(0), u7.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a2(long j10, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j10)};
        G2(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: z7.r
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50751a.Z1((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b2(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c2(Throwable th) {
        throw new A7.a("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase d2(Throwable th) {
        throw new A7.a("Timed out while trying to open db.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long e2(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f f2(long j10, Cursor cursor) {
        cursor.moveToNext();
        return f.c().c(cursor.getLong(0)).b(j10).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f g2(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (f) G2(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: z7.D
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.f2(j10, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long h2(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean i2(o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lV1 = V1(sQLiteDatabase, oVar);
        return lV1 == null ? Boolean.FALSE : (Boolean) G2(Q1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lV1.toString()}), new b() { // from class: z7.t
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List j2(SQLiteDatabase sQLiteDatabase) {
        return (List) G2(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: z7.J
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.k2((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List k2(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(o.a().b(cursor.getString(1)).d(C7.a.b(cursor.getInt(2))).c(A2(cursor.getString(3))).a());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List l2(o oVar, SQLiteDatabase sQLiteDatabase) {
        List<AbstractC3358k> listY2 = y2(sQLiteDatabase, oVar, this.f50699w.d());
        for (p242p7.e eVar : p242p7.e.values()) {
            if (eVar != oVar.d()) {
                int iD = this.f50699w.d() - listY2.size();
                if (iD <= 0) {
                    break;
                }
                listY2.addAll(y2(sQLiteDatabase, oVar.f(eVar), iD));
            }
        }
        return Y1(listY2, z2(sQLiteDatabase, listY2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p317u7.a m2(Map map, p317u7.a.C0548a c0548a, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            u7.c.b bVarM1 = M1(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p317u7.c.c().c(bVarM1).b(j10).a());
        }
        B2(c0548a, map);
        c0548a.e(U1());
        c0548a.d(R1());
        c0548a.c(this.f50700x.get());
        return c0548a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p317u7.a n2(String str, final Map map, final p317u7.a.C0548a c0548a, SQLiteDatabase sQLiteDatabase) {
        return (p317u7.a) G2(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: z7.A
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50682a.m2(map, c0548a, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o2(List list, o oVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            i.a aVarK = i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z10) {
                aVarK.h(new h(E2(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new h(E2(cursor.getString(4)), C2(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC3358k.a(j10, oVar, aVarK.d()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p2(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long q2(i iVar, o oVar, SQLiteDatabase sQLiteDatabase) {
        if (X1()) {
            t(1L, u7.c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jO1 = O1(sQLiteDatabase, oVar);
        int iE = this.f50699w.e();
        byte[] bArrA = iVar.e().a();
        boolean z10 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jO1));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i10 - 1) * iE, Math.min(i10 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] r2(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s2(Cursor cursor) {
        while (cursor.moveToNext()) {
            t(cursor.getInt(0), u7.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object t2(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        G2(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: z7.u
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50756a.s2((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean u2(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v2(String str, u7.c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) G2(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())}), new b() { // from class: z7.y
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.u2((Cursor) obj);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.a()));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object w2(long j10, o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(C7.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(C7.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object x2(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f50697u.a()).execute();
        return null;
    }

    private List<AbstractC3358k> y2(SQLiteDatabase sQLiteDatabase, final o oVar, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lV1 = V1(sQLiteDatabase, oVar);
        if (lV1 == null) {
            return arrayList;
        }
        G2(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lV1.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: z7.v
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50757a.o2(arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map<Long, Set<c>> z2(SQLiteDatabase sQLiteDatabase, List<AbstractC3358k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).c());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        G2(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: z7.z
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.p2(map, (Cursor) obj);
            }
        });
        return map;
    }

    @Override // p392z7.InterfaceC3351d
    public void G(final o oVar, final long j10) {
        W1(new b() { // from class: z7.o
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.w2(j10, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p392z7.InterfaceC3351d
    public AbstractC3358k G0(final o oVar, final i iVar) {
        p332v7.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) W1(new b() { // from class: z7.m
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50740a.q2(iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC3358k.a(jLongValue, oVar, iVar);
    }

    @Override // p392z7.InterfaceC3351d
    public Iterable<AbstractC3358k> P0(final o oVar) {
        return (Iterable) W1(new b() { // from class: z7.L
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50693a.l2(oVar, (SQLiteDatabase) obj);
            }
        });
    }

    long P1() {
        return S1() * T1();
    }

    SQLiteDatabase Q1() {
        final U u10 = this.f50696q;
        Objects.requireNonNull(u10);
        return (SQLiteDatabase) D2(new d() { // from class: z7.E
            @Override // z7.M.d
            public final Object a() {
                return u10.getWritableDatabase();
            }
        }, new b() { // from class: z7.F
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.d2((Throwable) obj);
            }
        });
    }

    @Override // p392z7.InterfaceC3351d
    public long U0(o oVar) {
        return ((Long) G2(Q1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(C7.a.a(oVar.d()))}), new b() { // from class: z7.H
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.e2((Cursor) obj);
            }
        })).longValue();
    }

    <T> T W1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseQ1 = Q1();
        sQLiteDatabaseQ1.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseQ1);
            sQLiteDatabaseQ1.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseQ1.endTransaction();
        }
    }

    @Override // A7.b
    public <T> T b(A7.b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseQ1 = Q1();
        N1(sQLiteDatabaseQ1);
        try {
            T tC = aVar.c();
            sQLiteDatabaseQ1.setTransactionSuccessful();
            return tC;
        } finally {
            sQLiteDatabaseQ1.endTransaction();
        }
    }

    @Override // p392z7.InterfaceC3350c
    public void c() {
        W1(new b() { // from class: z7.p
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50747a.x2((SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f50696q.close();
    }

    @Override // p392z7.InterfaceC3351d
    public Iterable<o> d0() {
        return (Iterable) W1(new b() { // from class: z7.G
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.j2((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p392z7.InterfaceC3351d
    public int g() {
        final long jA = this.f50697u.a() - this.f50699w.c();
        return ((Integer) W1(new b() { // from class: z7.I
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50688a.a2(jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p392z7.InterfaceC3350c
    public p317u7.a p() {
        final p317u7.a.C0548a c0548aE = p317u7.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (p317u7.a) W1(new b() { // from class: z7.s
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50752a.n2(str, map, c0548aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p392z7.InterfaceC3350c
    public void t(final long j10, final u7.c.b bVar, final String str) {
        W1(new b() { // from class: z7.q
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return M.v2(str, bVar, j10, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p392z7.InterfaceC3351d
    public void w(Iterable<AbstractC3358k> iterable) {
        if (iterable.iterator().hasNext()) {
            Q1().compileStatement("DELETE FROM events WHERE _id in " + F2(iterable)).execute();
        }
    }

    @Override // p392z7.InterfaceC3351d
    public void y1(Iterable<AbstractC3358k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + F2(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            W1(new b() { // from class: z7.K
                @Override // z7.M.b
                public final Object apply(Object obj) {
                    return this.f50690a.t2(str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p392z7.InterfaceC3351d
    public boolean z(final o oVar) {
        return ((Boolean) W1(new b() { // from class: z7.n
            @Override // z7.M.b
            public final Object apply(Object obj) {
                return this.f50743a.i2(oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }
}
