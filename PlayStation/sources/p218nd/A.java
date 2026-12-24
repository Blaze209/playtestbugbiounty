package p218nd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p278rd.c;
import p308td.d;

/* JADX INFO: compiled from: MemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f40916b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40917a;

    /* JADX INFO: compiled from: MemberSignature.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final A a(String name, String desc) {
            l.g(name, "name");
            l.g(desc, "desc");
            return new A(name + '#' + desc, null);
        }

        public final A b(d signature) {
            l.g(signature, "signature");
            if (signature instanceof d.b) {
                d.b bVar = (d.b) signature;
                return d(bVar.e(), bVar.d());
            }
            if (!(signature instanceof d.a)) {
                throw new p262qc.l();
            }
            d.a aVar = (d.a) signature;
            return a(aVar.e(), aVar.d());
        }

        public final A c(c nameResolver, sd.a.c signature) {
            l.g(nameResolver, "nameResolver");
            l.g(signature, "signature");
            return d(nameResolver.getString(signature.z()), nameResolver.getString(signature.y()));
        }

        public final A d(String name, String desc) {
            l.g(name, "name");
            l.g(desc, "desc");
            return new A(name + desc, null);
        }

        public final A e(A signature, int i10) {
            l.g(signature, "signature");
            return new A(signature.a() + '@' + i10, null);
        }

        private a() {
        }
    }

    public /* synthetic */ A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String a() {
        return this.f40917a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && l.c(this.f40917a, ((A) obj).f40917a);
    }

    public int hashCode() {
        return this.f40917a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f40917a + ')';
    }

    private A(String str) {
        this.f40917a = str;
    }
}
