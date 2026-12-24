package com.google.firebase.messaging;

import M7.C0860j;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: compiled from: ImageDownload.java */
/* JADX INFO: loaded from: classes2.dex */
public class H implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final URL f28688q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile Future<?> f28689u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AbstractC3022l<Bitmap> f28690v;

    private H(URL url) {
        this.f28688q = url;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(C3023m c3023m) {
        try {
            c3023m.c(c());
        } catch (Exception e10) {
            c3023m.b(e10);
        }
    }

    private byte[] p() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f28688q.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrD = C2048b.d(C2048b.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrD.length + " bytes from " + this.f28688q);
            }
            if (bArrD.length <= 1048576) {
                return bArrD;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static H t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new H(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    public AbstractC3022l<Bitmap> A() {
        return (AbstractC3022l) C0860j.l(this.f28690v);
    }

    public void I(ExecutorService executorService) {
        final C3023m c3023m = new C3023m();
        this.f28689u = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.G
            @Override // java.lang.Runnable
            public final void run() {
                this.f28686q.D(c3023m);
            }
        });
        this.f28690v = c3023m.a();
    }

    public Bitmap c() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f28688q);
        }
        byte[] bArrP = p();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrP, 0, bArrP.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f28688q);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f28688q);
        }
        return bitmapDecodeByteArray;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f28689u.cancel(true);
    }
}
