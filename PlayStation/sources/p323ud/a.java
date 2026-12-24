package p323ud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CallableId.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0551a f47533f = new C0551a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f47534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f47535h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f47536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f47537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f47538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f47539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f47540e;

    /* JADX INFO: renamed from: ud.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallableId.kt */
    public static final class C0551a {
        public /* synthetic */ C0551a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0551a() {
        }
    }

    static {
        f fVar = h.f47573m;
        f47534g = fVar;
        c cVarK = c.k(fVar);
        l.f(cVarK, "topLevel(...)");
        f47535h = cVarK;
    }

    private a(c cVar, c cVar2, f fVar, b bVar, c cVar3) {
        this.f47536a = cVar;
        this.f47537b = cVar2;
        this.f47538c = fVar;
        this.f47539d = bVar;
        this.f47540e = cVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (l.c(this.f47536a, aVar.f47536a) && l.c(this.f47537b, aVar.f47537b) && l.c(this.f47538c, aVar.f47538c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f47536a.hashCode()) * 31;
        c cVar = this.f47537b;
        return ((iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.f47538c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strB = this.f47536a.b();
        l.f(strB, "asString(...)");
        sb2.append(Zd.l.A(strB, '.', '/', false, 4, null));
        sb2.append("/");
        c cVar = this.f47537b;
        if (cVar != null) {
            sb2.append(cVar);
            sb2.append(".");
        }
        sb2.append(this.f47538c);
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(c packageName, f callableName) {
        this(packageName, null, callableName, null, null);
        l.g(packageName, "packageName");
        l.g(callableName, "callableName");
    }
}
