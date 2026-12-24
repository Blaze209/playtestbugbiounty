package p081ed;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.h;
import p277rc.C3181o;
import p277rc.I;
import p323ud.c;

/* JADX INFO: compiled from: Jsr305Settings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f32117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O f32118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<c, O> f32119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f32120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f32121e;

    /* JADX WARN: Multi-variable type inference failed */
    public G(O globalLevel, O o10, Map<c, ? extends O> userDefinedLevelForSpecificAnnotation) {
        l.g(globalLevel, "globalLevel");
        l.g(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f32117a = globalLevel;
        this.f32118b = o10;
        this.f32119c = userDefinedLevelForSpecificAnnotation;
        this.f32120d = h.a(new F(this));
        O o11 = O.IGNORE;
        this.f32121e = globalLevel == o11 && o10 == o11 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] b(G g10) {
        List listC = C3181o.c();
        listC.add(g10.f32117a.d());
        O o10 = g10.f32118b;
        if (o10 != null) {
            listC.add("under-migration:" + o10.d());
        }
        for (Map.Entry<c, O> entry : g10.f32119c.entrySet()) {
            listC.add('@' + entry.getKey() + ':' + entry.getValue().d());
        }
        return (String[]) C3181o.a(listC).toArray(new String[0]);
    }

    public final O c() {
        return this.f32117a;
    }

    public final O d() {
        return this.f32118b;
    }

    public final Map<c, O> e() {
        return this.f32119c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return this.f32117a == g10.f32117a && this.f32118b == g10.f32118b && l.c(this.f32119c, g10.f32119c);
    }

    public final boolean f() {
        return this.f32121e;
    }

    public int hashCode() {
        int iHashCode = this.f32117a.hashCode() * 31;
        O o10 = this.f32118b;
        return ((iHashCode + (o10 == null ? 0 : o10.hashCode())) * 31) + this.f32119c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f32117a + ", migrationLevel=" + this.f32118b + ", userDefinedLevelForSpecificAnnotation=" + this.f32119c + ')';
    }

    public /* synthetic */ G(O o10, O o11, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o10, (i10 & 2) != 0 ? null : o11, (i10 & 4) != 0 ? I.h() : map);
    }
}
