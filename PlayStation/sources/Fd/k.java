package Fd;

import Vc.a0;
import Vc.h0;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p277rc.Q;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface k extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2597a = a.f2598a;

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f2598a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Function1<p323ud.f, Boolean> f2599b = j.f2596q;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean a(p323ud.f it) {
            kotlin.jvm.internal.l.g(it, "it");
            return true;
        }

        public final Function1<p323ud.f, Boolean> c() {
            return f2599b;
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f2600b = new b();

        private b() {
        }

        @Override // Fd.l, Fd.k
        public Set<p323ud.f> b() {
            return Q.d();
        }

        @Override // Fd.l, Fd.k
        public Set<p323ud.f> d() {
            return Q.d();
        }

        @Override // Fd.l, Fd.k
        public Set<p323ud.f> f() {
            return Q.d();
        }
    }

    Collection<? extends h0> a(p323ud.f fVar, p065dd.b bVar);

    Set<p323ud.f> b();

    Collection<? extends a0> c(p323ud.f fVar, p065dd.b bVar);

    Set<p323ud.f> d();

    Set<p323ud.f> f();
}
