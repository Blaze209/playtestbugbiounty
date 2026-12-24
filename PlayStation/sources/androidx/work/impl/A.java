package androidx.work.impl;

import android.content.Context;
import app.notifee.core.event.NotificationEvent;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkDatabasePathHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/work/impl/A;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lqc/E;", "d", "(Landroid/content/Context;)V", "Ljava/io/File;", "c", "(Landroid/content/Context;)Ljava/io/File;", "", "e", "(Landroid/content/Context;)Ljava/util/Map;", "b", "a", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f21198a = new A();

    private A() {
    }

    private final File c(Context context) {
        return new File(C1700a.f21278a.a(context), "androidx.work.workdb");
    }

    public static final void d(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        A a10 = f21198a;
        if (a10.b(context).exists()) {
            G2.i.e().a(B.f21199a, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry<File, File> entry : a10.e(context).entrySet()) {
                File key = entry.getKey();
                File value = entry.getValue();
                if (key.exists()) {
                    if (value.exists()) {
                        G2.i.e().k(B.f21199a, "Over-writing contents of " + value);
                    }
                    G2.i.e().a(B.f21199a, key.renameTo(value) ? "Migrated " + key + "to " + value : "Renaming " + key + " to " + value + " failed");
                }
            }
        }
    }

    public final File a(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        return c(context);
    }

    public final File b(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        kotlin.jvm.internal.l.f(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public final Map<File, File> e(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        File fileB = b(context);
        File fileA = a(context);
        String[] strArr = B.f21200b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(p277rc.I.d(strArr.length), 16));
        for (String str : strArr) {
            p262qc.n nVarA = p262qc.t.a(new File(fileB.getPath() + str), new File(fileA.getPath() + str));
            linkedHashMap.put(nVarA.c(), nVarA.d());
        }
        return p277rc.I.p(linkedHashMap, p262qc.t.a(fileB, fileA));
    }
}
