package W9;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;
import p354x.C3252q;
import p354x.InterfaceC3249n;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: CameraSelector+byId.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lx/q$a;", "", "id", "b", "(Lx/q$a;Ljava/lang/String;)Lx/q$a;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final C3252q.a b(C3252q.a aVar, final String id2) {
        kotlin.jvm.internal.l.g(aVar, "<this>");
        kotlin.jvm.internal.l.g(id2, "id");
        C3252q.a aVarA = aVar.a(new InterfaceC3249n() { // from class: W9.b
            @Override // p354x.InterfaceC3249n
            public final List b(List list) {
                return c.c(id2, list);
            }
        });
        kotlin.jvm.internal.l.f(aVarA, "addCameraFilter(...)");
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(String str, List cameraInfos) {
        kotlin.jvm.internal.l.g(cameraInfos, "cameraInfos");
        ArrayList arrayList = new ArrayList();
        for (Object obj : cameraInfos) {
            InterfaceC3250o interfaceC3250o = (InterfaceC3250o) obj;
            kotlin.jvm.internal.l.d(interfaceC3250o);
            if (kotlin.jvm.internal.l.c(a.a(interfaceC3250o), str)) {
                arrayList.add(obj);
            }
        }
        return C3181o.R0(arrayList);
    }
}
