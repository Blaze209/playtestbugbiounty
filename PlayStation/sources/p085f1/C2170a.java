package p085f1;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: f1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AssetDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2170a extends AbstractC2171b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f32374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f32375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f32376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32378i;

    /* JADX INFO: renamed from: f1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetDataSource.java */
    public static final class C0394a extends l {
        public C0394a(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public C2170a(Context context) {
        super(false);
        this.f32374e = context.getAssets();
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) throws C0394a {
        try {
            Uri uri = oVar.f32408a;
            this.f32375f = uri;
            String strSubstring = (String) C1774a.f(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            q(oVar);
            InputStream inputStreamOpen = this.f32374e.open(strSubstring, 1);
            this.f32376g = inputStreamOpen;
            if (inputStreamOpen.skip(oVar.f32414g) < oVar.f32414g) {
                throw new C0394a(null, 2008);
            }
            long j10 = oVar.f32415h;
            if (j10 != -1) {
                this.f32377h = j10;
            } else {
                long jAvailable = this.f32376g.available();
                this.f32377h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f32377h = -1L;
                }
            }
            this.f32378i = true;
            r(oVar);
            return this.f32377h;
        } catch (C0394a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new C0394a(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        this.f32375f = null;
        try {
            try {
                InputStream inputStream = this.f32376g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f32376g = null;
                if (this.f32378i) {
                    this.f32378i = false;
                    p();
                }
            } catch (IOException e10) {
                throw new C0394a(e10, 2000);
            }
        } catch (Throwable th) {
            this.f32376g = null;
            if (this.f32378i) {
                this.f32378i = false;
                p();
            }
            throw th;
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f32375f;
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) throws C0394a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f32377h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new C0394a(e10, 2000);
            }
        }
        int i12 = ((InputStream) S.l(this.f32376g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f32377h;
        if (j11 != -1) {
            this.f32377h = j11 - ((long) i12);
        }
        o(i12);
        return i12;
    }
}
