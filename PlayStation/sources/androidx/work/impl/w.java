package androidx.work.impl;

import L2.WorkGenerationalId;
import app.notifee.core.event.NotificationEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: StartStopToken.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/w;", "", "<init>", "()V", "LL2/m;", "id", "Landroidx/work/impl/v;", "d", "(LL2/m;)Landroidx/work/impl/v;", "b", "", "workSpecId", "", "c", "(Ljava/lang/String;)Ljava/util/List;", "", "a", "(LL2/m;)Z", "LL2/u;", "spec", "e", "(LL2/u;)Landroidx/work/impl/v;", "Ljava/lang/Object;", "lock", "", "Ljava/util/Map;", "runs", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<WorkGenerationalId, v> runs = new LinkedHashMap();

    public final boolean a(WorkGenerationalId id2) {
        boolean zContainsKey;
        kotlin.jvm.internal.l.g(id2, "id");
        synchronized (this.lock) {
            zContainsKey = this.runs.containsKey(id2);
        }
        return zContainsKey;
    }

    public final v b(WorkGenerationalId id2) {
        v vVarRemove;
        kotlin.jvm.internal.l.g(id2, "id");
        synchronized (this.lock) {
            vVarRemove = this.runs.remove(id2);
        }
        return vVarRemove;
    }

    public final List<v> c(String workSpecId) {
        List<v> listP0;
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        synchronized (this.lock) {
            try {
                Map<WorkGenerationalId, v> map = this.runs;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<WorkGenerationalId, v> entry : map.entrySet()) {
                    if (kotlin.jvm.internal.l.c(entry.getKey().getWorkSpecId(), workSpecId)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    this.runs.remove((WorkGenerationalId) it.next());
                }
                listP0 = C3181o.P0(linkedHashMap.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listP0;
    }

    public final v d(WorkGenerationalId id2) {
        v vVar;
        kotlin.jvm.internal.l.g(id2, "id");
        synchronized (this.lock) {
            try {
                Map<WorkGenerationalId, v> map = this.runs;
                v vVar2 = map.get(id2);
                if (vVar2 == null) {
                    vVar2 = new v(id2);
                    map.put(id2, vVar2);
                }
                vVar = vVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vVar;
    }

    public final v e(L2.u spec) {
        kotlin.jvm.internal.l.g(spec, "spec");
        return d(L2.x.a(spec));
    }
}
