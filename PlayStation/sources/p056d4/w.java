package p056d4;

import X3.i;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: UriLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f30941b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<Data> f30942a;

    /* JADX INFO: compiled from: UriLoader.java */
    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> c(Uri uri);
    }

    public w(c<Data> cVar) {
        this.f30942a = cVar;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(Uri uri, int i10, int i11, i iVar) {
        return new n.a<>(new p269r4.d(uri), this.f30942a.c(uri));
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return f30941b.contains(uri.getScheme());
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f30943a;

        public a(ContentResolver contentResolver) {
            this.f30943a = contentResolver;
        }

        @Override // p056d4.o
        public n<Uri, AssetFileDescriptor> a(r rVar) {
            return new w(this);
        }

        @Override // d4.w.c
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> c(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f30943a, uri);
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f30944a;

        public b(ContentResolver contentResolver) {
            this.f30944a = contentResolver;
        }

        @Override // p056d4.o
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new w(this);
        }

        @Override // d4.w.c
        public com.bumptech.glide.load.data.d<ParcelFileDescriptor> c(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f30944a, uri);
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f30945a;

        public d(ContentResolver contentResolver) {
            this.f30945a = contentResolver;
        }

        @Override // p056d4.o
        public n<Uri, InputStream> a(r rVar) {
            return new w(this);
        }

        @Override // d4.w.c
        public com.bumptech.glide.load.data.d<InputStream> c(Uri uri) {
            return new n(this.f30945a, uri);
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
