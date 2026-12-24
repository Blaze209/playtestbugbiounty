package com.RNFetchBlob;

import android.content.res.AssetFileDescriptor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: RNFetchBlobFS.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static HashMap<String, d> f22901e = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ReactApplicationContext f22902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceEventManagerModule.RCTDeviceEventEmitter f22903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22904c = "base64";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private OutputStream f22905d = null;

    /* JADX INFO: compiled from: RNFetchBlobFS.java */
    class a extends AsyncTask<String, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callback f22906a;

        a(Callback callback) {
            this.f22906a = callback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(String... strArr) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            if (strArr[0] == null) {
                this.f22906a.invoke("the path specified for lstat is either `null` or `undefined`.");
                return 0;
            }
            File file = new File(strArr[0]);
            if (!file.exists()) {
                this.f22906a.invoke("failed to lstat path `" + strArr[0] + "` because it does not exist or it is not a folder");
                return 0;
            }
            if (file.isDirectory()) {
                for (String str : file.list()) {
                    writableArrayCreateArray.pushMap(d.D(file.getPath() + "/" + str));
                }
            } else {
                writableArrayCreateArray.pushMap(d.D(file.getAbsolutePath()));
            }
            this.f22906a.invoke(null, writableArrayCreateArray);
            return 0;
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobFS.java */
    class b implements MediaScannerConnection.OnScanCompletedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callback f22907a;

        b(Callback callback) {
            this.f22907a = callback;
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
            this.f22907a.invoke(null, Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobFS.java */
    class c extends AsyncTask<ReadableArray, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callback f22909a;

        c(Callback callback) {
            this.f22909a = callback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(ReadableArray... readableArrayArr) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < readableArrayArr[0].size(); i10++) {
                    String string = readableArrayArr[0].getString(i10);
                    File file = new File(string);
                    if (file.exists() && !file.delete()) {
                        arrayList.add(string);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.f22909a.invoke(null, Boolean.TRUE);
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Failed to delete: ");
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb2.append((String) it.next());
                        sb2.append(", ");
                    }
                    this.f22909a.invoke(sb2.toString());
                }
            } catch (Exception e10) {
                this.f22909a.invoke(e10.getLocalizedMessage());
            }
            return Integer.valueOf(readableArrayArr[0].size());
        }
    }

    d(ReactApplicationContext reactApplicationContext) {
        this.f22902a = reactApplicationContext;
        this.f22903b = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
    }

    static void B(String str, String str2, int i10, int i11, String str3, Promise promise) {
        try {
            String strW = w(str);
            File file = new File(strW);
            if (file.isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + strW + "' is a directory");
                return;
            }
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + strW + "'");
                return;
            }
            int length = (int) file.length();
            int iMin = Math.min(length, i11) - i10;
            FileInputStream fileInputStream = new FileInputStream(new File(strW));
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
            int iSkip = (int) fileInputStream.skip(i10);
            if (iSkip != i10) {
                promise.reject("EUNSPECIFIED", "Skipped " + iSkip + " instead of the specified " + i10 + " bytes, size is " + length);
                return;
            }
            byte[] bArr = new byte[10240];
            int i12 = 0;
            while (i12 < iMin) {
                int i13 = fileInputStream.read(bArr, 0, 10240);
                int i14 = iMin - i12;
                if (i13 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, Math.min(i14, i13));
                i12 += i13;
            }
            fileInputStream.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            promise.resolve(str2);
        } catch (Exception e10) {
            e10.printStackTrace();
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    static void C(String str, Callback callback) {
        try {
            String strW = w(str);
            WritableMap writableMapD = D(strW);
            if (writableMapD == null) {
                callback.invoke("failed to stat path `" + strW + "` because it does not exist or it is not a folder", null);
            } else {
                callback.invoke(null, writableMapD);
            }
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    static WritableMap D(String str) {
        try {
            String strW = w(str);
            WritableMap writableMapCreateMap = Arguments.createMap();
            if (q(strW)) {
                String strReplace = strW.replace("bundle-assets://", "");
                AssetFileDescriptor assetFileDescriptorOpenFd = RNFetchBlob.RCTContext.getAssets().openFd(strReplace);
                writableMapCreateMap.putString("filename", strReplace);
                writableMapCreateMap.putString("path", strW);
                writableMapCreateMap.putString("type", "asset");
                writableMapCreateMap.putString("size", String.valueOf(assetFileDescriptorOpenFd.getLength()));
                writableMapCreateMap.putInt("lastModified", 0);
            } else {
                File file = new File(strW);
                if (!file.exists()) {
                    return null;
                }
                writableMapCreateMap.putString("filename", file.getName());
                writableMapCreateMap.putString("path", file.getPath());
                writableMapCreateMap.putString("type", file.isDirectory() ? "directory" : "file");
                writableMapCreateMap.putString("size", String.valueOf(file.length()));
                writableMapCreateMap.putString("lastModified", String.valueOf(file.lastModified()));
            }
            return writableMapCreateMap;
        } catch (Exception unused) {
            return null;
        }
    }

    private static byte[] E(String str, String str2) {
        if (str2.equalsIgnoreCase("ascii")) {
            return str.getBytes(Charset.forName("US-ASCII"));
        }
        if (str2.toLowerCase().contains("base64")) {
            return Base64.decode(str, 2);
        }
        return str2.equalsIgnoreCase("utf8") ? str.getBytes(Charset.forName("UTF-8")) : str.getBytes(Charset.forName("US-ASCII"));
    }

    static void F(String str, Callback callback) {
        try {
            e(new File(w(str)));
            callback.invoke(null, Boolean.TRUE);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage(), Boolean.FALSE);
        }
    }

    static void G(String str, ReadableArray readableArray, Callback callback) {
        try {
            OutputStream outputStream = f22901e.get(str).f22905d;
            byte[] bArr = new byte[readableArray.size()];
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                bArr[i10] = (byte) readableArray.getInt(i10);
            }
            outputStream.write(bArr);
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    static void H(String str, String str2, Callback callback) {
        d dVar = f22901e.get(str);
        try {
            dVar.f22905d.write(E(str2, dVar.f22904c));
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    static void I(String str, ReadableArray readableArray, boolean z10, Promise promise) {
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    promise.reject("ENOTDIR", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file, z10);
            try {
                byte[] bArr = new byte[readableArray.size()];
                for (int i10 = 0; i10 < readableArray.size(); i10++) {
                    bArr[i10] = (byte) readableArray.getInt(i10);
                }
                fileOutputStream.write(bArr);
                fileOutputStream.close();
                promise.resolve(Integer.valueOf(readableArray.size()));
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException unused) {
            promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    static void J(String str, String str2, String str3, boolean z10, Promise promise) {
        int length;
        FileOutputStream fileOutputStream;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    promise.reject("EUNSPECIFIED", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            if (str2.equalsIgnoreCase("uri")) {
                String strW = w(str3);
                File file2 = new File(strW);
                if (!file2.exists()) {
                    promise.reject("ENOENT", "No such file '" + str + "' ('" + strW + "')");
                    return;
                }
                byte[] bArr = new byte[10240];
                FileInputStream fileInputStream = null;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                    try {
                        fileOutputStream = new FileOutputStream(file, z10);
                        length = 0;
                        while (true) {
                            try {
                                int i10 = fileInputStream2.read(bArr);
                                if (i10 <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i10);
                                length += i10;
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                throw th;
                            }
                        }
                        fileInputStream2.close();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } else {
                byte[] bArrE = E(str3, str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z10);
                try {
                    fileOutputStream2.write(bArrE);
                    length = bArrE.length;
                    fileOutputStream2.close();
                } catch (Throwable th4) {
                    fileOutputStream2.close();
                    throw th4;
                }
            }
            promise.resolve(Integer.valueOf(length));
        } catch (FileNotFoundException unused) {
            promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created, or it is a directory");
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    static void a(String str, Callback callback) {
        try {
            OutputStream outputStream = f22901e.get(str).f22905d;
            f22901e.remove(str);
            outputStream.close();
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[Catch: Exception -> 0x00c4, TRY_LEAVE, TryCatch #5 {Exception -> 0x00c4, blocks: (B:39:0x00c0, B:43:0x00c8), top: B:64:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa A[Catch: Exception -> 0x00f6, TRY_LEAVE, TryCatch #4 {Exception -> 0x00f6, blocks: (B:52:0x00f2, B:56:0x00fa), top: B:62:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static void b(String str, String str2, Callback callback) {
        FileOutputStream fileOutputStream;
        String str3;
        String strW = w(str);
        InputStream inputStream = null;
        try {
            if (!r(strW)) {
                callback.invoke("Source file at path`" + strW + "` does not exist");
                return;
            }
            if (!new File(str2).exists() && !new File(str2).createNewFile()) {
                callback.invoke("Destination file at '" + str2 + "' already exists");
                return;
            }
            InputStream inputStreamP = p(strW);
            try {
                fileOutputStream = new FileOutputStream(str2);
                try {
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i10 = inputStreamP.read(bArr);
                        if (i10 > 0) {
                            fileOutputStream.write(bArr, 0, i10);
                        } else {
                            try {
                                break;
                            } catch (Exception e10) {
                                str3 = "" + e10.getLocalizedMessage();
                            }
                        }
                    }
                    inputStreamP.close();
                    fileOutputStream.close();
                    str3 = "";
                } catch (Exception e11) {
                    e = e11;
                    inputStream = inputStreamP;
                    e = e;
                    try {
                        str3 = "" + e.getLocalizedMessage();
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Exception e12) {
                                str3 = str3 + e12.getLocalizedMessage();
                            }
                        } else if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Exception e13) {
                                e13.getLocalizedMessage();
                                throw th;
                            }
                        } else if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamP;
                    th = th;
                    if (inputStream != null) {
                        inputStream.close();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } else if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            if (str3 != "") {
                callback.invoke(str3);
            } else {
                callback.invoke(new Object[0]);
            }
        } catch (Exception e15) {
            e = e15;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    static void c(String str, String str2, String str3, Promise promise) {
        try {
            File file = new File(str);
            boolean zCreateNewFile = file.createNewFile();
            if (str3.equals("uri")) {
                File file2 = new File(str2.replace("RNFetchBlob-file://", ""));
                if (!file2.exists()) {
                    promise.reject("ENOENT", "Source file : " + str2 + " does not exist");
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(file2);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[10240];
                for (int i10 = fileInputStream.read(bArr); i10 > 0; i10 = fileInputStream.read(bArr)) {
                    fileOutputStream.write(bArr, 0, i10);
                }
                fileInputStream.close();
                fileOutputStream.close();
            } else {
                if (!zCreateNewFile) {
                    promise.reject("EEXIST", "File `" + str + "` already exists");
                    return;
                }
                new FileOutputStream(file).write(E(str2, str3));
            }
            promise.resolve(str);
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    static void d(String str, ReadableArray readableArray, Promise promise) {
        try {
            File file = new File(str);
            if (!file.createNewFile()) {
                promise.reject("EEXIST", "File at path `" + str + "` already exists");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[readableArray.size()];
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                bArr[i10] = (byte) readableArray.getInt(i10);
            }
            fileOutputStream.write(bArr);
            promise.resolve(str);
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    private static void e(File file) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new NullPointerException("Received null trying to list files of directory '" + file + "'");
            }
            for (File file2 : fileArrListFiles) {
                e(file2);
            }
        }
        if (file.delete()) {
            return;
        }
        throw new IOException("Failed to delete '" + file + "'");
    }

    static void f(Callback callback) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("internal_free", String.valueOf(statFs.getFreeBytes()));
        writableMapCreateMap.putString("internal_total", String.valueOf(statFs.getTotalBytes()));
        StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
        writableMapCreateMap.putString("external_free", String.valueOf(statFs2.getFreeBytes()));
        writableMapCreateMap.putString("external_total", String.valueOf(statFs2.getTotalBytes()));
        callback.invoke(null, writableMapCreateMap);
    }

    private void g(String str, String str2, WritableArray writableArray) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putArray("detail", writableArray);
        this.f22903b.emit(str, writableMapCreateMap);
    }

    private void h(String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putString("detail", str3);
        this.f22903b.emit(str, writableMapCreateMap);
    }

    private void i(String str, String str2, String str3, String str4) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putString("code", str3);
        writableMapCreateMap.putString("detail", str4);
        this.f22903b.emit(str, writableMapCreateMap);
    }

    static void j(String str, Callback callback) {
        if (q(str)) {
            try {
                RNFetchBlob.RCTContext.getAssets().openFd(str.replace("bundle-assets://", ""));
                callback.invoke(Boolean.TRUE, Boolean.FALSE);
                return;
            } catch (IOException unused) {
                Boolean bool = Boolean.FALSE;
                callback.invoke(bool, bool);
                return;
            }
        }
        String strW = w(str);
        if (strW == null) {
            Boolean bool2 = Boolean.FALSE;
            callback.invoke(bool2, bool2);
        } else {
            callback.invoke(Boolean.valueOf(new File(strW).exists()), Boolean.valueOf(new File(strW).isDirectory()));
        }
    }

    public static void k(ReactApplicationContext reactApplicationContext, Promise promise) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            promise.reject("RNFetchBlob.getSDCardApplicationDir", "External storage not mounted");
            return;
        }
        try {
            promise.resolve(reactApplicationContext.getExternalFilesDir(null).getParentFile().getAbsolutePath());
        } catch (Exception e10) {
            promise.reject("RNFetchBlob.getSDCardApplicationDir", e10.getLocalizedMessage());
        }
    }

    public static void l(Promise promise) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            promise.resolve(Environment.getExternalStorageDirectory().getAbsolutePath());
        } else {
            promise.reject("RNFetchBlob.getSDCardDir", "External storage not mounted");
        }
    }

    static Map<String, Object> m(ReactApplicationContext reactApplicationContext) {
        HashMap map = new HashMap();
        map.put("DocumentDir", reactApplicationContext.getFilesDir().getAbsolutePath());
        map.put("CacheDir", reactApplicationContext.getCacheDir().getAbsolutePath());
        map.put("DCIMDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        map.put("PictureDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath());
        map.put("MusicDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getAbsolutePath());
        map.put("DownloadDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
        map.put("MovieDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).getAbsolutePath());
        map.put("RingtoneDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_RINGTONES).getAbsolutePath());
        if (Environment.getExternalStorageState().equals("mounted")) {
            map.put("SDCardDir", Environment.getExternalStorageDirectory().getAbsolutePath());
            File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                map.put("SDCardApplicationDir", externalFilesDir.getParentFile().getAbsolutePath());
            } else {
                map.put("SDCardApplicationDir", "");
            }
        }
        map.put("MainBundleDir", reactApplicationContext.getApplicationInfo().dataDir);
        return map;
    }

    static String n(String str) {
        return RNFetchBlob.RCTContext.getFilesDir() + "/RNFetchBlobTmp_" + str;
    }

    static void o(String str, String str2, Promise promise) {
        try {
            HashMap map = new HashMap();
            map.put("md5", "MD5");
            map.put("sha1", "SHA-1");
            map.put("sha224", "SHA-224");
            map.put("sha256", "SHA-256");
            map.put("sha384", "SHA-384");
            map.put("sha512", "SHA-512");
            if (!map.containsKey(str2)) {
                promise.reject("EINVAL", "Invalid algorithm '" + str2 + "', must be one of md5, sha1, sha224, sha256, sha384, sha512");
                return;
            }
            File file = new File(str);
            if (file.isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory");
                return;
            }
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + str + "'");
                return;
            }
            MessageDigest messageDigest = MessageDigest.getInstance((String) map.get(str2));
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[1048576];
            if (file.length() != 0) {
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        messageDigest.update(bArr, 0, i10);
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : messageDigest.digest()) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            promise.resolve(sb2.toString());
        } catch (Exception e10) {
            e10.printStackTrace();
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    private static InputStream p(String str) {
        return str.startsWith("bundle-assets://") ? RNFetchBlob.RCTContext.getAssets().open(str.replace("bundle-assets://", "")) : new FileInputStream(new File(str));
    }

    static boolean q(String str) {
        return str != null && str.startsWith("bundle-assets://");
    }

    private static boolean r(String str) {
        if (!str.startsWith("bundle-assets://")) {
            return new File(str).exists();
        }
        try {
            RNFetchBlob.RCTContext.getAssets().open(str.replace("bundle-assets://", ""));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    static void s(String str, Promise promise) {
        try {
            String strW = w(str);
            File file = new File(strW);
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + strW + "'");
                return;
            }
            if (!file.isDirectory()) {
                promise.reject("ENOTDIR", "Not a directory '" + strW + "'");
                return;
            }
            String[] list = new File(strW).list();
            WritableArray writableArrayCreateArray = Arguments.createArray();
            for (String str2 : list) {
                writableArrayCreateArray.pushString(str2);
            }
            promise.resolve(writableArrayCreateArray);
        } catch (Exception e10) {
            e10.printStackTrace();
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    static void t(String str, Callback callback) {
        new a(callback).execute(w(str));
    }

    static void u(String str, Promise promise) {
        File file = new File(str);
        if (file.exists()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(file.isDirectory() ? "Folder" : "File");
            sb2.append(" '");
            sb2.append(str);
            sb2.append("' already exists");
            promise.reject("EEXIST", sb2.toString());
            return;
        }
        try {
            if (file.mkdirs()) {
                promise.resolve(Boolean.TRUE);
                return;
            }
            promise.reject("EUNSPECIFIED", "mkdir failed to create some or all directories in '" + str + "'");
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    static void v(String str, String str2, Callback callback) {
        File file = new File(str);
        if (!file.exists()) {
            callback.invoke("Source file at path `" + str + "` does not exist");
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 == -1) {
                    fileInputStream.close();
                    fileOutputStream.flush();
                    file.delete();
                    callback.invoke(new Object[0]);
                    return;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (FileNotFoundException unused) {
            callback.invoke("Source file not found.");
        } catch (Exception e10) {
            callback.invoke(e10.toString());
        }
    }

    static String w(String str) {
        if (str == null) {
            return null;
        }
        if (!str.matches("\\w+\\:.*")) {
            return str;
        }
        if (str.startsWith("file://")) {
            return str.replace("file://", "");
        }
        return str.startsWith("bundle-assets://") ? str : p268r3.a.c(RNFetchBlob.RCTContext, Uri.parse(str));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0045 A[Catch: Exception -> 0x003d, FileNotFoundException -> 0x0040, TryCatch #2 {FileNotFoundException -> 0x0040, Exception -> 0x003d, blocks: (B:7:0x000e, B:9:0x0014, B:18:0x007c, B:20:0x0099, B:40:0x00d8, B:41:0x00e2, B:42:0x00eb, B:44:0x00f2, B:45:0x00fa, B:46:0x00fe, B:27:0x00b3, B:30:0x00bd, B:33:0x00c7, B:15:0x0045, B:16:0x0061), top: B:54:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0061 A[Catch: Exception -> 0x003d, FileNotFoundException -> 0x0040, TryCatch #2 {FileNotFoundException -> 0x0040, Exception -> 0x003d, blocks: (B:7:0x000e, B:9:0x0014, B:18:0x007c, B:20:0x0099, B:40:0x00d8, B:41:0x00e2, B:42:0x00eb, B:44:0x00f2, B:45:0x00fa, B:46:0x00fe, B:27:0x00b3, B:30:0x00bd, B:33:0x00c7, B:15:0x0045, B:16:0x0061), top: B:54:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    static void x(String str, String str2, Promise promise) {
        int length;
        byte[] bArr;
        int i10;
        byte b10;
        String strW = w(str);
        if (strW != null) {
            str = strW;
        }
        if (strW != null) {
            try {
                if (strW.startsWith("bundle-assets://")) {
                    String strReplace = str.replace("bundle-assets://", "");
                    length = (int) RNFetchBlob.RCTContext.getAssets().openFd(strReplace).getLength();
                    bArr = new byte[length];
                    InputStream inputStreamOpen = RNFetchBlob.RCTContext.getAssets().open(strReplace);
                    i10 = inputStreamOpen.read(bArr, 0, length);
                    inputStreamOpen.close();
                } else if (strW == null) {
                    InputStream inputStreamOpenInputStream = RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(str));
                    length = inputStreamOpenInputStream.available();
                    bArr = new byte[length];
                    i10 = inputStreamOpenInputStream.read(bArr);
                    inputStreamOpenInputStream.close();
                } else {
                    File file = new File(str);
                    length = (int) file.length();
                    bArr = new byte[length];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    int i11 = fileInputStream.read(bArr);
                    fileInputStream.close();
                    i10 = i11;
                }
            } catch (FileNotFoundException e10) {
                String localizedMessage = e10.getLocalizedMessage();
                if (localizedMessage.contains("EISDIR")) {
                    promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory; " + localizedMessage);
                    return;
                }
                promise.reject("ENOENT", "No such file '" + str + "'; " + localizedMessage);
                return;
            } catch (Exception e11) {
                promise.reject("EUNSPECIFIED", e11.getLocalizedMessage());
                return;
            }
        } else if (strW == null) {
            InputStream inputStreamOpenInputStream2 = RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(str));
            length = inputStreamOpenInputStream2.available();
            bArr = new byte[length];
            i10 = inputStreamOpenInputStream2.read(bArr);
            inputStreamOpenInputStream2.close();
        } else {
            File file2 = new File(str);
            length = (int) file2.length();
            bArr = new byte[length];
            FileInputStream fileInputStream2 = new FileInputStream(file2);
            int i12 = fileInputStream2.read(bArr);
            fileInputStream2.close();
            i10 = i12;
        }
        if (i10 < length) {
            promise.reject("EUNSPECIFIED", "Read only " + i10 + " bytes of " + length);
            return;
        }
        String lowerCase = str2.toLowerCase();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -1396204209) {
            if (iHashCode != 3600241) {
                if (iHashCode == 93106001 && lowerCase.equals("ascii")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (lowerCase.equals("utf8")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
        } else if (lowerCase.equals("base64")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            promise.resolve(Base64.encodeToString(bArr, 2));
            return;
        }
        if (b10 != 1) {
            if (b10 != 2) {
                promise.resolve(new String(bArr));
                return;
            } else {
                promise.resolve(new String(bArr));
                return;
            }
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (byte b11 : bArr) {
            writableArrayCreateArray.pushInt(b11);
        }
        promise.resolve(writableArrayCreateArray);
    }

    static void z(ReadableArray readableArray, Callback callback) {
        new c(callback).execute(readableArray);
    }

    void A(String[] strArr, String[] strArr2, Callback callback) {
        try {
            MediaScannerConnection.scanFile(this.f22902a, strArr, strArr2, new b(callback));
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage(), null);
        }
    }

    void K(String str, String str2, boolean z10, Callback callback) {
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (file.exists()) {
                if (file.isDirectory()) {
                    callback.invoke("EISDIR", "Expecting a file but '" + str + "' is a directory");
                    return;
                }
            } else {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    callback.invoke("ENOTDIR", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    callback.invoke("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str, z10);
            this.f22904c = str2;
            String string = UUID.randomUUID().toString();
            f22901e.put(string, this);
            this.f22905d = fileOutputStream;
            callback.invoke(null, null, string);
        } catch (Exception e10) {
            callback.invoke("EUNSPECIFIED", "Failed to create write stream at path `" + str + "`; " + e10.getLocalizedMessage());
        }
    }

    void y(String str, String str2, int i10, int i11, String str3) {
        String strW = w(str);
        String str4 = strW != null ? strW : str;
        try {
            int i12 = str2.equalsIgnoreCase("base64") ? 4095 : 4096;
            if (i10 > 0) {
                i12 = i10;
            }
            InputStream inputStreamOpenInputStream = (strW == null || !str4.startsWith("bundle-assets://")) ? strW == null ? RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(str4)) : new FileInputStream(new File(str4)) : RNFetchBlob.RCTContext.getAssets().open(str4.replace("bundle-assets://", ""));
            byte[] bArr = new byte[i12];
            int i13 = -1;
            String str5 = "data";
            int i14 = 0;
            if (str2.equalsIgnoreCase("utf8")) {
                CharsetEncoder charsetEncoderNewEncoder = Charset.forName("UTF-8").newEncoder();
                while (true) {
                    int i15 = inputStreamOpenInputStream.read(bArr);
                    if (i15 == -1) {
                        break;
                    }
                    charsetEncoderNewEncoder.encode(ByteBuffer.wrap(bArr).asCharBuffer());
                    h(str3, "data", new String(bArr, i14, i15));
                    if (i11 > 0) {
                        SystemClock.sleep(i11);
                    }
                    i14 = 0;
                }
            } else {
                if (!str2.equalsIgnoreCase("ascii")) {
                    if (str2.equalsIgnoreCase("base64")) {
                        while (true) {
                            int i16 = inputStreamOpenInputStream.read(bArr);
                            if (i16 == i13) {
                                break;
                            }
                            if (i16 < i12) {
                                byte[] bArr2 = new byte[i16];
                                System.arraycopy(bArr, 0, bArr2, 0, i16);
                                h(str3, str5, Base64.encodeToString(bArr2, 2));
                            } else {
                                h(str3, str5, Base64.encodeToString(bArr, 2));
                            }
                            if (i11 > 0) {
                                SystemClock.sleep(i11);
                                str5 = str5;
                                i13 = -1;
                            }
                        }
                    } else {
                        i(str3, "error", "EINVAL", "Unrecognized encoding `" + str2 + "`, should be one of `base64`, `utf8`, `ascii`");
                    }
                    inputStreamOpenInputStream.close();
                }
                while (true) {
                    int i17 = inputStreamOpenInputStream.read(bArr);
                    if (i17 == -1) {
                        break;
                    }
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i18 = 0; i18 < i17; i18++) {
                        writableArrayCreateArray.pushInt(bArr[i18]);
                    }
                    g(str3, "data", writableArrayCreateArray);
                    if (i11 > 0) {
                        SystemClock.sleep(i11);
                    }
                }
            }
            h(str3, "end", "");
            inputStreamOpenInputStream.close();
        } catch (FileNotFoundException unused) {
            i(str3, "error", "ENOENT", "No such file '" + str4 + "'");
        } catch (Exception e10) {
            i(str3, "error", "EUNSPECIFIED", "Failed to convert data to " + str2 + " encoded string. This might be because this encoding cannot be used for this data.");
            e10.printStackTrace();
        }
    }
}
