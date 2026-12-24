package p081ed;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p188ld.g;
import p188ld.u;
import p323ud.b;
import p323ud.c;

/* JADX INFO: renamed from: ed.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2156u {
    u a(c cVar, boolean z10);

    g b(a aVar);

    Set<String> c(c cVar);

    /* JADX INFO: renamed from: ed.u$a */
    /* JADX INFO: compiled from: JavaClassFinder.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f32258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f32259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f32260c;

        public a(b classId, byte[] bArr, g gVar) {
            l.g(classId, "classId");
            this.f32258a = classId;
            this.f32259b = bArr;
            this.f32260c = gVar;
        }

        public final b a() {
            return this.f32258a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f32258a, aVar.f32258a) && l.c(this.f32259b, aVar.f32259b) && l.c(this.f32260c, aVar.f32260c);
        }

        public int hashCode() {
            int iHashCode = this.f32258a.hashCode() * 31;
            byte[] bArr = this.f32259b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            g gVar = this.f32260c;
            return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f32258a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f32259b) + ", outerClass=" + this.f32260c + ')';
        }

        public /* synthetic */ a(b bVar, byte[] bArr, g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : gVar);
        }
    }
}
