package p218nd;

import Id.A;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p188ld.g;
import p308td.e;
import p323ud.b;

/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface v extends A {

    /* JADX INFO: compiled from: KotlinClassFinder.kt */
    public static abstract class a {

        /* JADX INFO: renamed from: nd.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class C0464a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final byte[] f41029a;

            public final byte[] b() {
                return this.f41029a;
            }
        }

        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final x f41030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final byte[] f41031b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(x kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                l.g(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f41030a = kotlinJvmBinaryClass;
                this.f41031b = bArr;
            }

            public final x b() {
                return this.f41030a;
            }

            public /* synthetic */ b(x xVar, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(xVar, (i10 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a() {
            b bVar = this instanceof b ? (b) this : null;
            if (bVar != null) {
                return bVar.b();
            }
            return null;
        }

        private a() {
        }
    }

    a a(b bVar, e eVar);

    a c(g gVar, e eVar);
}
