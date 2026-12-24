package Rc;

import Vc.i0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import p081ed.H;
import p081ed.I;
import p218nd.x;
import p277rc.C3181o;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7849a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<b> f7850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f7851c;

    static {
        List listO = C3181o.o(I.f32127a, I.f32138l, I.f32139m, I.f32130d, I.f32132f, I.f32135i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.a aVar = b.f47541d;
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(aVar.c((c) it.next()));
        }
        f7850b = linkedHashSet;
        b.a aVar2 = b.f47541d;
        c REPEATABLE_ANNOTATION = I.f32136j;
        l.f(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f7851c = aVar2.c(REPEATABLE_ANNOTATION);
    }

    private a() {
    }

    public final b a() {
        return f7851c;
    }

    public final Set<b> b() {
        return f7850b;
    }

    public final boolean c(x klass) {
        l.g(klass, "klass");
        z zVar = new z();
        klass.d(new C0110a(zVar), null);
        return zVar.f38662q;
    }

    /* JADX INFO: renamed from: Rc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
    public static final class C0110a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f7852a;

        C0110a(z zVar) {
            this.f7852a = zVar;
        }

        @Override // nd.x.c
        public x.a c(b classId, i0 source) {
            l.g(classId, "classId");
            l.g(source, "source");
            if (!l.c(classId, H.f32122a.a())) {
                return null;
            }
            this.f7852a.f38662q = true;
            return null;
        }

        @Override // nd.x.c
        public void a() {
        }
    }
}
