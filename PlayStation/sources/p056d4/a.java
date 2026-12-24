package p056d4;

import X3.i;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.h;
import com.bumptech.glide.load.data.m;
import java.io.InputStream;

/* JADX INFO: compiled from: AssetUriLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f30855c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f30856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0376a<Data> f30857b;

    /* JADX INFO: renamed from: d4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriLoader.java */
    public interface InterfaceC0376a<Data> {
        d<Data> c(AssetManager assetManager, String str);
    }

    public a(AssetManager assetManager, InterfaceC0376a<Data> interfaceC0376a) {
        this.f30856a = assetManager;
        this.f30857b = interfaceC0376a;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(Uri uri, int i10, int i11, i iVar) {
        return new n.a<>(new p269r4.d(uri), this.f30857b.c(this.f30856a, uri.toString().substring(f30855c)));
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class b implements o<Uri, ParcelFileDescriptor>, InterfaceC0376a<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f30858a;

        public b(AssetManager assetManager) {
            this.f30858a = assetManager;
        }

        @Override // p056d4.o
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new a(this.f30858a, this);
        }

        @Override // p056d4.a.InterfaceC0376a
        public d<ParcelFileDescriptor> c(AssetManager assetManager, String str) {
            return new h(assetManager, str);
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class c implements o<Uri, InputStream>, InterfaceC0376a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f30859a;

        public c(AssetManager assetManager) {
            this.f30859a = assetManager;
        }

        @Override // p056d4.o
        public n<Uri, InputStream> a(r rVar) {
            return new a(this.f30859a, this);
        }

        @Override // p056d4.a.InterfaceC0376a
        public d<InputStream> c(AssetManager assetManager, String str) {
            return new m(assetManager, str);
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
