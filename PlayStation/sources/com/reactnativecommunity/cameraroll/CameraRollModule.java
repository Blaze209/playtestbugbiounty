package com.reactnativecommunity.cameraroll;

import Fa.e;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.FileUtils;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseActivityEventListener;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = CameraRollModule.NAME)
public class CameraRollModule extends NativeCameraRollModuleSpec {
    private static final String ASSET_TYPE_ALL = "All";
    private static final String ASSET_TYPE_PHOTOS = "Photos";
    private static final String ASSET_TYPE_VIDEOS = "Videos";
    private static final int DELETE_REQUEST_CODE = 1001;
    private static final String ERROR_UNABLE_TO_DELETE = "E_UNABLE_TO_DELETE";
    private static final String ERROR_UNABLE_TO_FILTER = "E_UNABLE_TO_FILTER";
    private static final String ERROR_UNABLE_TO_LOAD = "E_UNABLE_TO_LOAD";
    private static final String ERROR_UNABLE_TO_LOAD_PERMISSION = "E_UNABLE_TO_LOAD_PERMISSION";
    private static final String ERROR_UNABLE_TO_SAVE = "E_UNABLE_TO_SAVE";
    private static final String INCLUDE_ALBUMS = "albums";
    private static final String INCLUDE_FILENAME = "filename";
    private static final String INCLUDE_FILE_EXTENSION = "fileExtension";
    private static final String INCLUDE_FILE_SIZE = "fileSize";
    private static final String INCLUDE_IMAGE_SIZE = "imageSize";
    private static final String INCLUDE_LOCATION = "location";
    private static final String INCLUDE_PLAYABLE_DURATION = "playableDuration";
    private static final String INCLUDE_SOURCE_TYPE = "sourceType";
    public static final String NAME = "RNCCameraRoll";
    private static final String SELECTION_BUCKET = "bucket_display_name = ?";
    private Promise deletePromise;
    private static final String INCLUDE_ORIENTATION = "orientation";
    private static final String[] PROJECTION = {"_id", "mime_type", "bucket_display_name", "datetaken", "date_added", "date_modified", Snapshot.WIDTH, Snapshot.HEIGHT, "_size", "_data", INCLUDE_ORIENTATION};

    class a extends BaseActivityEventListener {
        a() {
        }

        @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
        public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
            if (i10 != CameraRollModule.DELETE_REQUEST_CODE || CameraRollModule.this.deletePromise == null) {
                return;
            }
            if (i11 == -1) {
                CameraRollModule.this.deletePromise.resolve("Files successfully deleted");
            } else {
                CameraRollModule.this.deletePromise.reject("ERROR", "Deletion was not completed");
            }
            CameraRollModule.this.deletePromise = null;
        }
    }

    class b extends HashMap<String, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f29683q;

        b(String str) {
            this.f29683q = str;
            put("id", str);
            put("count", 1);
        }
    }

    private static class c extends GuardedAsyncTask<Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f29685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f29686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f29687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f29688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ReadableArray f29689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Promise f29690f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f29691g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f29692h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f29693i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Set<String> f29694j;

        private static Set<String> a(ReadableArray readableArray) {
            HashSet hashSet = new HashSet();
            if (readableArray == null) {
                return hashSet;
            }
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                String string = readableArray.getString(i10);
                if (string != null) {
                    hashSet.add(string);
                }
            }
            return hashSet;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            Cursor cursorQuery;
            StringBuilder sb2 = new StringBuilder("1");
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f29688d)) {
                sb2.append(" AND bucket_display_name = ?");
                arrayList.add(this.f29688d);
            }
            if (this.f29691g.equals(CameraRollModule.ASSET_TYPE_PHOTOS)) {
                sb2.append(" AND media_type = 1");
            } else if (this.f29691g.equals(CameraRollModule.ASSET_TYPE_VIDEOS)) {
                sb2.append(" AND media_type = 3");
            } else {
                if (!this.f29691g.equals(CameraRollModule.ASSET_TYPE_ALL)) {
                    this.f29690f.reject(CameraRollModule.ERROR_UNABLE_TO_FILTER, "Invalid filter option: '" + this.f29691g + "'. Expected one of '" + CameraRollModule.ASSET_TYPE_PHOTOS + "', '" + CameraRollModule.ASSET_TYPE_VIDEOS + "' or '" + CameraRollModule.ASSET_TYPE_ALL + "'.");
                    return;
                }
                sb2.append(" AND media_type IN (3,1)");
            }
            ReadableArray readableArray = this.f29689e;
            if (readableArray != null && readableArray.size() > 0) {
                sb2.append(" AND mime_type IN (");
                for (int i10 = 0; i10 < this.f29689e.size(); i10++) {
                    sb2.append("?,");
                    arrayList.add(this.f29689e.getString(i10));
                }
                sb2.replace(sb2.length() - 1, sb2.length(), ")");
            }
            long j10 = this.f29692h;
            if (j10 > 0) {
                sb2.append(" AND (datetaken > ? OR ( datetaken IS NULL AND date_added> ? ))");
                arrayList.add(this.f29692h + "");
                arrayList.add((j10 / 1000) + "");
            }
            long j11 = this.f29693i;
            if (j11 > 0) {
                sb2.append(" AND (datetaken <= ? OR ( datetaken IS NULL AND date_added <= ? ))");
                arrayList.add(this.f29693i + "");
                arrayList.add((j11 / 1000) + "");
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            ContentResolver contentResolver = this.f29685a.getContentResolver();
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    Bundle bundle = new Bundle();
                    bundle.putString("android:query-arg-sql-selection", sb2.toString());
                    bundle.putStringArray("android:query-arg-sql-selection-args", (String[]) arrayList.toArray(new String[arrayList.size()]));
                    bundle.putString("android:query-arg-sql-sort-order", "date_added DESC, date_modified DESC");
                    bundle.putInt("android:query-arg-limit", this.f29686b + 1);
                    if (!TextUtils.isEmpty(this.f29687c)) {
                        bundle.putInt("android:query-arg-offset", Integer.parseInt(this.f29687c));
                    }
                    cursorQuery = contentResolver.query(MediaStore.Files.getContentUri("external"), CameraRollModule.PROJECTION, bundle, null);
                } else {
                    String str = "limit=" + (this.f29686b + 1);
                    if (!TextUtils.isEmpty(this.f29687c)) {
                        str = "limit=" + this.f29687c + "," + (this.f29686b + 1);
                    }
                    cursorQuery = contentResolver.query(MediaStore.Files.getContentUri("external").buildUpon().encodedQuery(str).build(), CameraRollModule.PROJECTION, sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]), "date_added DESC, date_modified DESC");
                }
                if (cursorQuery == null) {
                    this.f29690f.reject(CameraRollModule.ERROR_UNABLE_TO_LOAD, "Could not get media");
                    return;
                }
                try {
                    CameraRollModule.putEdges(contentResolver, cursorQuery, writableNativeMap, this.f29686b, this.f29694j);
                    CameraRollModule.putPageInfo(cursorQuery, writableNativeMap, this.f29686b, TextUtils.isEmpty(this.f29687c) ? 0 : Integer.parseInt(this.f29687c));
                } finally {
                    cursorQuery.close();
                    this.f29690f.resolve(writableNativeMap);
                }
            } catch (SecurityException e10) {
                this.f29690f.reject(CameraRollModule.ERROR_UNABLE_TO_LOAD_PERMISSION, "Could not get media: need READ_EXTERNAL_STORAGE permission", e10);
            }
        }

        private c(ReactContext reactContext, int i10, String str, String str2, ReadableArray readableArray, String str3, long j10, long j11, ReadableArray readableArray2, Promise promise) {
            super(reactContext);
            this.f29685a = reactContext;
            this.f29686b = i10;
            this.f29687c = str;
            this.f29688d = str2;
            this.f29689e = readableArray;
            this.f29690f = promise;
            this.f29691g = str3;
            this.f29692h = j10;
            this.f29693i = j11;
            this.f29694j = a(readableArray2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class d extends GuardedAsyncTask<Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f29695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f29696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Promise f29697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ReadableMap f29698d;

        public d(ReactContext reactContext, Uri uri, ReadableMap readableMap, Promise promise) {
            super(reactContext);
            this.f29695a = reactContext;
            this.f29696b = uri;
            this.f29697c = promise;
            this.f29698d = readableMap;
        }

        private WritableMap c(Uri uri, boolean z10) {
            ContentResolver contentResolver = this.f29695a.getContentResolver();
            ArrayList arrayList = new ArrayList(Arrays.asList(CameraRollModule.PROJECTION));
            if (Build.VERSION.SDK_INT < 29 && z10) {
                arrayList.remove(CameraRollModule.INCLUDE_ORIENTATION);
            }
            Cursor cursorQuery = contentResolver.query(uri, (String[]) arrayList.toArray(new String[0]), null, null, null);
            if (cursorQuery == null) {
                throw new RuntimeException("Failed to find the photo that was just saved!");
            }
            cursorQuery.moveToFirst();
            WritableMap writableMapConvertMediaToMap = CameraRollModule.convertMediaToMap(contentResolver, cursorQuery, new HashSet(Arrays.asList(CameraRollModule.INCLUDE_LOCATION, CameraRollModule.INCLUDE_FILENAME, CameraRollModule.INCLUDE_FILE_SIZE, CameraRollModule.INCLUDE_FILE_EXTENSION, CameraRollModule.INCLUDE_IMAGE_SIZE, CameraRollModule.INCLUDE_PLAYABLE_DURATION, CameraRollModule.INCLUDE_ORIENTATION, CameraRollModule.INCLUDE_ALBUMS, CameraRollModule.INCLUDE_SOURCE_TYPE)));
            cursorQuery.close();
            return writableMapConvertMediaToMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Boolean bool, String str, Uri uri) {
            if (uri == null) {
                this.f29697c.reject(CameraRollModule.ERROR_UNABLE_TO_SAVE, "Could not add image to gallery");
                return;
            }
            try {
                this.f29697c.resolve(c(uri, bool.booleanValue()));
            } catch (Exception e10) {
                this.f29697c.reject(CameraRollModule.ERROR_UNABLE_TO_SAVE, e10.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:105:0x01fe A[Catch: IOException -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x01ca, blocks: (B:82:0x01c6, B:105:0x01fe), top: B:129:0x0031 }] */
        /* JADX WARN: Code duplicated, block: B:120:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:126:0x0206 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:147:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x01c6 A[Catch: IOException -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x01ca, blocks: (B:82:0x01c6, B:105:0x01fe), top: B:129:0x0031 }] */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) throws Throwable {
            Throwable th;
            OutputStream outputStream;
            FileInputStream fileInputStream;
            OutputStream outputStream2;
            OutputStream outputStream3;
            OutputStream outputStreamOpenOutputStream;
            File externalStoragePublicDirectory;
            int i10;
            String strSubstring;
            FileInputStream fileInputStream2;
            OutputStream outputStream4;
            File file = new File(this.f29696b.getPath());
            String strB = e.b(this.f29696b.toString());
            boolean z10 = strB != null && strB.contains("video");
            final Boolean boolValueOf = Boolean.valueOf(z10);
            try {
                try {
                    try {
                        String string = this.f29698d.getString("album");
                        boolean zIsEmpty = TextUtils.isEmpty(string);
                        try {
                            if (Build.VERSION.SDK_INT >= 29) {
                                ContentValues contentValues = new ContentValues();
                                if (!zIsEmpty) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(z10 ? Environment.DIRECTORY_MOVIES : Environment.DIRECTORY_PICTURES);
                                    sb2.append(File.separator);
                                    sb2.append(string);
                                    contentValues.put("relative_path", sb2.toString());
                                }
                                contentValues.put("mime_type", strB);
                                contentValues.put("_display_name", file.getName());
                                contentValues.put("is_pending", (Integer) 1);
                                ContentResolver contentResolver = this.f29695a.getContentResolver();
                                Uri uriInsert = z10 ? contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues) : contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                                if (uriInsert == null) {
                                    this.f29697c.reject(CameraRollModule.ERROR_UNABLE_TO_LOAD, "ContentResolver#insert() returns null, insert failed");
                                }
                                outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                                try {
                                    fileInputStream2 = new FileInputStream(file);
                                    try {
                                        FileUtils.copy(fileInputStream2, outputStreamOpenOutputStream);
                                        contentValues.clear();
                                        contentValues.put("is_pending", (Integer) 0);
                                        contentResolver.update(uriInsert, contentValues, null, null);
                                        this.f29697c.resolve(c(uriInsert, z10));
                                        outputStream4 = outputStreamOpenOutputStream;
                                        try {
                                            fileInputStream2.close();
                                        } catch (IOException e10) {
                                            M4.a.n("ReactNative", "Could not close input channel", e10);
                                        }
                                        if (outputStream4 != null) {
                                            outputStream4.close();
                                        }
                                        return;
                                    } catch (IOException e11) {
                                        e = e11;
                                        fileInputStream = fileInputStream2;
                                        outputStream2 = outputStreamOpenOutputStream;
                                        this.f29697c.reject(e);
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e12) {
                                                M4.a.n("ReactNative", "Could not close input channel", e12);
                                            }
                                        }
                                        if (outputStream2 != null) {
                                        } else {
                                            outputStream2.close();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileInputStream = fileInputStream2;
                                        outputStream = outputStreamOpenOutputStream;
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e13) {
                                                M4.a.n("ReactNative", "Could not close input channel", e13);
                                            }
                                        }
                                        if (outputStream != null) {
                                            throw th;
                                        }
                                        try {
                                            outputStream.close();
                                            throw th;
                                        } catch (IOException e14) {
                                            M4.a.n("ReactNative", "Could not close output channel", e14);
                                            throw th;
                                        }
                                    }
                                } catch (IOException e15) {
                                    e = e15;
                                    fileInputStream = null;
                                    outputStream2 = outputStreamOpenOutputStream;
                                } catch (Throwable th3) {
                                    th = th3;
                                    outputStream3 = outputStreamOpenOutputStream;
                                    fileInputStream = null;
                                    outputStream = outputStream3;
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    if (outputStream != null) {
                                        throw th;
                                    }
                                    outputStream.close();
                                    throw th;
                                }
                            } else {
                                if (zIsEmpty) {
                                    externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
                                } else {
                                    externalStoragePublicDirectory = "video".equals(this.f29698d.getString("type")) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                                }
                                if (!zIsEmpty) {
                                    File file2 = new File(externalStoragePublicDirectory, string);
                                    if (!file2.exists() && !file2.mkdirs()) {
                                        this.f29697c.reject(CameraRollModule.ERROR_UNABLE_TO_LOAD, "Album Directory not created. Did you request WRITE_EXTERNAL_STORAGE?");
                                        return;
                                    }
                                    externalStoragePublicDirectory = file2;
                                }
                                if (!externalStoragePublicDirectory.isDirectory()) {
                                    this.f29697c.reject(CameraRollModule.ERROR_UNABLE_TO_LOAD, "External media storage directory not available");
                                    return;
                                }
                                File file3 = new File(externalStoragePublicDirectory, file.getName());
                                String name = file.getName();
                                if (name.indexOf(46) >= 0) {
                                    i10 = 0;
                                    String strSubstring2 = name.substring(0, name.lastIndexOf(46));
                                    strSubstring = name.substring(name.lastIndexOf(46));
                                    name = strSubstring2;
                                } else {
                                    i10 = 0;
                                    strSubstring = "";
                                }
                                int i11 = i10;
                                while (!file3.createNewFile()) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(name);
                                    sb3.append("_");
                                    int i12 = i11 + 1;
                                    sb3.append(i11);
                                    sb3.append(strSubstring);
                                    file3 = new File(externalStoragePublicDirectory, sb3.toString());
                                    i11 = i12;
                                }
                                FileInputStream fileInputStream3 = new FileInputStream(file);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        fileOutputStream.getChannel().transferFrom(fileInputStream3.getChannel(), 0L, fileInputStream3.getChannel().size());
                                        fileInputStream3.close();
                                        fileOutputStream.close();
                                        MediaScannerConnection.scanFile(this.f29695a, new String[]{file3.getAbsolutePath()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.reactnativecommunity.cameraroll.a
                                            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                            public final void onScanCompleted(String str, Uri uri) {
                                                this.f29699a.d(boolValueOf, str, uri);
                                            }
                                        });
                                        fileInputStream2 = fileInputStream3;
                                        outputStream4 = fileOutputStream;
                                        fileInputStream2.close();
                                        if (outputStream4 != null) {
                                            outputStream4.close();
                                        }
                                        return;
                                    } catch (IOException e16) {
                                        e = e16;
                                        fileInputStream = fileInputStream3;
                                        outputStream2 = fileOutputStream;
                                        this.f29697c.reject(e);
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        if (outputStream2 != null) {
                                        } else {
                                            outputStream2.close();
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fileInputStream = fileInputStream3;
                                        outputStream = fileOutputStream;
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        if (outputStream != null) {
                                            throw th;
                                        }
                                        outputStream.close();
                                        throw th;
                                    }
                                } catch (IOException e17) {
                                    e = e17;
                                    fileInputStream = fileInputStream3;
                                    outputStream2 = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    fileInputStream = fileInputStream3;
                                    outputStream = null;
                                }
                            }
                        } catch (IOException e18) {
                            e = e18;
                            outputStreamOpenOutputStream = null;
                        } catch (Throwable th6) {
                            th = th6;
                            outputStream3 = null;
                        }
                    } catch (IOException e19) {
                        M4.a.n("ReactNative", "Could not close output channel", e19);
                        return;
                    }
                } catch (IOException e20) {
                    e = e20;
                    outputStream2 = null;
                    fileInputStream = null;
                } catch (Throwable th7) {
                    th = th7;
                    outputStream = null;
                    fileInputStream = null;
                }
                this.f29697c.reject(e);
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (outputStream2 != null) {
                    outputStream2.close();
                }
            } catch (Throwable th8) {
                th = th8;
                outputStream = outputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (outputStream != null) {
                    throw th;
                }
                outputStream.close();
                throw th;
            }
        }
    }

    public CameraRollModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.addActivityEventListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WritableMap convertMediaToMap(ContentResolver contentResolver, Cursor cursor, Set<String> set) {
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("mime_type");
        int columnIndex3 = cursor.getColumnIndex("bucket_display_name");
        int columnIndex4 = cursor.getColumnIndex("datetaken");
        int columnIndex5 = cursor.getColumnIndex("date_added");
        int columnIndex6 = cursor.getColumnIndex("date_modified");
        int columnIndex7 = cursor.getColumnIndex(Snapshot.WIDTH);
        int columnIndex8 = cursor.getColumnIndex(Snapshot.HEIGHT);
        int columnIndex9 = cursor.getColumnIndex("_size");
        int columnIndex10 = cursor.getColumnIndex("_data");
        int columnIndex11 = cursor.getColumnIndex(INCLUDE_ORIENTATION);
        boolean zContains = set.contains(INCLUDE_LOCATION);
        boolean zContains2 = set.contains(INCLUDE_FILENAME);
        boolean zContains3 = set.contains(INCLUDE_FILE_SIZE);
        boolean zContains4 = set.contains(INCLUDE_FILE_EXTENSION);
        boolean zContains5 = set.contains(INCLUDE_IMAGE_SIZE);
        boolean zContains6 = set.contains(INCLUDE_PLAYABLE_DURATION);
        boolean zContains7 = set.contains(INCLUDE_ORIENTATION);
        boolean zContains8 = set.contains(INCLUDE_ALBUMS);
        boolean zContains9 = set.contains(INCLUDE_SOURCE_TYPE);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        WritableNativeMap writableNativeMap2 = new WritableNativeMap();
        if (!putImageInfo(contentResolver, cursor, writableNativeMap2, columnIndex7, columnIndex8, columnIndex9, columnIndex10, columnIndex11, columnIndex2, zContains2, zContains3, zContains4, zContains5, zContains6, zContains7)) {
            return null;
        }
        putBasicNodeInfo(cursor, writableNativeMap2, columnIndex, columnIndex2, columnIndex3, columnIndex4, columnIndex5, columnIndex6, zContains8, zContains9);
        putLocationInfo(cursor, writableNativeMap2, columnIndex10, zContains, columnIndex2, contentResolver);
        writableNativeMap.putMap("node", writableNativeMap2);
        return writableNativeMap;
    }

    private static void putBasicNodeInfo(Cursor cursor, WritableMap writableMap, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11) {
        writableMap.putString("id", Long.toString(cursor.getLong(i10)));
        writableMap.putString("type", cursor.getString(i11));
        writableMap.putArray("subTypes", Arguments.createArray());
        if (z11) {
            writableMap.putString(INCLUDE_SOURCE_TYPE, "UserLibrary");
        } else {
            writableMap.putNull(INCLUDE_SOURCE_TYPE);
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (z10) {
            writableArrayCreateArray.pushString(cursor.getString(i12));
        }
        writableMap.putArray("group_name", writableArrayCreateArray);
        long j10 = cursor.getLong(i13);
        if (j10 == 0) {
            j10 = cursor.getLong(i14) * 1000;
        }
        writableMap.putDouble("timestamp", j10 / 1000.0d);
        writableMap.putDouble("modificationTimestamp", cursor.getLong(i15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putEdges(ContentResolver contentResolver, Cursor cursor, WritableMap writableMap, int i10, Set<String> set) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        cursor.moveToFirst();
        int i11 = 0;
        while (i11 < i10 && !cursor.isAfterLast()) {
            WritableMap writableMapConvertMediaToMap = convertMediaToMap(contentResolver, cursor, set);
            if (writableMapConvertMediaToMap != null) {
                writableNativeArray.pushMap(writableMapConvertMediaToMap);
            } else {
                i11--;
            }
            cursor.moveToNext();
            i11++;
        }
        writableMap.putArray("edges", writableNativeArray);
    }

    private static boolean putImageInfo(ContentResolver contentResolver, Cursor cursor, WritableMap writableMap, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) throws FileNotFoundException {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        int columnIndex = cursor.getColumnIndex("_id");
        long j10 = columnIndex >= 0 ? cursor.getLong(columnIndex) : -1L;
        String string = cursor.getString(i15);
        boolean z16 = string != null && string.startsWith("video");
        Uri uriWithAppendedId = z16 ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j10) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j10);
        writableNativeMap.putString("uri", uriWithAppendedId.toString());
        boolean zPutImageSize = putImageSize(contentResolver, cursor, writableNativeMap, i10, i11, i14, uriWithAppendedId, z16, z13);
        boolean zPutPlayableDuration = putPlayableDuration(contentResolver, writableNativeMap, uriWithAppendedId, z16, z14);
        if (z10) {
            writableNativeMap.putString(INCLUDE_FILENAME, new File(cursor.getString(i13)).getName());
        } else {
            writableNativeMap.putNull(INCLUDE_FILENAME);
        }
        if (z11) {
            writableNativeMap.putDouble(INCLUDE_FILE_SIZE, cursor.getLong(i12));
        } else {
            writableNativeMap.putNull(INCLUDE_FILE_SIZE);
        }
        if (z12) {
            writableNativeMap.putString("extension", e.a(string));
        } else {
            writableNativeMap.putNull("extension");
        }
        if (!z15 || i14 < 0) {
            writableNativeMap.putNull(INCLUDE_ORIENTATION);
        } else if (cursor.isNull(i14)) {
            writableNativeMap.putInt(INCLUDE_ORIENTATION, cursor.getInt(i14));
        } else {
            writableNativeMap.putInt(INCLUDE_ORIENTATION, 0);
        }
        writableMap.putMap("image", writableNativeMap);
        return zPutImageSize && zPutPlayableDuration;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private static boolean putImageSize(ContentResolver contentResolver, Cursor cursor, WritableMap writableMap, int i10, int i11, int i12, Uri uri, boolean z10, boolean z11) throws FileNotFoundException {
        boolean z12;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        int i13;
        writableMap.putNull(Snapshot.WIDTH);
        writableMap.putNull(Snapshot.HEIGHT);
        boolean z13 = true;
        if (!z11) {
            return true;
        }
        int i14 = cursor.getInt(i10);
        int i15 = cursor.getInt(i11);
        if (i14 <= 0 || i15 <= 0) {
            boolean z14 = false;
            try {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                z12 = true;
            } catch (FileNotFoundException e10) {
                M4.a.n("ReactNative", "Could not open asset file " + uri.toString(), e10);
                z12 = false;
                assetFileDescriptorOpenAssetFileDescriptor = null;
            }
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                if (z10) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                    } catch (RuntimeException unused) {
                    }
                    try {
                        i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                        i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                        z14 = z12;
                    } catch (NumberFormatException e11) {
                        M4.a.n("ReactNative", "Number format exception occurred while trying to fetch video metadata for " + uri.toString(), e11);
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused2) {
                    }
                    z13 = z14;
                } else {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor(), null, options);
                    int i16 = options.outWidth;
                    i15 = options.outHeight;
                    i14 = i16;
                    z13 = z12;
                }
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                } catch (IOException e12) {
                    M4.a.n("ReactNative", "Can't close media descriptor " + uri.toString(), e12);
                }
            } else {
                z13 = z12;
            }
        }
        if (i12 >= 0 && !cursor.isNull(i12) && (i13 = cursor.getInt(i12)) >= 0 && i13 % 180 != 0) {
            int i17 = i15;
            i15 = i14;
            i14 = i17;
        }
        writableMap.putInt(Snapshot.WIDTH, i14);
        writableMap.putInt(Snapshot.HEIGHT, i15);
        return z13;
    }

    private static void putLocationInfo(Cursor cursor, WritableMap writableMap, int i10, boolean z10, int i11, ContentResolver contentResolver) {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        writableMap.putNull(INCLUDE_LOCATION);
        if (z10) {
            try {
                String string = cursor.getString(i11);
                if (string == null || !string.startsWith("video")) {
                    ExifInterface exifInterface = new ExifInterface(cursor.getString(i10));
                    float[] fArr = new float[2];
                    if (exifInterface.getLatLong(fArr)) {
                        double d10 = fArr[1];
                        double d11 = fArr[0];
                        WritableNativeMap writableNativeMap = new WritableNativeMap();
                        writableNativeMap.putDouble("longitude", d10);
                        writableNativeMap.putDouble("latitude", d11);
                        writableMap.putMap(INCLUDE_LOCATION, writableNativeMap);
                        return;
                    }
                    return;
                }
                Uri uri = Uri.parse("file://" + cursor.getString(i10));
                try {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                } catch (FileNotFoundException e10) {
                    M4.a.n("ReactNative", "Could not open asset file " + uri.toString(), e10);
                    assetFileDescriptorOpenAssetFileDescriptor = null;
                }
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                    } catch (RuntimeException unused) {
                    }
                    try {
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(23);
                        if (strExtractMetadata != null) {
                            String strReplaceAll = strExtractMetadata.replaceAll("/", "");
                            WritableNativeMap writableNativeMap2 = new WritableNativeMap();
                            writableNativeMap2.putDouble("latitude", Double.parseDouble(strReplaceAll.split("[+]|[-]")[1]));
                            writableNativeMap2.putDouble("longitude", Double.parseDouble(strReplaceAll.split("[+]|[-]")[2]));
                            writableMap.putMap(INCLUDE_LOCATION, writableNativeMap2);
                        }
                    } catch (NumberFormatException e11) {
                        M4.a.n("ReactNative", "Number format exception occurred while trying to fetch video metadata for " + uri.toString(), e11);
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused2) {
                    }
                }
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (IOException e12) {
                M4.a.n("ReactNative", "Could not read the metadata", e12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putPageInfo(Cursor cursor, WritableMap writableMap, int i10, int i11) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putBoolean("has_next_page", i10 < cursor.getCount());
        if (i10 < cursor.getCount()) {
            writableNativeMap.putString("end_cursor", Integer.toString(i11 + i10));
        }
        writableMap.putMap("page_info", writableNativeMap);
    }

    private static boolean putPlayableDuration(ContentResolver contentResolver, WritableMap writableMap, Uri uri, boolean z10, boolean z11) {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        writableMap.putNull(INCLUDE_PLAYABLE_DURATION);
        boolean z12 = true;
        if (z11 && z10) {
            boolean z13 = false;
            Integer numValueOf = null;
            try {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            } catch (FileNotFoundException e10) {
                M4.a.n("ReactNative", "Could not open asset file " + uri.toString(), e10);
                z12 = false;
                assetFileDescriptorOpenAssetFileDescriptor = null;
            }
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                } catch (RuntimeException unused) {
                }
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt(mediaMetadataRetriever.extractMetadata(9)) / 1000);
                    z13 = z12;
                } catch (NumberFormatException e11) {
                    M4.a.n("ReactNative", "Number format exception occurred while trying to fetch video metadata for " + uri.toString(), e11);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused2) {
                }
                z12 = z13;
            }
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                } catch (IOException unused3) {
                }
            }
            if (numValueOf != null) {
                writableMap.putInt(INCLUDE_PLAYABLE_DURATION, numValueOf.intValue());
            }
        }
        return z12;
    }

    @ReactMethod
    public void deleteMediaFiles(ReadableArray readableArray, Promise promise) {
        ContentResolver contentResolver = getReactApplicationContext().getContentResolver();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            arrayList.add(Uri.parse(readableArray.getString(i10)));
        }
        this.deletePromise = promise;
        if (Build.VERSION.SDK_INT < 30) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    contentResolver.delete((Uri) it.next(), null, null);
                }
                promise.resolve("Files deleted");
                return;
            } catch (Exception e10) {
                promise.reject("ERROR", e10.getMessage());
                return;
            }
        }
        try {
            IntentSender intentSender = MediaStore.createDeleteRequest(contentResolver, arrayList).getIntentSender();
            Activity currentActivity = getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.startIntentSenderForResult(intentSender, DELETE_REQUEST_CODE, null, 0, 0, 0);
            } else {
                promise.reject("ERROR", "Activity is null");
            }
        } catch (Exception e11) {
            promise.reject("ERROR", e11.getMessage());
        }
    }

    @Override // com.reactnativecommunity.cameraroll.NativeCameraRollModuleSpec
    @ReactMethod
    public void deletePhotos(ReadableArray readableArray, Promise promise) {
        if (readableArray.size() == 0) {
            promise.reject(ERROR_UNABLE_TO_DELETE, "Need at least one URI to delete");
        } else {
            deleteMediaFiles(readableArray, promise);
        }
    }

    @Override // com.reactnativecommunity.cameraroll.NativeCameraRollModuleSpec
    @ReactMethod
    public void getAlbums(ReadableMap readableMap, Promise promise) {
        String string = readableMap.hasKey("assetType") ? readableMap.getString("assetType") : ASSET_TYPE_ALL;
        StringBuilder sb2 = new StringBuilder("1");
        ArrayList arrayList = new ArrayList();
        if (string.equals(ASSET_TYPE_PHOTOS)) {
            sb2.append(" AND media_type = 1");
        } else if (string.equals(ASSET_TYPE_VIDEOS)) {
            sb2.append(" AND media_type = 3");
        } else {
            if (!string.equals(ASSET_TYPE_ALL)) {
                promise.reject(ERROR_UNABLE_TO_FILTER, "Invalid filter option: '" + string + "'. Expected one of '" + ASSET_TYPE_PHOTOS + "', '" + ASSET_TYPE_VIDEOS + "' or '" + ASSET_TYPE_ALL + "'.");
                return;
            }
            sb2.append(" AND media_type IN (3,1)");
        }
        try {
            Cursor cursorQuery = getReactApplicationContext().getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"bucket_display_name", "bucket_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]), null);
            if (cursorQuery == null) {
                promise.reject(ERROR_UNABLE_TO_LOAD, "Could not get media");
                return;
            }
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            try {
                if (cursorQuery.moveToFirst()) {
                    HashMap map = new HashMap();
                    do {
                        int columnIndex = cursorQuery.getColumnIndex("bucket_display_name");
                        int columnIndex2 = cursorQuery.getColumnIndex("bucket_id");
                        if (columnIndex < 0) {
                            throw new IndexOutOfBoundsException();
                        }
                        String string2 = cursorQuery.getString(columnIndex2);
                        String string3 = cursorQuery.getString(columnIndex);
                        if (string3 != null) {
                            Map map2 = (Map) map.get(string3);
                            if (map2 == null) {
                                map.put(string3, new b(string2));
                            } else {
                                map2.put("count", Integer.valueOf(((Integer) map2.get("count")).intValue() + 1));
                            }
                        }
                    } while (cursorQuery.moveToNext());
                    for (Map.Entry entry : map.entrySet()) {
                        WritableNativeMap writableNativeMap = new WritableNativeMap();
                        Map map3 = (Map) entry.getValue();
                        writableNativeMap.putString("title", (String) entry.getKey());
                        writableNativeMap.putInt("count", ((Integer) map3.get("count")).intValue());
                        writableNativeMap.putString("id", (String) map3.get("id"));
                        writableNativeArray.pushMap(writableNativeMap);
                    }
                }
                cursorQuery.close();
                promise.resolve(writableNativeArray);
            } catch (Throwable th) {
                cursorQuery.close();
                promise.resolve(writableNativeArray);
                throw th;
            }
        } catch (Exception e10) {
            promise.reject(ERROR_UNABLE_TO_LOAD, "Could not get media", e10);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.reactnativecommunity.cameraroll.NativeCameraRollModuleSpec
    @ReactMethod
    public void getPhotoByInternalID(String str, ReadableMap readableMap, Promise promise) {
        promise.reject("CameraRoll:getPhotoByInternalID", "getPhotoByInternalID is not supported on Android");
    }

    @Override // com.reactnativecommunity.cameraroll.NativeCameraRollModuleSpec
    @ReactMethod
    public void getPhotoThumbnail(String str, ReadableMap readableMap, Promise promise) {
        promise.reject("CameraRoll:getPhotoThumbnail", "getPhotoThumbnail is not supported on Android");
    }

    @Override // com.reactnativecommunity.cameraroll.NativeCameraRollModuleSpec
    @ReactMethod
    public void getPhotos(ReadableMap readableMap, Promise promise) {
        int i10 = readableMap.getInt("first");
        String string = readableMap.hasKey("after") ? readableMap.getString("after") : null;
        String string2 = readableMap.hasKey("groupName") ? readableMap.getString("groupName") : null;
        String string3 = readableMap.hasKey("assetType") ? readableMap.getString("assetType") : ASSET_TYPE_PHOTOS;
        long j10 = readableMap.hasKey("fromTime") ? (long) readableMap.getDouble("fromTime") : 0L;
        long j11 = readableMap.hasKey("toTime") ? (long) readableMap.getDouble("toTime") : 0L;
        new c(getReactApplicationContext(), i10, string, string2, readableMap.hasKey("mimeTypes") ? readableMap.getArray("mimeTypes") : null, string3, j10, j11, readableMap.hasKey("include") ? readableMap.getArray("include") : null, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // com.reactnativecommunity.cameraroll.NativeCameraRollModuleSpec
    @ReactMethod
    public void saveToCameraRoll(String str, ReadableMap readableMap, Promise promise) {
        new d(getReactApplicationContext(), Uri.parse(str), readableMap, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void addListener(String str) {
    }

    public void removeListeners(double d10) {
    }
}
