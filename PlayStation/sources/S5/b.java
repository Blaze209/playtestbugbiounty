package S5;

import R5.i;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OreoDecoder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LS5/b;", "LS5/a;", "LR5/i;", "bitmapPool", "Lw0/d;", "Ljava/nio/ByteBuffer;", "decodeBuffers", "LS5/e;", "platformDecoderOptions", "<init>", "(LR5/i;Lw0/d;LS5/e;)V", "", Snapshot.WIDTH, Snapshot.HEIGHT, "Landroid/graphics/BitmapFactory$Options;", "options", "d", "(IILandroid/graphics/BitmapFactory$Options;)I", "h", "LS5/e;", "getPlatformDecoderOptions", "()LS5/e;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@TargetApi(26)
public final class b extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final e platformDecoderOptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i bitmapPool, p340w0.d<ByteBuffer> decodeBuffers, e platformDecoderOptions) {
        super(bitmapPool, decodeBuffers, platformDecoderOptions);
        l.g(bitmapPool, "bitmapPool");
        l.g(decodeBuffers, "decodeBuffers");
        l.g(platformDecoderOptions, "platformDecoderOptions");
        this.platformDecoderOptions = platformDecoderOptions;
    }

    @Override // S5.a
    public int d(int width, int height, BitmapFactory.Options options) {
        l.g(options, "options");
        Bitmap.Config config = options.outConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return Z5.c.i(width, height, config);
    }
}
