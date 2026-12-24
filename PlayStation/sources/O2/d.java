package O2;

import G2.i;
import L2.SystemIdInfo;
import L2.j;
import L2.o;
import L2.u;
import L2.x;
import L2.z;
import app.notifee.core.event.NotificationEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: DiagnosticsWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"LL2/o;", "workNameDao", "LL2/z;", "workTagDao", "LL2/j;", "systemIdInfoDao", "", "LL2/u;", "workSpecs", "", "d", "(LL2/o;LL2/z;LL2/j;Ljava/util/List;)Ljava/lang/String;", "workSpec", "name", "", "systemId", "tags", "c", "(LL2/u;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6452a;

    static {
        String strI = i.i("DiagnosticsWrkr");
        l.f(strI, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f6452a = strI;
    }

    private static final String c(u uVar, String str, Integer num, String str2) {
        return '\n' + uVar.id + "\t " + uVar.workerClassName + "\t " + num + "\t " + uVar.state.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(o oVar, z zVar, j jVar, List<u> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        for (u uVar : list) {
            SystemIdInfo systemIdInfoB = jVar.b(x.a(uVar));
            sb2.append(c(uVar, C3181o.p0(oVar.b(uVar.id), ",", null, null, 0, null, null, 62, null), systemIdInfoB != null ? Integer.valueOf(systemIdInfoB.systemId) : null, C3181o.p0(zVar.b(uVar.id), ",", null, null, 0, null, null, 62, null)));
        }
        String string = sb2.toString();
        l.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
