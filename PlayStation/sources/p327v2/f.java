package p327v2;

import Cc.a;
import android.database.Cursor;
import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p277rc.I;
import p277rc.Q;
import p357x2.g;

/* JADX INFO: compiled from: TableInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\n\u001a)\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lx2/g;", "database", "", "tableName", "Lv2/e;", "f", "(Lx2/g;Ljava/lang/String;)Lv2/e;", "", "Lv2/e$c;", "c", "(Lx2/g;Ljava/lang/String;)Ljava/util/Set;", "Landroid/database/Cursor;", "cursor", "", "Lv2/e$d;", "b", "(Landroid/database/Cursor;)Ljava/util/List;", "", "Lv2/e$a;", "a", "(Lx2/g;Ljava/lang/String;)Ljava/util/Map;", "Lv2/e$e;", "e", "name", "", "unique", "d", "(Lx2/g;Ljava/lang/String;Z)Lv2/e$e;", "room-runtime_release"}, k = 2, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class f {
    private static final Map<String, e.a> a(g gVar, String str) throws IOException {
        Cursor cursorD0 = gVar.D0("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorD0.getColumnCount() <= 0) {
                Map<String, e.a> mapH = I.h();
                a.a(cursorD0, null);
                return mapH;
            }
            int columnIndex = cursorD0.getColumnIndex("name");
            int columnIndex2 = cursorD0.getColumnIndex("type");
            int columnIndex3 = cursorD0.getColumnIndex("notnull");
            int columnIndex4 = cursorD0.getColumnIndex("pk");
            int columnIndex5 = cursorD0.getColumnIndex("dflt_value");
            Map mapC = I.c();
            while (cursorD0.moveToNext()) {
                String name = cursorD0.getString(columnIndex);
                String type = cursorD0.getString(columnIndex2);
                boolean z10 = cursorD0.getInt(columnIndex3) != 0;
                int i10 = cursorD0.getInt(columnIndex4);
                String string = cursorD0.getString(columnIndex5);
                l.f(name, "name");
                l.f(type, "type");
                mapC.put(name, new e.a(name, type, z10, i10, string, 2));
            }
            Map<String, e.a> mapB = I.b(mapC);
            a.a(cursorD0, null);
            return mapB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(cursorD0, th);
                throw th2;
            }
        }
    }

    private static final List<e.d> b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        List listC = C3181o.c();
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(columnIndex);
            int i11 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            l.f(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            l.f(string2, "cursor.getString(toColumnIndex)");
            listC.add(new e.d(i10, i11, string, string2));
        }
        return C3181o.I0(C3181o.a(listC));
    }

    private static final Set<e.c> c(g gVar, String str) throws IOException {
        Cursor cursorD0 = gVar.D0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorD0.getColumnIndex("id");
            int columnIndex2 = cursorD0.getColumnIndex("seq");
            int columnIndex3 = cursorD0.getColumnIndex("table");
            int columnIndex4 = cursorD0.getColumnIndex("on_delete");
            int columnIndex5 = cursorD0.getColumnIndex("on_update");
            List<e.d> listB = b(cursorD0);
            cursorD0.moveToPosition(-1);
            Set setB = Q.b();
            while (cursorD0.moveToNext()) {
                if (cursorD0.getInt(columnIndex2) == 0) {
                    int i10 = cursorD0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<e.d> arrayList3 = new ArrayList();
                    for (Object obj : listB) {
                        if (((e.d) obj).getId() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    for (e.d dVar : arrayList3) {
                        arrayList.add(dVar.getFrom());
                        arrayList2.add(dVar.getTo());
                    }
                    String string = cursorD0.getString(columnIndex3);
                    l.f(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursorD0.getString(columnIndex4);
                    l.f(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursorD0.getString(columnIndex5);
                    l.f(string3, "cursor.getString(onUpdateColumnIndex)");
                    setB.add(new e.c(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set<e.c> setA = Q.a(setB);
            a.a(cursorD0, null);
            return setA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(cursorD0, th);
                throw th2;
            }
        }
    }

    private static final e.C0557e d(g gVar, String str, boolean z10) throws IOException {
        Cursor cursorD0 = gVar.D0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorD0.getColumnIndex("seqno");
            int columnIndex2 = cursorD0.getColumnIndex("cid");
            int columnIndex3 = cursorD0.getColumnIndex("name");
            int columnIndex4 = cursorD0.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorD0.moveToNext()) {
                    if (cursorD0.getInt(columnIndex2) >= 0) {
                        int i10 = cursorD0.getInt(columnIndex);
                        String columnName = cursorD0.getString(columnIndex3);
                        String str2 = cursorD0.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i10);
                        l.f(columnName, "columnName");
                        treeMap.put(numValueOf, columnName);
                        treeMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                l.f(collectionValues, "columnsMap.values");
                List listP0 = C3181o.P0(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                l.f(collectionValues2, "ordersMap.values");
                e.C0557e c0557e = new e.C0557e(str, z10, listP0, C3181o.P0(collectionValues2));
                a.a(cursorD0, null);
                return c0557e;
            }
            a.a(cursorD0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(cursorD0, th);
                throw th2;
            }
        }
    }

    private static final Set<e.C0557e> e(g gVar, String str) throws IOException {
        Cursor cursorD0 = gVar.D0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorD0.getColumnIndex("name");
            int columnIndex2 = cursorD0.getColumnIndex("origin");
            int columnIndex3 = cursorD0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set setB = Q.b();
                while (cursorD0.moveToNext()) {
                    if (l.c("c", cursorD0.getString(columnIndex2))) {
                        String name = cursorD0.getString(columnIndex);
                        boolean z10 = true;
                        if (cursorD0.getInt(columnIndex3) != 1) {
                            z10 = false;
                        }
                        l.f(name, "name");
                        e.C0557e c0557eD = d(gVar, name, z10);
                        if (c0557eD == null) {
                            a.a(cursorD0, null);
                            return null;
                        }
                        setB.add(c0557eD);
                    }
                }
                Set<e.C0557e> setA = Q.a(setB);
                a.a(cursorD0, null);
                return setA;
            }
            a.a(cursorD0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(cursorD0, th);
                throw th2;
            }
        }
    }

    public static final e f(g database, String tableName) {
        l.g(database, "database");
        l.g(tableName, "tableName");
        return new e(tableName, a(database, tableName), c(database, tableName), e(database, tableName));
    }
}
