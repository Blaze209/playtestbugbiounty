package com.rnfs;

import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends AsyncTask<g, int[], h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f29912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f29913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AtomicBoolean f29914c = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Uploader.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                i iVar = i.this;
                iVar.g(iVar.f29912a, i.this.f29913b);
                i.this.f29912a.f29905g.a(i.this.f29913b);
            } catch (Exception e10) {
                i.this.f29913b.f29910c = e10;
                i.this.f29912a.f29905g.a(i.this.f29913b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x035e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0363  */
    /* JADX WARN: Code duplicated, block: B:110:0x0368  */
    /* JADX WARN: Code duplicated, block: B:112:0x036d  */
    public void g(g gVar, h hVar) throws Throwable {
        DataOutputStream dataOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedReader bufferedReader;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        String str;
        String str2;
        String[] strArr;
        String string;
        String string2;
        String strE;
        String str3;
        int i10;
        String str4 = "filename";
        String str5 = "name";
        StringBuilder sb2 = new StringBuilder();
        String str6 = "\r\n";
        sb2.append("\r\n");
        sb2.append("--");
        sb2.append("*****");
        sb2.append("--");
        sb2.append("\r\n");
        String string3 = sb2.toString();
        try {
            Object[] array = gVar.f29900b.toArray();
            boolean z10 = gVar.f29901c;
            HttpURLConnection httpURLConnection3 = (HttpURLConnection) gVar.f29899a.openConnection();
            try {
                httpURLConnection3.setDoOutput(true);
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = gVar.f29902d.keySetIterator();
                httpURLConnection3.setRequestMethod(gVar.f29904f);
                if (!z10) {
                    httpURLConnection3.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                }
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    httpURLConnection3.setRequestProperty(strNextKey, gVar.f29902d.getString(strNextKey));
                }
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = gVar.f29903e.keySetIterator();
                String str7 = "";
                while (true) {
                    httpURLConnection2 = httpURLConnection3;
                    if (!readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                        break;
                    }
                    try {
                        String strNextKey2 = readableMapKeySetIteratorKeySetIterator2.nextKey();
                        ReadableMapKeySetIterator readableMapKeySetIterator = readableMapKeySetIteratorKeySetIterator2;
                        String str8 = string3;
                        str7 = str7 + "--*****\r\nContent-Disposition: form-data; name=\"" + strNextKey2 + "\"\r\n\r\n" + gVar.f29903e.getString(strNextKey2) + "\r\n";
                        httpURLConnection3 = httpURLConnection2;
                        readableMapKeySetIteratorKeySetIterator2 = readableMapKeySetIterator;
                        string3 = str8;
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                    }
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    dataOutputStream = null;
                    bufferedInputStream = null;
                    bufferedReader = null;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
                String str9 = string3;
                try {
                    String[] strArr2 = new String[array.length];
                    Iterator<ReadableMap> it = gVar.f29900b.iterator();
                    String str10 = str7;
                    String str11 = "" + str7;
                    int i11 = 0;
                    long length = 0;
                    while (true) {
                        str = str11;
                        str2 = "filepath";
                        if (!it.hasNext()) {
                            break;
                        }
                        try {
                            Iterator<ReadableMap> it2 = it;
                            ReadableMap next = it.next();
                            try {
                                string = next.getString(str5);
                                string2 = next.getString(str4);
                                strArr = strArr2;
                                try {
                                    strE = next.getString("filetype");
                                } catch (NoSuchKeyException unused) {
                                    string = next.getString(str5);
                                    string2 = next.getString(str4);
                                    strE = e(next.getString("filepath"));
                                }
                            } catch (NoSuchKeyException unused2) {
                                strArr = strArr2;
                            }
                            String str12 = string;
                            String str13 = str4;
                            String str14 = string2;
                            String str15 = str5;
                            File file = new File(next.getString("filepath"));
                            int i12 = i11;
                            long length2 = file.length();
                            length += length2;
                            if (z10) {
                                str3 = str6;
                                i10 = i12;
                                str11 = str;
                            } else {
                                String str16 = "--*****" + str6 + "Content-Disposition: form-data; name=\"" + str12 + "\"; filename=\"" + str14 + "\"" + str6 + "Content-Type: " + strE + str6;
                                i10 = i12;
                                if (array.length - 1 == i10) {
                                    length += (long) str9.length();
                                }
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Content-length: ");
                                sb3.append(length2);
                                str3 = str6;
                                sb3.append(str3);
                                String string4 = sb3.toString();
                                strArr[i10] = str16 + string4 + str3;
                                str11 = str + str16 + string4 + str3;
                            }
                            str6 = str3;
                            i11 = i10 + 1;
                            str4 = str13;
                            it = it2;
                            str5 = str15;
                            strArr2 = strArr;
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = null;
                            bufferedInputStream = null;
                            bufferedReader = null;
                            httpURLConnection = httpURLConnection2;
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (dataOutputStream != null) {
                            dataOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                    String str17 = str6;
                    String[] strArr3 = strArr2;
                    g.a aVar = this.f29912a.f29907i;
                    if (aVar != null) {
                        aVar.a();
                    }
                    if (z10) {
                        httpURLConnection3 = httpURLConnection2;
                    } else {
                        long length3 = ((long) (str.length() + (array.length * 2))) + length;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("");
                        int i13 = (int) length3;
                        sb4.append(i13);
                        httpURLConnection3 = httpURLConnection2;
                        httpURLConnection3.setRequestProperty("Content-length", sb4.toString());
                        httpURLConnection3.setFixedLengthStreamingMode(i13);
                    }
                    httpURLConnection3.connect();
                    dataOutputStream = new DataOutputStream(httpURLConnection3.getOutputStream());
                    try {
                        WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(dataOutputStream);
                        if (!z10) {
                            dataOutputStream.writeBytes(str10);
                        }
                        Iterator<ReadableMap> it3 = gVar.f29900b.iterator();
                        int i14 = 0;
                        int i15 = 0;
                        while (it3.hasNext()) {
                            ReadableMap next2 = it3.next();
                            if (!z10) {
                                dataOutputStream.writeBytes(strArr3[i14]);
                            }
                            File file2 = new File(next2.getString(str2));
                            String str18 = str2;
                            Iterator<ReadableMap> it4 = it3;
                            long length4 = file2.length();
                            int i16 = i15;
                            long jCeil = (long) Math.ceil(length4 / 100.0f);
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            FileChannel channel = fileInputStream.getChannel();
                            long j10 = 0;
                            while (j10 < length4) {
                                long jTransferTo = channel.transferTo(j10, jCeil, writableByteChannelNewChannel);
                                j10 += jTransferTo;
                                WritableByteChannel writableByteChannel = writableByteChannelNewChannel;
                                g.c cVar = this.f29912a.f29906h;
                                long j11 = length4;
                                if (cVar != null) {
                                    int i17 = (int) (((long) i16) + jTransferTo);
                                    cVar.a((int) length, i17);
                                    i16 = i17;
                                }
                                writableByteChannelNewChannel = writableByteChannel;
                                length4 = j11;
                            }
                            WritableByteChannel writableByteChannel2 = writableByteChannelNewChannel;
                            if (!z10) {
                                dataOutputStream.writeBytes(str17);
                            }
                            i14++;
                            fileInputStream.close();
                            it3 = it4;
                            i15 = i16;
                            str2 = str18;
                            writableByteChannelNewChannel = writableByteChannel2;
                        }
                        if (!z10) {
                            dataOutputStream.writeBytes(str9);
                        }
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        bufferedInputStream = new BufferedInputStream(httpURLConnection3.getInputStream());
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream));
                            try {
                                WritableMap writableMapCreateMap = Arguments.createMap();
                                for (Map.Entry<String, List<String>> entry : httpURLConnection3.getHeaderFields().entrySet()) {
                                    writableMapCreateMap.putString(entry.getKey(), entry.getValue().get(0));
                                }
                                StringBuilder sb5 = new StringBuilder();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        String string5 = sb5.toString();
                                        int responseCode = httpURLConnection3.getResponseCode();
                                        h hVar2 = this.f29913b;
                                        hVar2.f29909b = writableMapCreateMap;
                                        hVar2.f29911d = string5;
                                        hVar2.f29908a = responseCode;
                                        httpURLConnection3.disconnect();
                                        dataOutputStream.close();
                                        bufferedInputStream.close();
                                        bufferedReader.close();
                                        return;
                                    }
                                    sb5.append(line);
                                    sb5.append("\n");
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                httpURLConnection = httpURLConnection3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            httpURLConnection = httpURLConnection3;
                            bufferedReader = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        httpURLConnection = httpURLConnection3;
                        bufferedInputStream = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection3 = httpURLConnection2;
                    httpURLConnection = httpURLConnection3;
                    dataOutputStream = null;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            dataOutputStream = null;
            bufferedInputStream = null;
            bufferedReader = null;
            httpURLConnection = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public h doInBackground(g... gVarArr) {
        this.f29912a = gVarArr[0];
        this.f29913b = new h();
        new Thread(new a()).start();
        return this.f29913b;
    }

    protected String e(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl.toLowerCase()) : null;
        return mimeTypeFromExtension == null ? "*/*" : mimeTypeFromExtension;
    }

    protected void f() {
        this.f29914c.set(true);
    }
}
