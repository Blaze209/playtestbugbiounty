package p323ud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ClassId.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f47541d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f47542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f47543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f47544c;

    /* JADX INFO: compiled from: ClassId.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ b b(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.a(str, z10);
        }

        public final b a(String string, boolean z10) {
            String strB;
            String str;
            l.g(string, "string");
            int iY = Zd.l.Y(string, '`', 0, false, 6, null);
            if (iY == -1) {
                iY = string.length();
            }
            int iF0 = Zd.l.f0(string, "/", iY, false, 4, null);
            if (iF0 == -1) {
                strB = Zd.l.B(string, "`", "", false, 4, null);
                str = "";
            } else {
                String strSubstring = string.substring(0, iF0);
                l.f(strSubstring, "substring(...)");
                String strA = Zd.l.A(strSubstring, '/', '.', false, 4, null);
                String strSubstring2 = string.substring(iF0 + 1);
                l.f(strSubstring2, "substring(...)");
                strB = Zd.l.B(strSubstring2, "`", "", false, 4, null);
                str = strA;
            }
            return new b(new c(str), new c(strB), z10);
        }

        public final b c(c topLevelFqName) {
            l.g(topLevelFqName, "topLevelFqName");
            c cVarE = topLevelFqName.e();
            l.f(cVarE, "parent(...)");
            f fVarG = topLevelFqName.g();
            l.f(fVarG, "shortName(...)");
            return new b(cVarE, fVarG);
        }

        private a() {
        }
    }

    public b(c packageFqName, c relativeClassName, boolean z10) {
        l.g(packageFqName, "packageFqName");
        l.g(relativeClassName, "relativeClassName");
        this.f47542a = packageFqName;
        this.f47543b = relativeClassName;
        this.f47544c = z10;
        relativeClassName.d();
    }

    private static final String c(c cVar) {
        String strB = cVar.b();
        l.f(strB, "asString(...)");
        if (!Zd.l.L(strB, '/', false, 2, null)) {
            return strB;
        }
        return '`' + strB + '`';
    }

    public static final b k(c cVar) {
        return f47541d.c(cVar);
    }

    public final c a() {
        if (this.f47542a.d()) {
            return this.f47543b;
        }
        return new c(this.f47542a.b() + '.' + this.f47543b.b());
    }

    public final String b() {
        if (this.f47542a.d()) {
            return c(this.f47543b);
        }
        StringBuilder sb2 = new StringBuilder();
        String strB = this.f47542a.b();
        l.f(strB, "asString(...)");
        sb2.append(Zd.l.A(strB, '.', '/', false, 4, null));
        sb2.append("/");
        sb2.append(c(this.f47543b));
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    public final b d(f name) {
        l.g(name, "name");
        c cVar = this.f47542a;
        c cVarC = this.f47543b.c(name);
        l.f(cVarC, "child(...)");
        return new b(cVar, cVarC, this.f47544c);
    }

    public final b e() {
        c cVarE = this.f47543b.e();
        l.f(cVarE, "parent(...)");
        if (cVarE.d()) {
            return null;
        }
        return new b(this.f47542a, cVarE, this.f47544c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f47542a, bVar.f47542a) && l.c(this.f47543b, bVar.f47543b) && this.f47544c == bVar.f47544c;
    }

    public final c f() {
        return this.f47542a;
    }

    public final c g() {
        return this.f47543b;
    }

    public final f h() {
        f fVarG = this.f47543b.g();
        l.f(fVarG, "shortName(...)");
        return fVarG;
    }

    public int hashCode() {
        return (((this.f47542a.hashCode() * 31) + this.f47543b.hashCode()) * 31) + Boolean.hashCode(this.f47544c);
    }

    public final boolean i() {
        return this.f47544c;
    }

    public final boolean j() {
        return !this.f47543b.e().d();
    }

    public String toString() {
        if (!this.f47542a.d()) {
            return b();
        }
        return '/' + b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(c packageFqName, f topLevelName) {
        l.g(packageFqName, "packageFqName");
        l.g(topLevelName, "topLevelName");
        c cVarK = c.k(topLevelName);
        l.f(cVarK, "topLevel(...)");
        this(packageFqName, cVarK, false);
    }
}
