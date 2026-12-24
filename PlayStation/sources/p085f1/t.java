package p085f1;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: FileDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class t extends AbstractC2171b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f32469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f32470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f32471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f32472h;

    /* JADX INFO: compiled from: FileDataSource.java */
    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    /* JADX INFO: compiled from: FileDataSource.java */
    public static final class b implements InterfaceC2176g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private H f32473a;

        @Override // p085f1.InterfaceC2176g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t a() {
            t tVar = new t();
            H h10 = this.f32473a;
            if (h10 != null) {
                tVar.k(h10);
            }
            return tVar;
        }
    }

    /* JADX INFO: compiled from: FileDataSource.java */
    public static class c extends l {
        public c(Throwable th, int i10) {
            super(th, i10);
        }

        public c(String str, Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public t() {
        super(false);
    }

    private static RandomAccessFile s(Uri uri) throws c {
        try {
            return new RandomAccessFile((String) C1774a.f(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new c(e10, (S.f22447a < 21 || !a.b(e10.getCause())) ? 2005 : 2006);
            }
            throw new c(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new c(e11, 2006);
        } catch (RuntimeException e12) {
            throw new c(e12, 2000);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) throws c {
        Uri uri = oVar.f32408a;
        this.f32470f = uri;
        q(oVar);
        RandomAccessFile randomAccessFileS = s(uri);
        this.f32469e = randomAccessFileS;
        try {
            randomAccessFileS.seek(oVar.f32414g);
            long length = oVar.f32415h;
            if (length == -1) {
                length = this.f32469e.length() - oVar.f32414g;
            }
            this.f32471g = length;
            if (length < 0) {
                throw new c(null, null, 2008);
            }
            this.f32472h = true;
            r(oVar);
            return this.f32471g;
        } catch (IOException e10) {
            throw new c(e10, 2000);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        this.f32470f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f32469e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f32469e = null;
                if (this.f32472h) {
                    this.f32472h = false;
                    p();
                }
            } catch (IOException e10) {
                throw new c(e10, 2000);
            }
        } catch (Throwable th) {
            this.f32469e = null;
            if (this.f32472h) {
                this.f32472h = false;
                p();
            }
            throw th;
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f32470f;
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) throws c {
        if (i11 == 0) {
            return 0;
        }
        if (this.f32471g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) S.l(this.f32469e)).read(bArr, i10, (int) Math.min(this.f32471g, i11));
            if (i12 > 0) {
                this.f32471g -= (long) i12;
                o(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new c(e10, 2000);
        }
    }
}
