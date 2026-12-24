package p308td;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f46861b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String name, String desc) {
            super(null);
            l.g(name, "name");
            l.g(desc, "desc");
            this.f46860a = name;
            this.f46861b = desc;
        }

        @Override // p308td.d
        public String a() {
            return e() + ':' + d();
        }

        public final String b() {
            return this.f46860a;
        }

        public final String c() {
            return this.f46861b;
        }

        public String d() {
            return this.f46861b;
        }

        public String e() {
            return this.f46860a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f46860a, aVar.f46860a) && l.c(this.f46861b, aVar.f46861b);
        }

        public int hashCode() {
            return (this.f46860a.hashCode() * 31) + this.f46861b.hashCode();
        }
    }

    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f46863b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String name, String desc) {
            super(null);
            l.g(name, "name");
            l.g(desc, "desc");
            this.f46862a = name;
            this.f46863b = desc;
        }

        public static /* synthetic */ b c(b bVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f46862a;
            }
            if ((i10 & 2) != 0) {
                str2 = bVar.f46863b;
            }
            return bVar.b(str, str2);
        }

        @Override // p308td.d
        public String a() {
            return e() + d();
        }

        public final b b(String name, String desc) {
            l.g(name, "name");
            l.g(desc, "desc");
            return new b(name, desc);
        }

        public String d() {
            return this.f46863b;
        }

        public String e() {
            return this.f46862a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f46862a, bVar.f46862a) && l.c(this.f46863b, bVar.f46863b);
        }

        public int hashCode() {
            return (this.f46862a.hashCode() * 31) + this.f46863b.hashCode();
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String a();

    public final String toString() {
        return a();
    }

    private d() {
    }
}
