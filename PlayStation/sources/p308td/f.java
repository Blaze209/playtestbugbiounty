package p308td;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p277rc.Q;
import p293sd.a;

/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a.e f46869h;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(a.e types, String[] strings) {
        Set setT0;
        l.g(types, "types");
        l.g(strings, "strings");
        List<Integer> listZ = types.z();
        if (listZ.isEmpty()) {
            setT0 = Q.d();
        } else {
            l.d(listZ);
            setT0 = C3181o.T0(listZ);
        }
        List<a.e.c> listA = types.A();
        l.f(listA, "getRecordList(...)");
        super(strings, setT0, h.a(listA));
        this.f46869h = types;
    }
}
