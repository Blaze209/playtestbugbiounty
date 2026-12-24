package p085f1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: RawResourceDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC2171b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f32351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o f32352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f32353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InputStream f32354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32356j;

    /* JADX INFO: compiled from: RawResourceDataSource.java */
    public static class a extends l {
        @Deprecated
        public a(String str) {
            super(str, null, 2000);
        }

        public a(String str, Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public E(Context context) {
        super(false);
        this.f32351e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    private static AssetFileDescriptor s(Context context, o oVar) throws a {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = oVar.f32408a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new a("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = t(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new a("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String strSubstring = (String) C1774a.f(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new a("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = t(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new a("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new a("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e11) {
            throw new a(null, e11, 2005);
        }
    }

    private static int t(String str) throws a {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new a("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) throws a {
        this.f32352f = oVar;
        q(oVar);
        AssetFileDescriptor assetFileDescriptorS = s(this.f32351e, oVar);
        this.f32353g = assetFileDescriptorS;
        long length = assetFileDescriptorS.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f32353g.getFileDescriptor());
        this.f32354h = fileInputStream;
        if (length != -1) {
            try {
                if (oVar.f32414g > length) {
                    throw new a(null, null, 2008);
                }
            } catch (a e10) {
                throw e10;
            } catch (IOException e11) {
                throw new a(null, e11, 2000);
            }
        }
        long startOffset = this.f32353g.getStartOffset();
        long jSkip = fileInputStream.skip(oVar.f32414g + startOffset) - startOffset;
        if (jSkip != oVar.f32414g) {
            throw new a(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f32355i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f32355i = size;
                if (size < 0) {
                    throw new a(null, null, 2008);
                }
            }
        } else {
            long j10 = length - jSkip;
            this.f32355i = j10;
            if (j10 < 0) {
                throw new l(2008);
            }
        }
        long jMin = oVar.f32415h;
        if (jMin != -1) {
            long j11 = this.f32355i;
            if (j11 != -1) {
                jMin = Math.min(j11, jMin);
            }
            this.f32355i = jMin;
        }
        this.f32356j = true;
        r(oVar);
        long j12 = oVar.f32415h;
        return j12 != -1 ? j12 : this.f32355i;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p085f1.InterfaceC2176g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() {
        /*
            r5 = this;
            r0 = 0
            r5.f32352f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.InputStream r3 = r5.f32354h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.f32354h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f32353g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.f32353g = r0
            boolean r0 = r5.f32356j
            if (r0 == 0) goto L2b
            r5.f32356j = r2
            r5.p()
        L2b:
            return
        L2c:
            f1.E$a r4 = new f1.E$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f32353g = r0
            boolean r0 = r5.f32356j
            if (r0 == 0) goto L3d
            r5.f32356j = r2
            r5.p()
        L3d:
            throw r1
        L3e:
            f1.E$a r4 = new f1.E$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f32354h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f32353g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.f32353g = r0
            boolean r0 = r5.f32356j
            if (r0 == 0) goto L5d
            r5.f32356j = r2
            r5.p()
        L5d:
            throw r3
        L5e:
            f1.E$a r4 = new f1.E$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f32353g = r0
            boolean r0 = r5.f32356j
            if (r0 == 0) goto L6f
            r5.f32356j = r2
            r5.p()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p085f1.E.close():void");
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        o oVar = this.f32352f;
        if (oVar != null) {
            return oVar.f32408a;
        }
        return null;
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f32355i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new a(null, e10, 2000);
            }
        }
        int i12 = ((InputStream) S.l(this.f32354h)).read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f32355i == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.f32355i;
        if (j11 != -1) {
            this.f32355i = j11 - ((long) i12);
        }
        o(i12);
        return i12;
    }
}
