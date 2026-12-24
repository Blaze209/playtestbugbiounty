package com.eko;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.tencent.mmkv.MMKV;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class RNBackgroundDownloaderModule extends ReactContextBaseJavaModule {
    private static final int ERR_FILE_NOT_FOUND = 3;
    private static final int ERR_NO_INTERNET = 1;
    private static final int ERR_NO_WRITE_PERMISSION = 2;
    private static final int ERR_OTHERS = 100;
    private static final int ERR_STORAGE_FULL = 0;
    private static final int TASK_CANCELING = 2;
    private static final int TASK_COMPLETED = 3;
    private static final int TASK_RUNNING = 0;
    private static final int TASK_SUSPENDED = 1;
    private static MMKV mmkv;
    private final ExecutorService cachedExecutorPool;
    private final Map<String, Long> configIdToDownloadId;
    private final Map<String, Double> configIdToPercent;
    private final Map<String, Future<B4.d>> configIdToProgressFuture;
    private Map<Long, com.eko.b> downloadIdToConfig;
    private BroadcastReceiver downloadReceiver;
    private final com.eko.a downloader;

    /* JADX INFO: renamed from: ee, reason: collision with root package name */
    private DeviceEventManagerModule.RCTDeviceEventEmitter f23450ee;
    private final ExecutorService fixedExecutorPool;
    private Date lastProgressReportedAt;
    private int progressInterval;
    private final Map<String, WritableMap> progressReports;
    private static final Map<Integer, Integer> stateMap = new a();
    private static final Object sharedLock = new Object();

    class a extends HashMap<Integer, Integer> {
        a() {
            put(16, 2);
            put(4, 1);
            put(1, 0);
            put(2, 0);
            put(8, 3);
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(com.eko.b bVar, String str, Uri uri) {
            RNBackgroundDownloaderModule.this.stopTask(bVar.f23455q);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            final com.eko.b bVar = (com.eko.b) RNBackgroundDownloaderModule.this.downloadIdToConfig.get(Long.valueOf(longExtra));
            if (bVar != null) {
                WritableMap writableMapC = RNBackgroundDownloaderModule.this.downloader.c(longExtra);
                int i10 = writableMapC.getInt("status");
                String string = writableMapC.getString("localUri");
                RNBackgroundDownloaderModule.this.stopTaskProgress(bVar.f23455q);
                synchronized (RNBackgroundDownloaderModule.sharedLock) {
                    try {
                        if (i10 == 8) {
                            RNBackgroundDownloaderModule.this.onSuccessfulDownload(bVar, writableMapC);
                        } else if (i10 == 16) {
                            RNBackgroundDownloaderModule.this.onFailedDownload(bVar, writableMapC);
                        }
                        if (string != null) {
                            MediaScannerConnection.scanFile(context, new String[]{string}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.eko.g
                                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                public final void onScanCompleted(String str, Uri uri) {
                                    this.f23468a.b(bVar, str, uri);
                                }
                            });
                        } else {
                            RNBackgroundDownloaderModule.this.stopTask(bVar.f23455q);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    class c extends com.google.gson.reflect.a<Map<Long, com.eko.b>> {
        c() {
        }
    }

    public RNBackgroundDownloaderModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.cachedExecutorPool = Executors.newCachedThreadPool();
        this.fixedExecutorPool = Executors.newFixedThreadPool(1);
        this.downloadIdToConfig = new HashMap();
        this.configIdToDownloadId = new HashMap();
        this.configIdToPercent = new HashMap();
        this.configIdToProgressFuture = new HashMap();
        this.progressReports = new HashMap();
        this.progressInterval = 0;
        this.lastProgressReportedAt = new Date();
        MMKV.m(reactApplicationContext);
        mmkv = MMKV.p(getName());
        loadDownloadIdToConfigMap();
        loadConfigMap();
        this.downloader = new com.eko.a(reactApplicationContext);
    }

    private void compatRegisterReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z10) {
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
            context.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, z10 ? 2 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeTasks$0(com.eko.b bVar, Long l10) {
        long j10;
        try {
            if (bVar.f23460y) {
                j10 = 0;
            } else {
                j10 = ((B4.b) this.cachedExecutorPool.submit(new B4.a(bVar, new C4.a() { // from class: com.eko.e
                    @Override // C4.a
                    public final void a(String str, WritableMap writableMap, long j11) {
                        this.f23466a.onBeginDownload(str, writableMap, j11);
                    }
                })).get()).f921v;
                bVar.f23460y = true;
                this.downloadIdToConfig.put(l10, bVar);
                saveDownloadIdToConfigMap();
            }
            this.configIdToProgressFuture.put(bVar.f23455q, this.cachedExecutorPool.submit(new B4.c(bVar, this.downloader, l10.longValue(), 0L, j10, new C4.b() { // from class: com.eko.f
                @Override // C4.b
                public final void onProgress(String str, long j11, long j12) {
                    this.f23467a.onProgressDownload(str, j11, j12);
                }
            })));
        } catch (Exception e10) {
            Log.e(getName(), "resumeTasks: " + Log.getStackTraceString(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$setFileChangesBeforeCompletion$1(String str, String str2) throws Exception {
        File file = new File(str);
        File file2 = new File(str2);
        File fileA = null;
        try {
            if (file.exists()) {
                D4.a.c(file2);
                fileA = D4.a.a(file2);
                D4.a.b(file, file2);
            }
            return Boolean.TRUE;
        } catch (IOException e10) {
            D4.a.c(file);
            D4.a.c(file2);
            D4.a.c(fileA);
            throw new Exception(e10);
        }
    }

    private void loadConfigMap() {
        synchronized (sharedLock) {
            try {
                int iC = mmkv.c(getName() + "_progressInterval");
                if (iC > 0) {
                    this.progressInterval = iC;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void loadDownloadIdToConfigMap() {
        synchronized (sharedLock) {
            try {
                String strD = mmkv.d(getName() + "_downloadIdToConfig");
                if (strD != null) {
                    this.downloadIdToConfig = (Map) new com.google.gson.f().i(strD, new c());
                }
            } catch (Exception e10) {
                Log.e(getName(), "loadDownloadIdToConfigMap: " + Log.getStackTraceString(e10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBeginDownload(String str, WritableMap writableMap, long j10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", str);
        writableMapCreateMap.putMap("headers", writableMap);
        writableMapCreateMap.putDouble("expectedBytes", j10);
        this.f23450ee.emit("downloadBegin", writableMapCreateMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFailedDownload(com.eko.b bVar, WritableMap writableMap) {
        Log.e(getName(), "onFailedDownload: " + writableMap.getInt("status") + ":" + writableMap.getInt("reason") + ":" + writableMap.getString("reasonText"));
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", bVar.f23455q);
        writableMapCreateMap.putInt("errorCode", writableMap.getInt("reason"));
        writableMapCreateMap.putString("error", writableMap.getString("reasonText"));
        this.f23450ee.emit("downloadFailed", writableMapCreateMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgressDownload(String str, long j10, long j11) {
        Double d10 = this.configIdToPercent.get(str);
        double dDoubleValue = d10 != null ? d10.doubleValue() : 0.0d;
        double d11 = j11;
        double d12 = d11 > 0.0d ? j10 / d11 : 0.0d;
        if (d12 - dDoubleValue > 0.01d) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("id", str);
            writableMapCreateMap.putDouble("bytesDownloaded", j10);
            writableMapCreateMap.putDouble("bytesTotal", d11);
            this.progressReports.put(str, writableMapCreateMap);
            this.configIdToPercent.put(str, Double.valueOf(d12));
        }
        Date date = new Date();
        boolean z10 = date.getTime() - this.lastProgressReportedAt.getTime() > ((long) this.progressInterval);
        boolean zIsEmpty = this.progressReports.isEmpty();
        if (!z10 || zIsEmpty) {
            return;
        }
        ArrayList<WritableMap> arrayList = new ArrayList(this.progressReports.values());
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (WritableMap writableMap : arrayList) {
            if (writableMap != null) {
                writableArrayCreateArray.pushMap(writableMap.copy());
            }
        }
        this.f23450ee.emit("downloadProgress", writableArrayCreateArray);
        this.lastProgressReportedAt = date;
        this.progressReports.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSuccessfulDownload(com.eko.b bVar, WritableMap writableMap) {
        try {
            setFileChangesBeforeCompletion(writableMap.getString("localUri"), bVar.f23457v).get();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("id", bVar.f23455q);
            writableMapCreateMap.putString("location", bVar.f23457v);
            writableMapCreateMap.putDouble("bytesDownloaded", writableMap.getDouble("bytesDownloaded"));
            writableMapCreateMap.putDouble("bytesTotal", writableMap.getDouble("bytesTotal"));
            this.f23450ee.emit("downloadComplete", writableMapCreateMap);
        } catch (Exception e10) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putString("downloadId", writableMap.getString("downloadId"));
            writableMapCreateMap2.putInt("status", 16);
            writableMapCreateMap2.putInt("reason", 1000);
            writableMapCreateMap2.putString("reasonText", e10.getMessage());
            onFailedDownload(bVar, writableMapCreateMap2);
        }
    }

    private void registerDownloadReceiver() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        b bVar = new b();
        this.downloadReceiver = bVar;
        compatRegisterReceiver(reactApplicationContext, bVar, intentFilter, true);
    }

    private void removeTaskFromMap(long j10) {
        synchronized (sharedLock) {
            try {
                com.eko.b bVar = this.downloadIdToConfig.get(Long.valueOf(j10));
                if (bVar != null) {
                    this.configIdToDownloadId.remove(bVar.f23455q);
                    this.configIdToPercent.remove(bVar.f23455q);
                    this.downloadIdToConfig.remove(Long.valueOf(j10));
                    saveDownloadIdToConfigMap();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void resumeTasks(final Long l10, final com.eko.b bVar) {
        new Thread(new Runnable() { // from class: com.eko.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f23461q.lambda$resumeTasks$0(bVar, l10);
            }
        }).start();
    }

    private void saveConfigMap() {
        synchronized (sharedLock) {
            mmkv.j(getName() + "_progressInterval", this.progressInterval);
        }
    }

    private void saveDownloadIdToConfigMap() {
        synchronized (sharedLock) {
            String strS = new com.google.gson.f().s(this.downloadIdToConfig);
            mmkv.k(getName() + "_downloadIdToConfig", strS);
        }
    }

    private Future<Boolean> setFileChangesBeforeCompletion(final String str, final String str2) {
        return this.fixedExecutorPool.submit(new Callable() { // from class: com.eko.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return RNBackgroundDownloaderModule.lambda$setFileChangesBeforeCompletion$1(str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopTaskProgress(String str) {
        Future<B4.d> future = this.configIdToProgressFuture.get(str);
        if (future != null) {
            future.cancel(true);
            this.configIdToPercent.remove(str);
            this.configIdToProgressFuture.remove(str);
        }
    }

    private void unregisterDownloadReceiver() {
        if (this.downloadReceiver != null) {
            getReactApplicationContext().unregisterReceiver(this.downloadReceiver);
            this.downloadReceiver = null;
        }
    }

    @ReactMethod
    public void checkForExistingDownloads(Promise promise) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        synchronized (sharedLock) {
            try {
                Cursor cursorQuery = this.downloader.f23454b.query(new DownloadManager.Query());
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            WritableMap writableMapE = this.downloader.e(cursorQuery);
                            long j10 = Long.parseLong(writableMapE.getString("downloadId"));
                            Long lValueOf = Long.valueOf(j10);
                            if (this.downloadIdToConfig.containsKey(lValueOf)) {
                                com.eko.b bVar = this.downloadIdToConfig.get(lValueOf);
                                if (bVar != null) {
                                    WritableMap writableMapCreateMap = Arguments.createMap();
                                    writableMapCreateMap.putString("id", bVar.f23455q);
                                    writableMapCreateMap.putString("metadata", bVar.f23458w);
                                    Integer num = stateMap.get(Integer.valueOf(writableMapE.getInt("status")));
                                    writableMapCreateMap.putInt("state", num != null ? num.intValue() : 0);
                                    double d10 = writableMapE.getDouble("bytesDownloaded");
                                    writableMapCreateMap.putDouble("bytesDownloaded", d10);
                                    double d11 = writableMapE.getDouble("bytesTotal");
                                    writableMapCreateMap.putDouble("bytesTotal", d11);
                                    double d12 = d11 > 0.0d ? d10 / d11 : 0.0d;
                                    writableArrayCreateArray.pushMap(writableMapCreateMap);
                                    this.configIdToDownloadId.put(bVar.f23455q, lValueOf);
                                    this.configIdToPercent.put(bVar.f23455q, Double.valueOf(d12));
                                }
                            } else {
                                this.downloader.b(j10);
                            }
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e10) {
                Log.e(getName(), "checkForExistingDownloads: " + Log.getStackTraceString(e10));
            }
        }
        promise.resolve(writableArrayCreateArray);
    }

    @ReactMethod
    public void download(ReadableMap readableMap) {
        String string = readableMap.getString("id");
        String string2 = readableMap.getString("url");
        String string3 = readableMap.getString("destination");
        ReadableMap map = readableMap.getMap("headers");
        String string4 = readableMap.getString("metadata");
        String string5 = readableMap.getString("notificationTitle");
        int i10 = readableMap.getInt("progressInterval");
        if (i10 > 0) {
            this.progressInterval = i10;
            saveConfigMap();
        }
        boolean z10 = readableMap.getBoolean("isAllowedOverRoaming");
        boolean z11 = readableMap.getBoolean("isAllowedOverMetered");
        boolean z12 = readableMap.getBoolean("isNotificationVisible");
        if (string == null || string2 == null || string3 == null) {
            Log.e(getName(), "download: id, url and destination must be set.");
            return;
        }
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(string2));
        request.setAllowedOverRoaming(z10);
        request.setAllowedOverMetered(z11);
        request.setNotificationVisibility(z12 ? 0 : 2);
        request.setRequiresCharging(false);
        if (string5 != null) {
            request.setTitle(string5);
        }
        if (map != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                request.addRequestHeader(strNextKey, map.getString(strNextKey));
            }
        }
        request.setDestinationInExternalFilesDir(getReactApplicationContext(), null, ((int) (System.currentTimeMillis() & 268435455)) + "." + MimeTypeMap.getFileExtensionFromUrl(string3));
        long jD = this.downloader.d(request);
        com.eko.b bVar = new com.eko.b(string, string2, string3, string4, string5);
        synchronized (sharedLock) {
            this.configIdToDownloadId.put(string, Long.valueOf(jD));
            this.configIdToPercent.put(string, Double.valueOf(0.0d));
            this.downloadIdToConfig.put(Long.valueOf(jD), bVar);
            saveDownloadIdToConfigMap();
            resumeTasks(Long.valueOf(jD), bVar);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        HashMap map = new HashMap();
        File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            map.put("documents", externalFilesDir.getAbsolutePath());
        } else {
            map.put("documents", reactApplicationContext.getFilesDir().getAbsolutePath());
        }
        map.put("TaskRunning", 0);
        map.put("TaskSuspended", 1);
        map.put("TaskCanceling", 2);
        map.put("TaskCompleted", 3);
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNBackgroundDownloader";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        this.f23450ee = (DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        registerDownloadReceiver();
        for (Map.Entry<Long, com.eko.b> entry : this.downloadIdToConfig.entrySet()) {
            resumeTasks(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        unregisterDownloadReceiver();
    }

    @ReactMethod
    public void pauseTask(String str) {
        synchronized (sharedLock) {
            try {
                Long l10 = this.configIdToDownloadId.get(str);
                if (l10 != null) {
                    this.downloader.g(l10.longValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ReactMethod
    public void resumeTask(String str) {
        synchronized (sharedLock) {
            try {
                Long l10 = this.configIdToDownloadId.get(str);
                if (l10 != null) {
                    this.downloader.h(l10.longValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ReactMethod
    public void stopTask(String str) {
        synchronized (sharedLock) {
            try {
                Long l10 = this.configIdToDownloadId.get(str);
                if (l10 != null) {
                    stopTaskProgress(str);
                    removeTaskFromMap(l10.longValue());
                    this.downloader.b(l10.longValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void completeHandler(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
