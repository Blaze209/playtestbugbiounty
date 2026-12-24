package p203md;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f40326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<j0> f40327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f40328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Y f40329d;

    public Y() {
        this(null, null, null, 7, null);
    }

    public final String a() {
        return this.f40328c;
    }

    public final List<j0> b() {
        return this.f40327b;
    }

    public final j0 c() {
        return this.f40326a;
    }

    public final Y d() {
        return this.f40329d;
    }

    public Y(j0 j0Var, List<j0> parametersInfo, String str) {
        l.g(parametersInfo, "parametersInfo");
        this.f40326a = j0Var;
        this.f40327b = parametersInfo;
        this.f40328c = str;
        Y y10 = null;
        if (str != null) {
            j0 j0VarA = j0Var != null ? j0Var.a() : null;
            ArrayList arrayList = new ArrayList(C3181o.w(parametersInfo, 10));
            for (j0 j0Var2 : parametersInfo) {
                arrayList.add(j0Var2 != null ? j0Var2.a() : null);
            }
            y10 = new Y(j0VarA, arrayList, null);
        }
        this.f40329d = y10;
    }

    public /* synthetic */ Y(j0 j0Var, List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : j0Var, (i10 & 2) != 0 ? C3181o.l() : list, (i10 & 4) != 0 ? null : str);
    }
}
