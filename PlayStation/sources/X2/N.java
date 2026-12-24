package X2;

import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import p133i3.Options;
import ze.AbstractC3380l;

/* JADX INFO: compiled from: StaticImageDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LX2/s;", "Li3/n;", "options", "", "animated", "Landroid/graphics/ImageDecoder$Source;", "b", "(LX2/s;Li3/n;Z)Landroid/graphics/ImageDecoder$Source;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class N {
    public static final ImageDecoder.Source b(s sVar, Options options, boolean z10) {
        ze.C cJ1;
        if (sVar.getFileSystem() == AbstractC3380l.f50885b && (cJ1 = sVar.j1()) != null) {
            return ImageDecoder.createSource(cJ1.q());
        }
        s.a metadata = sVar.getMetadata();
        if (metadata instanceof C1192a) {
            return ImageDecoder.createSource(options.getContext().getAssets(), ((C1192a) metadata).getFilePath());
        }
        if ((metadata instanceof C1196e) && Build.VERSION.SDK_INT >= 29) {
            try {
                final AssetFileDescriptor assetFileDescriptor = ((C1196e) metadata).getAssetFileDescriptor();
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: X2.M
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return N.c(assetFileDescriptor);
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (metadata instanceof u) {
            u uVar = (u) metadata;
            if (kotlin.jvm.internal.l.c(uVar.getPackageName(), options.getContext().getPackageName())) {
                return ImageDecoder.createSource(options.getContext().getResources(), uVar.getResId());
            }
        }
        if (!(metadata instanceof C1195d)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z10 || ((C1195d) metadata).getByteBuffer().isDirect()) {
            return ImageDecoder.createSource(((C1195d) metadata).getByteBuffer());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AssetFileDescriptor c(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }
}
