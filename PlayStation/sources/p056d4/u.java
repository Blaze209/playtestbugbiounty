package p056d4;

import X3.i;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: compiled from: StringLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class u<Data> implements n<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<Uri, Data> f30937a;

    public u(n<Uri, Data> nVar) {
        this.f30937a = nVar;
    }

    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(String str, int i10, int i11, i iVar) {
        Uri uriE = e(str);
        if (uriE == null || !this.f30937a.a(uriE)) {
            return null;
        }
        return this.f30937a.b(uriE, i10, i11, iVar);
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(String str) {
        return true;
    }

    /* JADX INFO: compiled from: StringLoader.java */
    public static final class a implements o<String, AssetFileDescriptor> {
        @Override // p056d4.o
        public n<String, AssetFileDescriptor> a(r rVar) {
            return new u(rVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: StringLoader.java */
    public static class b implements o<String, ParcelFileDescriptor> {
        @Override // p056d4.o
        public n<String, ParcelFileDescriptor> a(r rVar) {
            return new u(rVar.d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: StringLoader.java */
    public static class c implements o<String, InputStream> {
        @Override // p056d4.o
        public n<String, InputStream> a(r rVar) {
            return new u(rVar.d(Uri.class, InputStream.class));
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
