package com.RNFetchBlob;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import ke.B;
import ke.C;
import ke.D;
import ke.E;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import ke.k;
import ke.t;
import ke.v;
import ke.x;
import ke.z;

/* JADX INFO: compiled from: RNFetchBlobReq.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends BroadcastReceiver implements Runnable {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static HashMap<String, InterfaceC2912e> f22919M = new HashMap<>();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static HashMap<String, Long> f22920N = new HashMap<>();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    static HashMap<String, com.RNFetchBlob.f> f22921O = new HashMap<>();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static HashMap<String, com.RNFetchBlob.f> f22922P = new HashMap<>();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    static k f22923Q = new k();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    ReadableMap f22924A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    Callback f22925B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    long f22926C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    long f22927D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    com.RNFetchBlob.a f22928E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    e f22929F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    EnumC0286g f22930G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    WritableMap f22932I;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    z f22935L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    com.RNFetchBlob.b f22936q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f22937u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String f22938v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f22939w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f22940x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    String f22941y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ReadableArray f22942z;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    f f22931H = f.Auto;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f22933J = false;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    ArrayList<String> f22934K = new ArrayList<>();

    /* JADX INFO: compiled from: RNFetchBlobReq.java */
    class a implements v {
        a() {
        }

        @Override // ke.v
        public D a(v.a aVar) {
            g.this.f22934K.add(aVar.p().getUrl().getUrl());
            return aVar.a(aVar.p());
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobReq.java */
    class b implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ B f22944a;

        b(B b10) {
            this.f22944a = b10;
        }

        @Override // ke.v
        public D a(v.a aVar) {
            E aVar2;
            D dA = null;
            try {
                dA = aVar.a(this.f22944a);
                int i10 = d.f22948b[g.this.f22930G.ordinal()];
                if (i10 == 1 || i10 != 2) {
                    aVar2 = new p253q3.a(RNFetchBlob.RCTContext, g.this.f22937u, dA.getBody(), g.this.f22936q.f22897l.booleanValue());
                } else {
                    ReactApplicationContext reactApplicationContext = RNFetchBlob.RCTContext;
                    String str = g.this.f22937u;
                    E body = dA.getBody();
                    g gVar = g.this;
                    aVar2 = new p253q3.b(reactApplicationContext, str, body, gVar.f22941y, gVar.f22936q.f22895j.booleanValue());
                }
                return dA.m0().b(aVar2).c();
            } catch (SocketException unused) {
                g.this.f22933J = true;
                if (dA != null) {
                    dA.close();
                }
                return aVar.a(aVar.p());
            } catch (SocketTimeoutException unused2) {
                g.this.f22933J = true;
                if (dA != null) {
                    dA.close();
                }
                return aVar.a(aVar.p());
            } catch (Exception unused3) {
                if (dA != null) {
                    dA.close();
                }
                return aVar.a(aVar.p());
            }
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobReq.java */
    class c implements InterfaceC2913f {
        c() {
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e interfaceC2912e, D d10) {
            ReadableMap readableMap = g.this.f22936q.f22889d;
            if (readableMap != null) {
                String string = readableMap.hasKey("title") ? g.this.f22936q.f22889d.getString("title") : "";
                String string2 = readableMap.hasKey("description") ? readableMap.getString("description") : "";
                String string3 = readableMap.hasKey("mime") ? readableMap.getString("mime") : "text/plain";
                boolean z10 = readableMap.hasKey("mediaScannable") ? readableMap.getBoolean("mediaScannable") : false;
                boolean z11 = readableMap.hasKey("notification") ? readableMap.getBoolean("notification") : false;
                DownloadManager downloadManager = (DownloadManager) RNFetchBlob.RCTContext.getSystemService("download");
                g gVar = g.this;
                downloadManager.addCompletedDownload(string, string2, z10, string3, gVar.f22941y, gVar.f22926C, z11);
            }
            g.this.d(d10);
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e interfaceC2912e, IOException iOException) {
            g.c(g.this.f22937u);
            g gVar = g.this;
            if (gVar.f22932I == null) {
                gVar.f22932I = Arguments.createMap();
            }
            if (iOException.getClass().equals(SocketTimeoutException.class)) {
                g.this.f22932I.putBoolean("timeout", true);
                g.this.f22925B.invoke("The request timed out.", null, null);
            } else {
                g.this.f22925B.invoke(iOException.getLocalizedMessage(), null, null);
            }
            g.this.m();
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobReq.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f22948b;

        static {
            int[] iArr = new int[EnumC0286g.values().length];
            f22948b = iArr;
            try {
                iArr[EnumC0286g.KeepInMemory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22948b[EnumC0286g.FileStorage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[e.values().length];
            f22947a = iArr2;
            try {
                iArr2[e.SingleFile.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22947a[e.AsIs.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22947a[e.Form.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22947a[e.WithoutBody.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobReq.java */
    enum e {
        Form,
        SingleFile,
        AsIs,
        WithoutBody,
        Others
    }

    /* JADX INFO: compiled from: RNFetchBlobReq.java */
    enum f {
        Auto,
        UTF8,
        BASE64
    }

    /* JADX INFO: renamed from: com.RNFetchBlob.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNFetchBlobReq.java */
    enum EnumC0286g {
        KeepInMemory,
        FileStorage
    }

    public g(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, ReadableArray readableArray, z zVar, Callback callback) {
        this.f22938v = str2.toUpperCase();
        com.RNFetchBlob.b bVar = new com.RNFetchBlob.b(readableMap);
        this.f22936q = bVar;
        this.f22937u = str;
        this.f22939w = str3;
        this.f22924A = readableMap2;
        this.f22925B = callback;
        this.f22940x = str4;
        this.f22942z = readableArray;
        this.f22935L = zVar;
        if (bVar.f22886a.booleanValue() || this.f22936q.f22887b != null) {
            this.f22930G = EnumC0286g.FileStorage;
        } else {
            this.f22930G = EnumC0286g.KeepInMemory;
        }
        if (str4 != null) {
            this.f22929F = e.SingleFile;
        } else if (readableArray != null) {
            this.f22929F = e.Form;
        } else {
            this.f22929F = e.WithoutBody;
        }
    }

    public static void c(String str) {
        if (f22919M.containsKey(str)) {
            f22919M.get(str).cancel();
            f22919M.remove(str);
        }
        if (f22920N.containsKey(str)) {
            ((DownloadManager) RNFetchBlob.RCTContext.getApplicationContext().getSystemService("download")).remove(f22920N.get(str).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3 A[Catch: IOException -> 0x0126, TRY_LEAVE, TryCatch #3 {IOException -> 0x0126, blocks: (B:17:0x007e, B:19:0x0088, B:20:0x00a4, B:22:0x00ab, B:23:0x00b0, B:24:0x00c3, B:27:0x00db, B:29:0x00e9, B:31:0x0103, B:33:0x0109, B:34:0x0118), top: B:46:0x007e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00db A[Catch: IOException -> 0x0126, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x0126, blocks: (B:17:0x007e, B:19:0x0088, B:20:0x00a4, B:22:0x00ab, B:23:0x00b0, B:24:0x00c3, B:27:0x00db, B:29:0x00e9, B:31:0x0103, B:33:0x0109, B:34:0x0118), top: B:46:0x007e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void d(D d10) {
        byte[] bArrC;
        CharsetEncoder charsetEncoderNewEncoder;
        boolean zL = l(d10);
        e(k(d10, zL));
        int i10 = d.f22948b[this.f22930G.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                try {
                    this.f22925B.invoke(null, "utf8", new String(d10.getBody().c(), "UTF-8"));
                } catch (IOException unused) {
                    this.f22925B.invoke("RNFetchBlob failed to encode response data to UTF8 string.", null);
                }
            } else {
                E body = d10.getBody();
                try {
                    body.c();
                } catch (Exception unused2) {
                }
                p253q3.b bVar = (p253q3.b) body;
                if (bVar == null || bVar.S()) {
                    String strReplace = this.f22941y.replace("?append=true", "");
                    this.f22941y = strReplace;
                    this.f22925B.invoke(null, "path", strReplace);
                } else {
                    this.f22925B.invoke("Download interrupted.", null);
                }
            }
        } else if (zL) {
            try {
                if (this.f22936q.f22894i.booleanValue()) {
                    String strN = com.RNFetchBlob.d.n(this.f22937u);
                    InputStream inputStreamB = d10.getBody().b();
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(strN));
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i11 = inputStreamB.read(bArr);
                        if (i11 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i11);
                        }
                    }
                    inputStreamB.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    this.f22925B.invoke(null, "path", strN);
                } else {
                    bArrC = d10.getBody().c();
                    charsetEncoderNewEncoder = Charset.forName("UTF-8").newEncoder();
                    if (this.f22931H == f.BASE64) {
                        this.f22925B.invoke(null, "base64", Base64.encodeToString(bArrC, 2));
                        return;
                    }
                    try {
                        charsetEncoderNewEncoder.encode(ByteBuffer.wrap(bArrC).asCharBuffer());
                        this.f22925B.invoke(null, "utf8", new String(bArrC));
                    } catch (CharacterCodingException unused3) {
                        if (this.f22931H == f.UTF8) {
                            this.f22925B.invoke(null, "utf8", new String(bArrC));
                        } else {
                            this.f22925B.invoke(null, "base64", Base64.encodeToString(bArrC, 2));
                        }
                    }
                }
            } catch (IOException unused4) {
                this.f22925B.invoke("RNFetchBlob failed to encode response data to BASE64 string.", null);
            }
        } else {
            bArrC = d10.getBody().c();
            charsetEncoderNewEncoder = Charset.forName("UTF-8").newEncoder();
            if (this.f22931H == f.BASE64) {
                this.f22925B.invoke(null, "base64", Base64.encodeToString(bArrC, 2));
                return;
            } else {
                charsetEncoderNewEncoder.encode(ByteBuffer.wrap(bArrC).asCharBuffer());
                this.f22925B.invoke(null, "utf8", new String(bArrC));
            }
        }
        d10.getBody().close();
        m();
    }

    private void e(WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) RNFetchBlob.RCTContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobState", writableMap);
    }

    private String g(HashMap<String, String> map, String str) {
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = map.get(str.toLowerCase());
        return str3 == null ? "" : str3;
    }

    private String h(t tVar, String str) {
        String strB = tVar.b(str);
        if (strB != null) {
            return strB;
        }
        return tVar.b(str.toLowerCase()) == null ? "" : tVar.b(str.toLowerCase());
    }

    public static com.RNFetchBlob.f i(String str) {
        if (f22921O.containsKey(str)) {
            return f22921O.get(str);
        }
        return null;
    }

    public static com.RNFetchBlob.f j(String str) {
        if (f22922P.containsKey(str)) {
            return f22922P.get(str);
        }
        return null;
    }

    private WritableMap k(D d10, boolean z10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("status", d10.getCode());
        writableMapCreateMap.putString("state", "2");
        writableMapCreateMap.putString("taskId", this.f22937u);
        writableMapCreateMap.putBoolean("timeout", this.f22933J);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        for (int i10 = 0; i10 < d10.getHeaders().size(); i10++) {
            writableMapCreateMap2.putString(d10.getHeaders().c(i10), d10.getHeaders().q(i10));
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<String> it = this.f22934K.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(it.next());
        }
        writableMapCreateMap.putArray("redirects", writableArrayCreateArray);
        writableMapCreateMap.putMap("headers", writableMapCreateMap2);
        t headers = d10.getHeaders();
        if (z10) {
            writableMapCreateMap.putString("respType", "blob");
        } else if (h(headers, "content-type").equalsIgnoreCase("text/")) {
            writableMapCreateMap.putString("respType", "text");
        } else if (h(headers, "content-type").contains("application/json")) {
            writableMapCreateMap.putString("respType", "json");
        } else {
            writableMapCreateMap.putString("respType", "");
        }
        return writableMapCreateMap;
    }

    private boolean l(D d10) {
        boolean z10;
        String strH = h(d10.getHeaders(), "Content-Type");
        boolean zEqualsIgnoreCase = strH.equalsIgnoreCase("text/");
        boolean zEqualsIgnoreCase2 = strH.equalsIgnoreCase("application/json");
        if (this.f22936q.f22899n == null) {
            z10 = false;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f22936q.f22899n.size()) {
                z10 = false;
                break;
            }
            if (strH.toLowerCase().contains(this.f22936q.f22899n.getString(i10).toLowerCase())) {
                z10 = true;
                break;
            }
            i10++;
        }
        return (zEqualsIgnoreCase2 && zEqualsIgnoreCase) || z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (f22919M.containsKey(this.f22937u)) {
            f22919M.remove(this.f22937u);
        }
        if (f22920N.containsKey(this.f22937u)) {
            f22920N.remove(this.f22937u);
        }
        if (f22922P.containsKey(this.f22937u)) {
            f22922P.remove(this.f22937u);
        }
        if (f22921O.containsKey(this.f22937u)) {
            f22921O.remove(this.f22937u);
        }
        com.RNFetchBlob.a aVar = this.f22928E;
        if (aVar != null) {
            aVar.k();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f0  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String string;
        Cursor cursorQuery;
        if ("android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
            Context applicationContext = RNFetchBlob.RCTContext.getApplicationContext();
            if (intent.getExtras().getLong("extra_download_id") == this.f22927D) {
                m();
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(this.f22927D);
                DownloadManager downloadManager = (DownloadManager) applicationContext.getSystemService("download");
                downloadManager.query(query);
                Cursor cursorQuery2 = downloadManager.query(query);
                if (cursorQuery2 == null) {
                    this.f22925B.invoke("Download manager failed to download from  " + this.f22939w + ". Query was unsuccessful ", null, null);
                    return;
                }
                try {
                    if (cursorQuery2.moveToFirst()) {
                        int i10 = cursorQuery2.getInt(cursorQuery2.getColumnIndex("status"));
                        if (i10 == 16) {
                            this.f22925B.invoke("Download manager failed to download from  " + this.f22939w + ". Status Code = " + i10, null, null);
                            cursorQuery2.close();
                            return;
                        }
                        String string2 = cursorQuery2.getString(cursorQuery2.getColumnIndex("local_uri"));
                        if (string2 == null || !this.f22936q.f22889d.hasKey("mime") || !this.f22936q.f22889d.getString("mime").contains("image") || (cursorQuery = applicationContext.getContentResolver().query(Uri.parse(string2), new String[]{"_data"}, null, null, null)) == null) {
                            string = null;
                        } else {
                            cursorQuery.moveToFirst();
                            string = cursorQuery.getString(0);
                            cursorQuery.close();
                        }
                    } else {
                        string = null;
                    }
                    cursorQuery2.close();
                    if (!this.f22936q.f22889d.hasKey("path")) {
                        if (string == null) {
                            this.f22925B.invoke("Download manager could not resolve downloaded file path.", "path", null);
                            return;
                        } else {
                            this.f22925B.invoke(null, "path", string);
                            return;
                        }
                    }
                    try {
                        String string3 = this.f22936q.f22889d.getString("path");
                        if (!new File(string3).exists()) {
                            throw new Exception("Download manager download failed, the file does not downloaded to destination.");
                        }
                        this.f22925B.invoke(null, "path", string3);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        this.f22925B.invoke(e10.getLocalizedMessage(), null);
                    }
                } catch (Throwable th) {
                    cursorQuery2.close();
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        ReadableMap readableMap = this.f22936q.f22889d;
        if (readableMap != null && readableMap.hasKey("useDownloadManager") && this.f22936q.f22889d.getBoolean("useDownloadManager")) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(this.f22939w));
            if (this.f22936q.f22889d.hasKey("notification") && this.f22936q.f22889d.getBoolean("notification")) {
                request.setNotificationVisibility(1);
            } else {
                request.setNotificationVisibility(2);
            }
            if (this.f22936q.f22889d.hasKey("title")) {
                request.setTitle(this.f22936q.f22889d.getString("title"));
            }
            if (this.f22936q.f22889d.hasKey("description")) {
                request.setDescription(this.f22936q.f22889d.getString("description"));
            }
            if (this.f22936q.f22889d.hasKey("path")) {
                request.setDestinationUri(Uri.parse("file://" + this.f22936q.f22889d.getString("path")));
            }
            if (this.f22936q.f22889d.hasKey("mime")) {
                request.setMimeType(this.f22936q.f22889d.getString("mime"));
            }
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = this.f22924A.keySetIterator();
            if (this.f22936q.f22889d.hasKey("mediaScannable") && this.f22936q.f22889d.hasKey("mediaScannable")) {
                request.allowScanningByMediaScanner();
            }
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                request.addRequestHeader(strNextKey, this.f22924A.getString(strNextKey));
            }
            Context applicationContext = RNFetchBlob.RCTContext.getApplicationContext();
            long jEnqueue = ((DownloadManager) applicationContext.getSystemService("download")).enqueue(request);
            this.f22927D = jEnqueue;
            f22920N.put(this.f22937u, Long.valueOf(jEnqueue));
            if (Build.VERSION.SDK_INT < 34 || applicationContext.getApplicationInfo().targetSdkVersion < 34) {
                applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
                return;
            } else {
                applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
                return;
            }
        }
        String strB = this.f22937u;
        if (this.f22936q.f22888c.isEmpty()) {
            str = "";
        } else {
            str = "." + this.f22936q.f22888c;
        }
        String str2 = this.f22936q.f22892g;
        if (str2 != null) {
            strB = h.b(str2);
            if (strB == null) {
                strB = this.f22937u;
            }
            File file = new File(com.RNFetchBlob.d.n(strB) + str);
            if (file.exists()) {
                this.f22925B.invoke(null, "path", file.getAbsolutePath());
                return;
            }
        }
        com.RNFetchBlob.b bVar = this.f22936q;
        String str3 = bVar.f22887b;
        if (str3 != null) {
            this.f22941y = str3;
        } else if (bVar.f22886a.booleanValue()) {
            this.f22941y = com.RNFetchBlob.d.n(strB) + str;
        }
        try {
            z.a aVarC = this.f22936q.f22890e.booleanValue() ? h.c(this.f22935L) : this.f22935L.C();
            if (this.f22936q.f22891f.booleanValue()) {
                ConnectivityManager connectivityManager = (ConnectivityManager) RNFetchBlob.RCTContext.getSystemService("connectivity");
                Network[] allNetworks = connectivityManager.getAllNetworks();
                int length = allNetworks.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        this.f22925B.invoke("No available WiFi connections.", null, null);
                        m();
                        return;
                    }
                    Network network = allNetworks[i10];
                    NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkInfo != null && networkInfo.isConnected() && networkCapabilities.hasTransport(1)) {
                        aVarC.R(Proxy.NO_PROXY);
                        aVarC.U(network.getSocketFactory());
                        break;
                    }
                    i10++;
                }
            }
            B.a aVar = new B.a();
            try {
                aVar.m(new URL(this.f22939w));
            } catch (MalformedURLException e10) {
                e10.printStackTrace();
            }
            HashMap<String, String> map = new HashMap<>();
            ReadableMap readableMap2 = this.f22924A;
            if (readableMap2 != null) {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = readableMap2.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                    String strNextKey2 = readableMapKeySetIteratorKeySetIterator2.nextKey();
                    String string = this.f22924A.getString(strNextKey2);
                    if (!strNextKey2.equalsIgnoreCase("RNFB-Response")) {
                        aVar.e(strNextKey2.toLowerCase(), string);
                        map.put(strNextKey2.toLowerCase(), string);
                    } else if (string.equalsIgnoreCase("base64")) {
                        this.f22931H = f.BASE64;
                    } else if (string.equalsIgnoreCase("utf8")) {
                        this.f22931H = f.UTF8;
                    }
                }
            }
            if (this.f22938v.equalsIgnoreCase("post") || this.f22938v.equalsIgnoreCase("put") || this.f22938v.equalsIgnoreCase("patch")) {
                String lowerCase = g(map, "Content-Type").toLowerCase();
                if (this.f22942z != null) {
                    this.f22929F = e.Form;
                } else if (lowerCase.isEmpty()) {
                    if (!lowerCase.equalsIgnoreCase("")) {
                        aVar.e("Content-Type", "application/octet-stream");
                    }
                    this.f22929F = e.SingleFile;
                }
                String str4 = this.f22940x;
                if (str4 != null) {
                    if (str4.startsWith("RNFetchBlob-file://") || this.f22940x.startsWith("RNFetchBlob-content://")) {
                        this.f22929F = e.SingleFile;
                    } else if (lowerCase.toLowerCase().contains(";base64") || lowerCase.toLowerCase().startsWith("application/octet")) {
                        String strReplace = lowerCase.replace(";base64", "").replace(";BASE64", "");
                        if (map.containsKey("content-type")) {
                            map.put("content-type", strReplace);
                        }
                        if (map.containsKey("Content-Type")) {
                            map.put("Content-Type", strReplace);
                        }
                        this.f22929F = e.SingleFile;
                    } else {
                        this.f22929F = e.AsIs;
                    }
                }
            } else {
                this.f22929F = e.WithoutBody;
            }
            boolean zEqualsIgnoreCase = g(map, "Transfer-Encoding").equalsIgnoreCase("chunked");
            int i11 = d.f22947a[this.f22929F.ordinal()];
            if (i11 == 1) {
                com.RNFetchBlob.a aVarT = new com.RNFetchBlob.a(this.f22937u).j(zEqualsIgnoreCase).u(this.f22929F).s(this.f22940x).t(x.f(g(map, "content-type")));
                this.f22928E = aVarT;
                aVar.g(this.f22938v, aVarT);
            } else if (i11 == 2) {
                com.RNFetchBlob.a aVarT2 = new com.RNFetchBlob.a(this.f22937u).j(zEqualsIgnoreCase).u(this.f22929F).s(this.f22940x).t(x.f(g(map, "content-type")));
                this.f22928E = aVarT2;
                aVar.g(this.f22938v, aVarT2);
            } else if (i11 == 3) {
                String str5 = "RNFetchBlob-" + this.f22937u;
                com.RNFetchBlob.a aVarT3 = new com.RNFetchBlob.a(this.f22937u).j(zEqualsIgnoreCase).u(this.f22929F).r(this.f22942z).t(x.f("multipart/form-data; boundary=" + str5));
                this.f22928E = aVarT3;
                aVar.g(this.f22938v, aVarT3);
            } else if (i11 == 4) {
                if (this.f22938v.equalsIgnoreCase("post") || this.f22938v.equalsIgnoreCase("put") || this.f22938v.equalsIgnoreCase("patch")) {
                    aVar.g(this.f22938v, C.e(null, new byte[0]));
                } else {
                    aVar.g(this.f22938v, null);
                }
            }
            B b10 = aVar.b();
            aVarC.b(new a());
            aVarC.a(new b(b10));
            long j10 = this.f22936q.f22896k;
            if (j10 >= 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                aVarC.f(j10, timeUnit);
                aVarC.S(this.f22936q.f22896k, timeUnit);
            }
            aVarC.g(f22923Q);
            aVarC.T(false);
            aVarC.j(this.f22936q.f22898m.booleanValue());
            aVarC.k(this.f22936q.f22898m.booleanValue());
            aVarC.T(true);
            InterfaceC2912e interfaceC2912eA = f(aVarC).c().a(b10);
            f22919M.put(this.f22937u, interfaceC2912eA);
            interfaceC2912eA.D(new c());
        } catch (Exception e11) {
            e11.printStackTrace();
            m();
            this.f22925B.invoke("RNFetchBlob request error: " + e11.getMessage() + e11.getCause());
        }
    }

    public static z.a f(z.a aVar) {
        return aVar;
    }
}
