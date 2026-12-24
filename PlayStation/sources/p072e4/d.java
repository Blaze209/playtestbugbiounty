package p072e4;

import X3.i;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p056d4.n;
import p056d4.o;
import p056d4.r;

/* JADX INFO: compiled from: QMediaStoreUriLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<DataT> implements n<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<File, DataT> f31975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<Uri, DataT> f31976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<DataT> f31977d;

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: e4.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static final class C0389d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final String[] f31980D = {"_data"};

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final Class<DataT> f31981A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private volatile boolean f31982B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d<DataT> f31983C;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Context f31984q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final n<File, DataT> f31985u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final n<Uri, DataT> f31986v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Uri f31987w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f31988x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final int f31989y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final i f31990z;

        C0389d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i10, int i11, i iVar, Class<DataT> cls) {
            this.f31984q = context.getApplicationContext();
            this.f31985u = nVar;
            this.f31986v = nVar2;
            this.f31987w = uri;
            this.f31988x = i10;
            this.f31989y = i11;
            this.f31990z = iVar;
            this.f31981A = cls;
        }

        private n.a<DataT> c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f31985u.b(h(this.f31987w), this.f31988x, this.f31989y, this.f31990z);
            }
            return this.f31986v.b(g() ? MediaStore.setRequireOriginal(this.f31987w) : this.f31987w, this.f31988x, this.f31989y, this.f31990z);
        }

        private com.bumptech.glide.load.data.d<DataT> f() {
            n.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.f30907c;
            }
            return null;
        }

        private boolean g() {
            return this.f31984q.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f31984q.getContentResolver().query(uri, f31980D, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<DataT> a() {
            return this.f31981A;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f31983C;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f31982B = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f31983C;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public X3.a d() {
            return X3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(h hVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarF = f();
                if (dVarF == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f31987w));
                    return;
                }
                this.f31983C = dVarF;
                if (this.f31982B) {
                    cancel();
                } else {
                    dVarF.e(hVar, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f31974a = context.getApplicationContext();
        this.f31975b = nVar;
        this.f31976c = nVar2;
        this.f31977d = cls;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<DataT> b(Uri uri, int i10, int i11, i iVar) {
        return new n.a<>(new p269r4.d(uri), new C0389d(this.f31974a, this.f31975b, this.f31976c, uri, i10, i11, iVar, this.f31977d));
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && Y3.b.b(uri);
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static abstract class a<DataT> implements o<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f31978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f31979b;

        a(Context context, Class<DataT> cls) {
            this.f31978a = context;
            this.f31979b = cls;
        }

        @Override // p056d4.o
        public final n<Uri, DataT> a(r rVar) {
            return new d(this.f31978a, rVar.d(File.class, this.f31979b), rVar.d(Uri.class, this.f31979b), this.f31979b);
        }

        @Override // p056d4.o
        public final void b() {
        }
    }
}
