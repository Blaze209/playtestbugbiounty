package Z2;

import V2.C;
import V2.D;
import V2.E;
import V2.r;
import X2.C1196e;
import X2.EnumC1197f;
import X2.t;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Metadata;
import p133i3.Options;
import p277rc.C3181o;
import ze.w;

/* JADX INFO: compiled from: ContentUriFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0014"}, d2 = {"LZ2/g;", "LZ2/j;", "LV2/C;", "data", "Li3/n;", "options", "<init>", "(LV2/C;Li3/n;)V", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "LZ2/i;", "a", "(Lwc/d;)Ljava/lang/Object;", "", "b", "(LV2/C;)Z", "c", "LV2/C;", "Li3/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: ContentUriFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LZ2/g$a;", "LZ2/j$a;", "LV2/C;", "<init>", "()V", "data", "", "c", "(LV2/C;)Z", "Li3/n;", "options", "LV2/r;", "imageLoader", "LZ2/j;", "b", "(LV2/C;Li3/n;LV2/r;)LZ2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<C> {
        private final boolean c(C data) {
            return kotlin.jvm.internal.l.c(data.getScheme(), "content");
        }

        @Override // Z2.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C data, Options options, r imageLoader) {
            if (c(data)) {
                return new g(data, options);
            }
            return null;
        }
    }

    public g(C c10, Options options) {
        this.data = c10;
        this.options = options;
    }

    private final Bundle d() {
        p148j3.a width = this.options.getSize().getWidth();
        p148j3.a.C0423a c0423a = width instanceof p148j3.a.C0423a ? (p148j3.a.C0423a) width : null;
        if (c0423a == null) {
            return null;
        }
        int px = c0423a.getPx();
        p148j3.a height = this.options.getSize().getHeight();
        p148j3.a.C0423a c0423a2 = height instanceof p148j3.a.C0423a ? (p148j3.a.C0423a) height : null;
        if (c0423a2 == null) {
            return null;
        }
        int px2 = c0423a2.getPx();
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(px, px2));
        return bundle;
    }

    @Override // Z2.j
    public Object a(p352wc.d<? super i> dVar) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        Uri uriA = E.a(this.data);
        ContentResolver contentResolver = this.options.getContext().getContentResolver();
        if (b(this.data)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriA, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uriA + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !c(this.data)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriA, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to open '" + uriA + "'.").toString());
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uriA, "image/*", d(), null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uriA + "'.").toString());
            }
        }
        return new SourceFetchResult(t.a(w.d(w.l(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), this.options.getFileSystem(), new C1196e(this.data, assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uriA), EnumC1197f.DISK);
    }

    public final boolean b(C data) {
        return kotlin.jvm.internal.l.c(data.getAuthority(), "com.android.contacts") && kotlin.jvm.internal.l.c(C3181o.t0(D.f(data)), "display_photo");
    }

    public final boolean c(C data) {
        List<String> listF;
        int size;
        return kotlin.jvm.internal.l.c(data.getAuthority(), "media") && (size = (listF = D.f(data)).size()) >= 3 && kotlin.jvm.internal.l.c(listF.get(size + (-3)), "audio") && kotlin.jvm.internal.l.c(listF.get(size + (-2)), "albums");
    }
}
