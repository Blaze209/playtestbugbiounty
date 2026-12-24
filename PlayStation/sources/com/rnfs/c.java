package com.rnfs;

import android.os.AsyncTask;
import android.util.Log;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Downloader.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends AsyncTask<com.rnfs.a, long[], b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.rnfs.a f29894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f29895b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f29896c;

    /* JADX INFO: compiled from: Downloader.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                c cVar = c.this;
                cVar.d(cVar.f29894a, c.this.f29896c);
                c.this.f29894a.f29888h.a(c.this.f29896c);
            } catch (Exception e10) {
                c cVar2 = c.this;
                cVar2.f29896c.f29893c = e10;
                cVar2.f29894a.f29888h.a(c.this.f29896c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:88:0x01de  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ed  */
    public void d(com.rnfs.a aVar, b bVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        b bVar2;
        int i10;
        int i11;
        com.rnfs.a aVar2 = aVar;
        FileOutputStream fileOutputStream = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) aVar2.f29881a.openConnection();
            try {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = aVar2.f29883c.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    httpURLConnection2.setRequestProperty(strNextKey, aVar2.f29883c.getString(strNextKey));
                }
                httpURLConnection2.setConnectTimeout(aVar2.f29887g);
                httpURLConnection2.setReadTimeout(aVar2.f29886f);
                httpURLConnection2.connect();
                int responseCode = httpURLConnection2.getResponseCode();
                long jE = e(httpURLConnection2);
                if (responseCode == 200 || !(responseCode == 301 || responseCode == 302 || responseCode == 307 || responseCode == 308)) {
                    if (responseCode >= 200 || responseCode >= 300) {
                        bVar2 = bVar;
                        httpURLConnection = httpURLConnection2;
                        i10 = responseCode;
                        bufferedInputStream = null;
                    } else {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                            HashMap map = new HashMap();
                            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                                String key = entry.getKey();
                                String str = entry.getValue().get(0);
                                if (key != null && str != null) {
                                    map.put(key, str);
                                }
                            }
                            com.rnfs.a.InterfaceC0361a interfaceC0361a = this.f29894a.f29889i;
                            if (interfaceC0361a != null) {
                                interfaceC0361a.a(responseCode, jE, map);
                            }
                            bufferedInputStream = new BufferedInputStream(httpURLConnection2.getInputStream(), 8192);
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(aVar2.f29882b);
                                try {
                                    byte[] bArr = new byte[8192];
                                    boolean z10 = this.f29894a.f29890j != null;
                                    long j10 = 0;
                                    long j11 = 0;
                                    double d10 = 0.0d;
                                    while (true) {
                                        int i12 = bufferedInputStream.read(bArr);
                                        if (i12 == -1) {
                                            httpURLConnection = httpURLConnection2;
                                            i10 = responseCode;
                                            fileOutputStream2.flush();
                                            bVar2 = bVar;
                                            bVar2.f29892b = j11;
                                            fileOutputStream = fileOutputStream2;
                                            break;
                                        }
                                        if (this.f29895b.get()) {
                                            throw new Exception("Download has been aborted");
                                        }
                                        httpURLConnection = httpURLConnection2;
                                        int i13 = responseCode;
                                        j11 += (long) i12;
                                        if (z10) {
                                            try {
                                                if (aVar2.f29884d > 0) {
                                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                                    if (jCurrentTimeMillis - j10 > aVar2.f29884d) {
                                                        publishProgress(new long[]{jE, j11});
                                                        j10 = jCurrentTimeMillis;
                                                    }
                                                    i11 = 0;
                                                } else {
                                                    if (aVar2.f29885e <= 0.0f) {
                                                        publishProgress(new long[]{jE, j11});
                                                    } else {
                                                        double dRound = Math.round((j11 * 100.0d) / jE);
                                                        if (dRound % ((double) aVar2.f29885e) == 0.0d && (dRound != d10 || j11 == jE)) {
                                                            Log.d("Downloader", "EMIT: " + String.valueOf(dRound) + ", TOTAL:" + String.valueOf(j11));
                                                            publishProgress(new long[]{jE, j11});
                                                            d10 = dRound;
                                                        }
                                                    }
                                                    i11 = 0;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } else {
                                            i11 = 0;
                                        }
                                        fileOutputStream2.write(bArr, i11, i12);
                                        aVar2 = aVar;
                                        httpURLConnection2 = httpURLConnection;
                                        responseCode = i13;
                                        fileOutputStream = fileOutputStream2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    httpURLConnection = httpURLConnection2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                httpURLConnection = httpURLConnection2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            httpURLConnection = httpURLConnection2;
                            bufferedInputStream = null;
                        }
                    }
                    try {
                        bVar2.f29891a = i10;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } else {
                    String headerField = httpURLConnection2.getHeaderField("Location");
                    httpURLConnection2.disconnect();
                    HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(headerField).openConnection();
                    try {
                        httpURLConnection3.setConnectTimeout(5000);
                        httpURLConnection3.connect();
                        int responseCode2 = httpURLConnection3.getResponseCode();
                        jE = e(httpURLConnection3);
                        responseCode = responseCode2;
                        httpURLConnection2 = httpURLConnection3;
                        if (responseCode >= 200) {
                            bVar2 = bVar;
                            httpURLConnection = httpURLConnection2;
                            i10 = responseCode;
                            bufferedInputStream = null;
                            bVar2.f29891a = i10;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            httpURLConnection.disconnect();
                            return;
                        }
                        bVar2 = bVar;
                        httpURLConnection = httpURLConnection2;
                        i10 = responseCode;
                        bufferedInputStream = null;
                        bVar2.f29891a = i10;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream = null;
                        httpURLConnection = httpURLConnection3;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedInputStream = null;
            }
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        throw th;
    }

    private long e(HttpURLConnection httpURLConnection) {
        return httpURLConnection.getContentLengthLong();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b doInBackground(com.rnfs.a... aVarArr) {
        this.f29894a = aVarArr[0];
        this.f29896c = new b();
        new Thread(new a()).start();
        return this.f29896c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(long[]... jArr) {
        super.onProgressUpdate(jArr);
        com.rnfs.a.b bVar = this.f29894a.f29890j;
        if (bVar != null) {
            long[] jArr2 = jArr[0];
            bVar.a(jArr2[0], jArr2[1]);
        }
    }

    protected void g() {
        this.f29895b.set(true);
    }
}
