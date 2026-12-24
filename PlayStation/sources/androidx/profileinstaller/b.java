package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DeviceProfileWriter.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f20195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f20196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.c f20197c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f20199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f20200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20202h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c[] f20204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f20205k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20203i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f20198d = d();

    public b(AssetManager assetManager, Executor executor, f.c cVar, String str, String str2, String str3, File file) {
        this.f20195a = assetManager;
        this.f20196b = executor;
        this.f20197c = cVar;
        this.f20200f = str;
        this.f20201g = str2;
        this.f20202h = str3;
        this.f20199e = file;
    }

    private b b(c[] cVarArr, byte[] bArr) {
        try {
            InputStream inputStreamH = h(this.f20195a, this.f20202h);
            if (inputStreamH == null) {
                if (inputStreamH != null) {
                    inputStreamH.close();
                }
                return null;
            }
            try {
                this.f20204j = g.r(inputStreamH, g.p(inputStreamH, g.f20225b), bArr, cVarArr);
                inputStreamH.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamH.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            this.f20197c.b(9, e10);
        } catch (IOException e11) {
            this.f20197c.b(7, e11);
        } catch (IllegalStateException e12) {
            this.f20204j = null;
            this.f20197c.b(8, e12);
        }
    }

    private void c() {
        if (!this.f20203i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return i.f20237a;
        }
        switch (i10) {
            case 26:
                return i.f20240d;
            case 27:
                return i.f20239c;
            case 28:
            case 29:
            case 30:
                return i.f20238b;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return h(assetManager, this.f20201g);
        } catch (FileNotFoundException e10) {
            this.f20197c.b(6, e10);
            return null;
        } catch (IOException e11) {
            this.f20197c.b(7, e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i10, Object obj) {
        this.f20197c.b(i10, obj);
    }

    private InputStream h(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f20197c.a(5, null);
            }
            return null;
        }
    }

    private c[] j(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        c[] cVarArrX = g.x(inputStream, g.p(inputStream, g.f20224a), this.f20200f);
                        try {
                            return cVarArrX;
                        } catch (IOException e10) {
                            return cVarArrX;
                        }
                    } catch (IOException e11) {
                        this.f20197c.b(7, e11);
                        return null;
                    }
                } catch (IllegalStateException e12) {
                    this.f20197c.b(8, e12);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e13) {
                this.f20197c.b(7, e13);
                inputStream.close();
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f20197c.b(7, e14);
            }
        }
    }

    private static boolean k() {
        return Build.VERSION.SDK_INT >= 31;
    }

    private void l(final int i10, final Object obj) {
        this.f20196b.execute(new Runnable() { // from class: r2.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f45591q.g(i10, obj);
            }
        });
    }

    public boolean e() {
        if (this.f20198d == null) {
            l(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f20199e.exists()) {
            try {
                if (!this.f20199e.createNewFile()) {
                    l(4, null);
                    return false;
                }
            } catch (IOException unused) {
                l(4, null);
                return false;
            }
        } else if (!this.f20199e.canWrite()) {
            l(4, null);
            return false;
        }
        this.f20203i = true;
        return true;
    }

    public b i() {
        b bVarB;
        c();
        if (this.f20198d == null) {
            return this;
        }
        InputStream inputStreamF = f(this.f20195a);
        if (inputStreamF != null) {
            this.f20204j = j(inputStreamF);
        }
        c[] cVarArr = this.f20204j;
        return (cVarArr == null || !k() || (bVarB = b(cVarArr, this.f20198d)) == null) ? this : bVarB;
    }

    public b m() {
        c[] cVarArr = this.f20204j;
        byte[] bArr = this.f20198d;
        if (cVarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    g.F(byteArrayOutputStream, bArr);
                    if (!g.C(byteArrayOutputStream, bArr, cVarArr)) {
                        this.f20197c.b(5, null);
                        this.f20204j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f20205k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f20204j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f20197c.b(7, e10);
            } catch (IllegalStateException e11) {
                this.f20197c.b(8, e11);
            }
        }
        return this;
    }

    public boolean n() {
        byte[] bArr = this.f20205k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f20199e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                d.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                l(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.f20205k = null;
                                this.f20204j = null;
                                return true;
                            } catch (Throwable th) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (FileNotFoundException e10) {
                l(6, e10);
                this.f20205k = null;
                this.f20204j = null;
                return false;
            } catch (IOException e11) {
                l(7, e11);
                this.f20205k = null;
                this.f20204j = null;
                return false;
            }
        } catch (Throwable th9) {
            this.f20205k = null;
            this.f20204j = null;
            throw th9;
        }
    }
}
