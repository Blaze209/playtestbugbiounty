package com.RNFetchBlob;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Intent;
import android.util.SparseArray;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.io.File;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ke.w;
import ke.z;

/* JADX INFO: loaded from: classes.dex */
public class RNFetchBlob extends ReactContextBaseJavaModule {
    private static boolean ActionViewVisible;
    static ReactApplicationContext RCTContext;
    static LinkedBlockingQueue<Runnable> fsTaskQueue;
    private static ThreadPoolExecutor fsThreadPool;
    private static SparseArray<Promise> promiseTable;
    private static LinkedBlockingQueue<Runnable> taskQueue = new LinkedBlockingQueue<>();
    private static ThreadPoolExecutor threadPool;
    private final z mClient;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22822q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f22823u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Promise f22824v;

        a(String str, String str2, Promise promise) {
            this.f22822q = str;
            this.f22823u = str2;
            this.f22824v = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.o(this.f22822q, this.f22823u, this.f22824v);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f22826q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f22827u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f22828v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f22829w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f22830x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f22831y;

        b(ReactApplicationContext reactApplicationContext, String str, String str2, int i10, int i11, String str3) {
            this.f22826q = reactApplicationContext;
            this.f22827u = str;
            this.f22828v = str2;
            this.f22829w = i10;
            this.f22830x = i11;
            this.f22831y = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            new com.RNFetchBlob.d(this.f22826q).y(this.f22827u, this.f22828v, this.f22829w, this.f22830x, this.f22831y);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Callback f22833q;

        c(Callback callback) {
            this.f22833q = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.f(this.f22833q);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22836q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f22837u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f22838v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Promise f22839w;

        e(String str, String str2, String str3, Promise promise) {
            this.f22836q = str;
            this.f22837u = str2;
            this.f22838v = str3;
            this.f22839w = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.c(this.f22836q, this.f22837u, this.f22838v, this.f22839w);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22841q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ReadableArray f22842u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Promise f22843v;

        f(String str, ReadableArray readableArray, Promise promise) {
            this.f22841q = str;
            this.f22842u = readableArray;
            this.f22843v = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.d(this.f22841q, this.f22842u, this.f22843v);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22847q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f22848u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Callback f22849v;

        h(String str, String str2, Callback callback) {
            this.f22847q = str;
            this.f22848u = str2;
            this.f22849v = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.b(this.f22847q, this.f22848u, this.f22849v);
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22851q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f22852u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Promise f22853v;

        i(String str, String str2, Promise promise) {
            this.f22851q = str;
            this.f22852u = str2;
            this.f22853v = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.x(this.f22851q, this.f22852u, this.f22853v);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22855q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ReadableArray f22856u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f22857v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Promise f22858w;

        j(String str, ReadableArray readableArray, boolean z10, Promise promise) {
            this.f22855q = str;
            this.f22856u = readableArray;
            this.f22857v = z10;
            this.f22858w = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.I(this.f22855q, this.f22856u, this.f22857v, this.f22858w);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f22860q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f22861u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f22862v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f22863w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Promise f22864x;

        k(String str, String str2, String str3, boolean z10, Promise promise) {
            this.f22860q = str;
            this.f22861u = str2;
            this.f22862v = str3;
            this.f22863w = z10;
            this.f22864x = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.RNFetchBlob.d.J(this.f22860q, this.f22861u, this.f22862v, this.f22863w, this.f22864x);
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReadableArray f22866q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f22867u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Callback f22868v;

        l(ReadableArray readableArray, ReactApplicationContext reactApplicationContext, Callback callback) {
            this.f22866q = readableArray;
            this.f22867u = reactApplicationContext;
            this.f22868v = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f22866q.size();
            String[] strArr = new String[size];
            String[] strArr2 = new String[size];
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = this.f22866q.getMap(i10);
                if (map.hasKey("path")) {
                    strArr[i10] = map.getString("path");
                    if (map.hasKey("mime")) {
                        strArr2[i10] = map.getString("mime");
                    } else {
                        strArr2[i10] = null;
                    }
                }
            }
            new com.RNFetchBlob.d(this.f22867u).A(strArr, strArr2, this.f22868v);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        threadPool = new ThreadPoolExecutor(5, 10, 5000L, timeUnit, taskQueue);
        fsTaskQueue = new LinkedBlockingQueue<>();
        fsThreadPool = new ThreadPoolExecutor(2, 10, 5000L, timeUnit, taskQueue);
        ActionViewVisible = false;
        promiseTable = new SparseArray<>();
    }

    public RNFetchBlob(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        z zVarF = com.facebook.react.modules.network.j.f();
        this.mClient = zVarF;
        ((com.facebook.react.modules.network.a) zVarF.getCookieJar()).c(new w(new com.facebook.react.modules.network.e(reactApplicationContext)));
        RCTContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(new d());
    }

    @ReactMethod
    public void actionViewIntent(String str, String str2, Promise promise) {
        try {
            Intent dataAndType = new Intent("android.intent.action.VIEW").setDataAndType(androidx.core.content.c.h(getCurrentActivity(), getReactApplicationContext().getPackageName() + ".provider", new File(str)), str2);
            dataAndType.setFlags(1);
            dataAndType.addFlags(268435456);
            if (dataAndType.resolveActivity(getCurrentActivity().getPackageManager()) != null) {
                getReactApplicationContext().startActivity(dataAndType);
            }
            ActionViewVisible = true;
            RCTContext.addLifecycleEventListener(new g(promise));
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    @ReactMethod
    public void addCompleteDownload(ReadableMap readableMap, Promise promise) {
        DownloadManager downloadManager = (DownloadManager) RCTContext.getSystemService("download");
        if (readableMap == null || !readableMap.hasKey("path")) {
            promise.reject("EINVAL", "RNFetchblob.addCompleteDownload config or path missing.");
            return;
        }
        String strW = com.RNFetchBlob.d.w(readableMap.getString("path"));
        if (strW == null) {
            promise.reject("EINVAL", "RNFetchblob.addCompleteDownload can not resolve URI:" + readableMap.getString("path"));
            return;
        }
        try {
            downloadManager.addCompletedDownload(readableMap.hasKey("title") ? readableMap.getString("title") : "", readableMap.hasKey("description") ? readableMap.getString("description") : "", true, readableMap.hasKey("mime") ? readableMap.getString("mime") : null, strW, Long.valueOf(com.RNFetchBlob.d.D(strW).getString("size")).longValue(), readableMap.hasKey("showNotification") && readableMap.getBoolean("showNotification"));
            promise.resolve(null);
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    @ReactMethod
    public void cancelRequest(String str, Callback callback) {
        try {
            com.RNFetchBlob.g.c(str);
            callback.invoke(null, str);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage(), null);
        }
    }

    @ReactMethod
    public void closeStream(String str, Callback callback) {
        com.RNFetchBlob.d.a(str, callback);
    }

    @ReactMethod
    public void cp(String str, String str2, Callback callback) {
        threadPool.execute(new h(str, str2, callback));
    }

    @ReactMethod
    public void createFile(String str, String str2, String str3, Promise promise) {
        threadPool.execute(new e(str, str2, str3, promise));
    }

    @ReactMethod
    public void createFileASCII(String str, ReadableArray readableArray, Promise promise) {
        threadPool.execute(new f(str, readableArray, promise));
    }

    @ReactMethod
    public void df(Callback callback) {
        fsThreadPool.execute(new c(callback));
    }

    @ReactMethod
    public void enableProgressReport(String str, int i10, int i11) {
        com.RNFetchBlob.g.f22921O.put(str, new com.RNFetchBlob.f(true, i10, i11, com.RNFetchBlob.f.a.Download));
    }

    @ReactMethod
    public void enableUploadProgressReport(String str, int i10, int i11) {
        com.RNFetchBlob.g.f22922P.put(str, new com.RNFetchBlob.f(true, i10, i11, com.RNFetchBlob.f.a.Upload));
    }

    @ReactMethod
    public void exists(String str, Callback callback) {
        com.RNFetchBlob.d.j(str, callback);
    }

    @ReactMethod
    public void fetchBlob(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, Callback callback) {
        new com.RNFetchBlob.g(readableMap, str, str2, str3, readableMap2, str4, null, this.mClient, callback).run();
    }

    @ReactMethod
    public void fetchBlobForm(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, ReadableArray readableArray, Callback callback) {
        new com.RNFetchBlob.g(readableMap, str, str2, str3, readableMap2, null, readableArray, this.mClient, callback).run();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return com.RNFetchBlob.d.m(getReactApplicationContext());
    }

    @ReactMethod
    public void getContentIntent(String str, Promise promise) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        if (str != null) {
            intent.setType(str);
        } else {
            intent.setType("*/*");
        }
        SparseArray<Promise> sparseArray = promiseTable;
        Integer num = com.RNFetchBlob.c.f22900a;
        sparseArray.put(num.intValue(), promise);
        getReactApplicationContext().startActivityForResult(intent, num.intValue(), null);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNFetchBlob";
    }

    @ReactMethod
    public void getSDCardApplicationDir(Promise promise) {
        com.RNFetchBlob.d.k(getReactApplicationContext(), promise);
    }

    @ReactMethod
    public void getSDCardDir(Promise promise) {
        com.RNFetchBlob.d.l(promise);
    }

    @ReactMethod
    public void hash(String str, String str2, Promise promise) {
        threadPool.execute(new a(str, str2, promise));
    }

    @ReactMethod
    public void ls(String str, Promise promise) {
        com.RNFetchBlob.d.s(str, promise);
    }

    @ReactMethod
    public void lstat(String str, Callback callback) {
        com.RNFetchBlob.d.t(str, callback);
    }

    @ReactMethod
    public void mkdir(String str, Promise promise) {
        com.RNFetchBlob.d.u(str, promise);
    }

    @ReactMethod
    public void mv(String str, String str2, Callback callback) {
        com.RNFetchBlob.d.v(str, str2, callback);
    }

    @ReactMethod
    public void readFile(String str, String str2, Promise promise) {
        threadPool.execute(new i(str, str2, promise));
    }

    @ReactMethod
    public void readStream(String str, String str2, int i10, int i11, String str3) {
        fsThreadPool.execute(new b(getReactApplicationContext(), str, str2, i10, i11, str3));
    }

    @ReactMethod
    public void removeSession(ReadableArray readableArray, Callback callback) {
        com.RNFetchBlob.d.z(readableArray, callback);
    }

    @ReactMethod
    public void scanFile(ReadableArray readableArray, Callback callback) {
        threadPool.execute(new l(readableArray, getReactApplicationContext(), callback));
    }

    @ReactMethod
    public void slice(String str, String str2, int i10, int i11, Promise promise) {
        com.RNFetchBlob.d.B(str, str2, i10, i11, "", promise);
    }

    @ReactMethod
    public void stat(String str, Callback callback) {
        com.RNFetchBlob.d.C(str, callback);
    }

    @ReactMethod
    public void unlink(String str, Callback callback) {
        com.RNFetchBlob.d.F(str, callback);
    }

    @ReactMethod
    public void writeArrayChunk(String str, ReadableArray readableArray, Callback callback) {
        com.RNFetchBlob.d.G(str, readableArray, callback);
    }

    @ReactMethod
    public void writeChunk(String str, String str2, Callback callback) {
        com.RNFetchBlob.d.H(str, str2, callback);
    }

    @ReactMethod
    public void writeFile(String str, String str2, String str3, boolean z10, Promise promise) {
        threadPool.execute(new k(str, str2, str3, z10, promise));
    }

    @ReactMethod
    public void writeFileArray(String str, ReadableArray readableArray, boolean z10, Promise promise) {
        threadPool.execute(new j(str, readableArray, z10, promise));
    }

    @ReactMethod
    public void writeStream(String str, String str2, boolean z10, Callback callback) {
        new com.RNFetchBlob.d(getReactApplicationContext()).K(str, str2, z10, callback);
    }

    class g implements LifecycleEventListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Promise f22845q;

        g(Promise promise) {
            this.f22845q = promise;
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
            if (RNFetchBlob.ActionViewVisible) {
                this.f22845q.resolve(null);
            }
            RNFetchBlob.RCTContext.removeLifecycleEventListener(this);
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
        }
    }

    class d implements ActivityEventListener {
        d() {
        }

        @Override // com.facebook.react.bridge.ActivityEventListener
        public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
            Integer num = com.RNFetchBlob.c.f22900a;
            if (i10 == num.intValue() && i11 == -1) {
                ((Promise) RNFetchBlob.promiseTable.get(num.intValue())).resolve(intent.getData().toString());
                RNFetchBlob.promiseTable.remove(num.intValue());
            }
        }

        @Override // com.facebook.react.bridge.ActivityEventListener
        public void onNewIntent(Intent intent) {
        }
    }
}
