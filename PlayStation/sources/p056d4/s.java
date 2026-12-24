package p056d4;

import X3.i;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<Uri, Data> f30930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f30931b;

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f30931b = resources;
        this.f30930a = nVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f30931b.getResourcePackageName(num.intValue()) + '/' + this.f30931b.getResourceTypeName(num.intValue()) + '/' + this.f30931b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(Integer num, int i10, int i11, i iVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f30930a.b(uriD, i10, i11, iVar);
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f30932a;

        public a(Resources resources) {
            this.f30932a = resources;
        }

        @Override // p056d4.o
        public n<Integer, AssetFileDescriptor> a(r rVar) {
            return new s(this.f30932a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f30933a;

        public b(Resources resources) {
            this.f30933a = resources;
        }

        @Override // p056d4.o
        public n<Integer, ParcelFileDescriptor> a(r rVar) {
            return new s(this.f30933a, rVar.d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class c implements o<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f30934a;

        public c(Resources resources) {
            this.f30934a = resources;
        }

        @Override // p056d4.o
        public n<Integer, InputStream> a(r rVar) {
            return new s(this.f30934a, rVar.d(Uri.class, InputStream.class));
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class d implements o<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f30935a;

        public d(Resources resources) {
            this.f30935a = resources;
        }

        @Override // p056d4.o
        public n<Integer, Uri> a(r rVar) {
            return new s(this.f30935a, v.c());
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
