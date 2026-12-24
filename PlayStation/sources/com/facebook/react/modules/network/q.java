package com.facebook.react.modules.network;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.zip.GZIPOutputStream;
import ke.C;
import ke.x;
import ze.C3376h;
import ze.InterfaceC3374f;
import ze.L;
import ze.w;

/* JADX INFO: compiled from: RequestBodyUtil.java */
/* JADX INFO: loaded from: classes2.dex */
class q {

    /* JADX INFO: compiled from: RequestBodyUtil.java */
    class a extends C {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f24918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InputStream f24919c;

        a(x xVar, InputStream inputStream) {
            this.f24918b = xVar;
            this.f24919c = inputStream;
        }

        @Override // ke.C
        public long a() {
            try {
                return this.f24919c.available();
            } catch (IOException unused) {
                return 0L;
            }
        }

        @Override // ke.C
        /* JADX INFO: renamed from: b */
        public x getF38200b() {
            return this.f24918b;
        }

        @Override // ke.C
        public void i(InterfaceC3374f interfaceC3374f) {
            L l10 = null;
            try {
                l10 = w.l(this.f24919c);
                interfaceC3374f.v1(l10);
            } finally {
                q.b(l10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(L l10) {
        try {
            l10.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static C c(x xVar, InputStream inputStream) {
        return new a(xVar, inputStream);
    }

    public static C d(x xVar, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            return C.e(xVar, byteArrayOutputStream.toByteArray());
        } catch (IOException unused) {
            return null;
        }
    }

    public static m e(C c10, l lVar) {
        return new m(c10, lVar);
    }

    private static InputStream f(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile("RequestBodyUtil", "temp", context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    if (readableByteChannelNewChannel != null) {
                        readableByteChannelNewChannel.close();
                    }
                    if (inputStreamOpenStream != null) {
                        inputStreamOpenStream.close();
                    }
                    fileOutputStream.close();
                    return fileInputStream;
                } catch (Throwable th) {
                    if (readableByteChannelNewChannel != null) {
                        try {
                            readableByteChannelNewChannel.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (inputStreamOpenStream != null) {
                    try {
                        inputStreamOpenStream.close();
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
    }

    public static C g(String str) {
        if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH")) {
            return C.d(null, C3376h.f50862x);
        }
        return null;
    }

    public static InputStream h(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri.getScheme().startsWith("http")) {
                return f(context, uri);
            }
            return str.startsWith("data:") ? new ByteArrayInputStream(Base64.decode(str.split(",")[1], 0)) : context.getContentResolver().openInputStream(uri);
        } catch (Exception e10) {
            M4.a.n("ReactNative", "Could not retrieve file for contentUri " + str, e10);
            return null;
        }
    }

    public static boolean i(String str) {
        return "gzip".equalsIgnoreCase(str);
    }
}
