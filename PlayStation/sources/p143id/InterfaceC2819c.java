package p143id;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import p188ld.n;
import p188ld.r;
import p188ld.w;
import p277rc.C3181o;
import p277rc.Q;
import p323ud.f;

/* JADX INFO: renamed from: id.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2819c {

    /* JADX INFO: renamed from: id.c$a */
    /* JADX INFO: compiled from: DeclaredMemberIndex.kt */
    public static final class a implements InterfaceC2819c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f37190a = new a();

        private a() {
        }

        @Override // p143id.InterfaceC2819c
        public Set<f> a() {
            return Q.d();
        }

        @Override // p143id.InterfaceC2819c
        public n b(f name) {
            l.g(name, "name");
            return null;
        }

        @Override // p143id.InterfaceC2819c
        public Set<f> d() {
            return Q.d();
        }

        @Override // p143id.InterfaceC2819c
        public w e(f name) {
            l.g(name, "name");
            return null;
        }

        @Override // p143id.InterfaceC2819c
        public Set<f> f() {
            return Q.d();
        }

        @Override // p143id.InterfaceC2819c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List<r> c(f name) {
            l.g(name, "name");
            return C3181o.l();
        }
    }

    Set<f> a();

    n b(f fVar);

    Collection<r> c(f fVar);

    Set<f> d();

    w e(f fVar);

    Set<f> f();
}
