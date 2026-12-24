package Sc;

import Vc.I;
import Vc.P;
import java.util.ServiceLoader;
import kotlin.Lazy;
import p277rc.C3181o;

/* JADX INFO: compiled from: BuiltInsLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8228a = a.f8229a;

    /* JADX INFO: compiled from: BuiltInsLoader.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f8229a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Lazy<b> f8230b = p262qc.h.b(p262qc.k.PUBLICATION, Sc.a.f8227q);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(b.class, b.class.getClassLoader());
            kotlin.jvm.internal.l.d(serviceLoaderLoad);
            b bVar = (b) C3181o.h0(serviceLoaderLoad);
            if (bVar != null) {
                return bVar;
            }
            throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }

        public final b c() {
            return f8230b.getValue();
        }
    }

    P a(Ld.n nVar, I i10, Iterable<? extends Xc.b> iterable, Xc.c cVar, Xc.a aVar, boolean z10);
}
