package p056d4;

import X3.i;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.h;
import java.io.File;
import java.io.FileNotFoundException;
import p269r4.d;

/* JADX INFO: compiled from: MediaStoreFileLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements n<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30894a;

    public k(Context context) {
        this.f30894a = context;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<File> b(Uri uri, int i10, int i11, i iVar) {
        return new n.a<>(new d(uri), new b(this.f30894a, uri));
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Y3.b.b(uri);
    }

    /* JADX INFO: compiled from: MediaStoreFileLoader.java */
    public static final class a implements o<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f30895a;

        public a(Context context) {
            this.f30895a = context;
        }

        @Override // p056d4.o
        public n<Uri, File> a(r rVar) {
            return new k(this.f30895a);
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: MediaStoreFileLoader.java */
    private static class b implements com.bumptech.glide.load.data.d<File> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String[] f30896v = {"_data"};

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Context f30897q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Uri f30898u;

        b(Context context, Uri uri) {
            this.f30897q = context;
            this.f30898u = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public X3.a d() {
            return X3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(h hVar, com.bumptech.glide.load.data.d.a<? super File> aVar) {
            Cursor cursorQuery = this.f30897q.getContentResolver().query(this.f30898u, f30896v, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.f(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f30898u));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
