package p278rd;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p248pd.v;
import p248pd.w;
import p277rc.C3181o;

/* JADX INFO: compiled from: VersionRequirement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f45859b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f45860c = new h(C3181o.l());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<v> f45861a;

    /* JADX INFO: compiled from: VersionRequirement.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a(w table) {
            l.g(table, "table");
            if (table.x() == 0) {
                return b();
            }
            List<v> listY = table.y();
            l.f(listY, "getRequirementList(...)");
            return new h(listY, null);
        }

        public final h b() {
            return h.f45860c;
        }

        private a() {
        }
    }

    public /* synthetic */ h(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    private h(List<v> list) {
        this.f45861a = list;
    }
}
