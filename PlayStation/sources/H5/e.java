package H5;

import K5.C0774a;
import R5.D;
import R5.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PlatformBitmapFactoryProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LH5/e;", "", "<init>", "()V", "LR5/D;", "poolFactory", "LS5/c;", "platformDecoder", "LK5/a;", "closeableReferenceFactory", "LH5/d;", "a", "(LR5/D;LS5/c;LK5/a;)LH5/d;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f3512a = new e();

    private e() {
    }

    public static final d a(D poolFactory, S5.c platformDecoder, C0774a closeableReferenceFactory) {
        l.g(poolFactory, "poolFactory");
        l.g(platformDecoder, "platformDecoder");
        l.g(closeableReferenceFactory, "closeableReferenceFactory");
        i iVarB = poolFactory.b();
        l.f(iVarB, "getBitmapPool(...)");
        return new a(iVarB, closeableReferenceFactory);
    }
}
