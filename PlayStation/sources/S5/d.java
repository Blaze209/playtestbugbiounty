package S5;

import R5.D;
import R5.i;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PlatformDecoderFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LS5/d;", "", "<init>", "()V", "LR5/D;", "poolFactory", "", "gingerbreadDecoderEnabled", "useDecodeBufferHelper", "LS5/e;", "platformDecoderOptions", "LS5/c;", "a", "(LR5/D;ZZLS5/e;)LS5/c;", "Lw0/d;", "Ljava/nio/ByteBuffer;", "b", "(LR5/D;Z)Lw0/d;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f7933a = new d();

    private d() {
    }

    public static final c a(D poolFactory, boolean gingerbreadDecoderEnabled, boolean useDecodeBufferHelper, e platformDecoderOptions) {
        l.g(poolFactory, "poolFactory");
        l.g(platformDecoderOptions, "platformDecoderOptions");
        i iVarB = poolFactory.b();
        l.f(iVarB, "getBitmapPool(...)");
        return new b(iVarB, b(poolFactory, useDecodeBufferHelper), platformDecoderOptions);
    }

    public static final p340w0.d<ByteBuffer> b(D poolFactory, boolean useDecodeBufferHelper) {
        l.g(poolFactory, "poolFactory");
        if (useDecodeBufferHelper) {
            O4.b INSTANCE = O4.b.f6564a;
            l.f(INSTANCE, "INSTANCE");
            return INSTANCE;
        }
        int iE = poolFactory.e();
        p340w0.e eVar = new p340w0.e(iE);
        for (int i10 = 0; i10 < iE; i10++) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(O4.b.e());
            l.f(byteBufferAllocate, "allocate(...)");
            eVar.a(byteBufferAllocate);
        }
        return eVar;
    }
}
