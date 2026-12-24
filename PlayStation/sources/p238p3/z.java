package p238p3;

import Fc.a;
import Yd.l;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.Metadata;
import p262qc.h;

/* JADX INFO: compiled from: ServiceLoaderComponentRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R1\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR)\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Lp3/z;", "", "<init>", "()V", "", "Lp3/h;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "f", "()Ljava/util/List;", "fetchers", "Lp3/f;", "c", "e", "decoders", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f42419a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Lazy fetchers = h.a(new a() { // from class: p3.x
        @Override // Fc.a
        public final Object invoke() {
            return z.d();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Lazy decoders = h.a(new a() { // from class: p3.y
        @Override // Fc.a
        public final Object invoke() {
            return z.c();
        }
    });

    private z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c() {
        return C3057c.c(l.I(l.c(ServiceLoader.load(InterfaceC3060f.class, InterfaceC3060f.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d() {
        return C3057c.c(l.I(l.c(ServiceLoader.load(h.class, h.class.getClassLoader()).iterator())));
    }

    public final List<InterfaceC3060f> e() {
        return (List) decoders.getValue();
    }

    public final List<h<?>> f() {
        return (List) fetchers.getValue();
    }
}
