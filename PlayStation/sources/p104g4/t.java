package p104g4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.k;
import java.io.InputStream;
import java.util.List;
import p284s4.j;

/* JADX INFO: compiled from: ImageReader.java */
/* JADX INFO: loaded from: classes.dex */
interface t {

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f33879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p007a4.b f33880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<ImageHeaderParser> f33881c;

        a(InputStream inputStream, List<ImageHeaderParser> list, p007a4.b bVar) {
            this.f33880b = (p007a4.b) j.d(bVar);
            this.f33881c = (List) j.d(list);
            this.f33879a = new k(inputStream, bVar);
        }

        @Override // p104g4.t
        public int a() {
            return com.bumptech.glide.load.a.b(this.f33881c, this.f33879a.a(), this.f33880b);
        }

        @Override // p104g4.t
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f33879a.a(), null, options);
        }

        @Override // p104g4.t
        public void c() {
            this.f33879a.c();
        }

        @Override // p104g4.t
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.e(this.f33881c, this.f33879a.a(), this.f33880b);
        }
    }

    int a();

    Bitmap b(BitmapFactory.Options options);

    void c();

    ImageHeaderParser.ImageType d();

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class b implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p007a4.b f33882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f33883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f33884c;

        b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, p007a4.b bVar) {
            this.f33882a = (p007a4.b) j.d(bVar);
            this.f33883b = (List) j.d(list);
            this.f33884c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // p104g4.t
        public int a() {
            return com.bumptech.glide.load.a.a(this.f33883b, this.f33884c, this.f33882a);
        }

        @Override // p104g4.t
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f33884c.a().getFileDescriptor(), null, options);
        }

        @Override // p104g4.t
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.d(this.f33883b, this.f33884c, this.f33882a);
        }

        @Override // p104g4.t
        public void c() {
        }
    }
}
