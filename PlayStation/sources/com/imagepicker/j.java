package com.imagepicker;

import android.app.Activity;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.reactnativecommunity.clipboard.ClipboardModule;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f29169a = "rn_image_picker_lib_temp_";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f29170b = "camera_unavailable";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f29171c = "permission";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f29172d = "others";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f29173e = "photo";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f29174f = "video";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f29175g = "This library does not require Manifest.permission.CAMERA, if you add this permission in manifest then you have to obtain the same.";

    public static boolean A(Context context, Activity activity) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            return strArr == null || !Arrays.asList(strArr).contains("android.permission.CAMERA") || androidx.core.content.b.a(activity, "android.permission.CAMERA") == 0;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return true;
        }
    }

    static boolean B(String str, Uri uri, Context context) {
        String strS = s(uri, context);
        if (strS != null) {
            return strS.contains(str);
        }
        return false;
    }

    static boolean C(Uri uri, Context context) {
        return B("image/", uri, context);
    }

    static boolean D(int i10) {
        switch (i10) {
            case 13001:
            case 13002:
            case 13003:
                return true;
            default:
                return false;
        }
    }

    static boolean E(Uri uri, Context context) {
        return B("video/", uri, context);
    }

    private static boolean F(String str) {
        return str.equals(String.valueOf(6)) || str.equals(String.valueOf(8));
    }

    public static Uri G(Uri uri, Context context, h hVar) {
        try {
            int[] iArrQ = q(uri, context);
            if (!K(iArrQ[0], iArrQ[1], hVar)) {
                return uri;
            }
            int[] iArrP = p(iArrQ[0], iArrQ[1], hVar);
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                String strS = s(uri, context);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                String strU = u(uri, context);
                Bitmap bitmapCreateScaledBitmap = F(strU) ? Bitmap.createScaledBitmap(bitmapDecodeStream, iArrP[1], iArrP[0], true) : Bitmap.createScaledBitmap(bitmapDecodeStream, iArrP[0], iArrP[1], true);
                File fileC = c(context, o(strS));
                OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(Uri.fromFile(fileC));
                try {
                    bitmapCreateScaledBitmap.compress(h(strS), hVar.f29162e, outputStreamOpenOutputStream);
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                    J(fileC, strU, context);
                    e(uri);
                    Uri uriFromFile = Uri.fromFile(fileC);
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    return uriFromFile;
                } catch (Throwable th) {
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return uri;
        }
    }

    public static void H(Uri uri, Context context, String str) {
        Uri uriInsert;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        if (str.equals("video")) {
            contentValues.put("_display_name", UUID.randomUUID().toString());
            contentValues.put("mime_type", contentResolver.getType(uri));
            uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        } else {
            contentValues.put("_display_name", UUID.randomUUID().toString());
            contentValues.put("mime_type", contentResolver.getType(uri));
            uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
        b(uri, uriInsert, contentResolver);
    }

    public static void I(Intent intent) {
        intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
        intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
    }

    static void J(File file, String str, Context context) throws Throwable {
        if (str.equals(String.valueOf(1)) || str.equals(String.valueOf(0))) {
            return;
        }
        androidx.exifinterface.media.a aVar = new androidx.exifinterface.media.a(file);
        aVar.d0("Orientation", str);
        aVar.Y();
    }

    static boolean K(int i10, int i11, h hVar) {
        int i12 = hVar.f29163f;
        if ((i12 == 0 || hVar.f29164g == 0) && hVar.f29162e == 100) {
            return false;
        }
        return i12 < i10 || hVar.f29164g < i11 || hVar.f29162e != 100;
    }

    static List<Uri> a(Intent intent) {
        if (intent.getClipData() == null) {
            return Collections.singletonList(intent.getData());
        }
        ClipData clipData = intent.getClipData();
        ArrayList arrayList = new ArrayList(clipData.getItemCount());
        for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
            arrayList.add(clipData.getItemAt(i10).getUri());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void b(Uri uri, Uri uri2, ContentResolver contentResolver) {
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri2);
            try {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = inputStreamOpenInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        } else {
                            outputStreamOpenOutputStream.write(bArr, 0, i10);
                        }
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                    inputStreamOpenInputStream.close();
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                } catch (Throwable th2) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
                throw th4;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public static File c(Context context, String str) {
        try {
            File file = new File(context.getCacheDir(), f29169a + UUID.randomUUID() + "." + str);
            file.createNewFile();
            return file;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static Uri d(File file, Context context) {
        return androidx.core.content.c.h(context, context.getApplicationContext().getPackageName() + ".imagepickerprovider", file);
    }

    static void e(Uri uri) {
        new File(uri.getPath()).delete();
    }

    public static Uri f(Uri uri, Context context) {
        String string;
        int iLastIndexOf;
        if (uri == null) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        String strO = o(contentResolver.getType(uri));
        if (strO == null) {
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            if (cursorQuery.moveToFirst() && (iLastIndexOf = (string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"))).lastIndexOf(46)) != -1) {
                strO = string.substring(iLastIndexOf + 1);
            }
        }
        Uri uriFromFile = Uri.fromFile(c(context, strO));
        b(uri, uriFromFile, contentResolver);
        return uriFromFile;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static String g(Uri uri, Context context) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = inputStreamOpenInputStream.read(bArr);
                        if (i10 == -1) {
                            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                            byteArrayOutputStream.close();
                            inputStreamOpenInputStream.close();
                            return strEncodeToString;
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                throw th4;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    static Bitmap.CompressFormat h(String str) {
        str.hashCode();
        if (str.equals(ClipboardModule.MIMETYPE_JPEG)) {
            return Bitmap.CompressFormat.JPEG;
        }
        return !str.equals(ClipboardModule.MIMETYPE_PNG) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
    }

    static ReadableMap i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("didCancel", true);
        return writableMapCreateMap;
    }

    static ReadableMap j(String str, String str2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("errorCode", str);
        if (str2 != null) {
            writableMapCreateMap.putString("errorMessage", str2);
        }
        return writableMapCreateMap;
    }

    static String k(Uri uri, Context context) {
        if (uri.getScheme().equals("file")) {
            return uri.getLastPathSegment();
        }
        return uri.getScheme().equals("content") ? l(uri, context) : "Unknown";
    }

    private static String l(Uri uri, Context context) {
        Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
        String lastPathSegment = uri.getLastPathSegment();
        try {
            if (cursorQuery.moveToFirst()) {
                lastPathSegment = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            }
            return lastPathSegment;
        } finally {
            cursorQuery.close();
        }
    }

    private static String m(Uri uri, Context context) {
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        try {
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex == -1) {
                cursorQuery.close();
                return null;
            }
            cursorQuery.moveToFirst();
            String string = cursorQuery.getString(columnIndex);
            cursorQuery.close();
            return string;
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
    }

    static double n(Uri uri, Context context) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                double statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                parcelFileDescriptorOpenFileDescriptor.close();
                return statSize;
            } catch (Throwable th) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0.0d;
        }
    }

    static String o(String str) {
        if (str == null) {
            return "jpg";
        }
        switch (str) {
            case "image/jpeg":
                return "jpg";
            case "image/gif":
                return "gif";
            case "image/png":
                return "png";
            default:
                return MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        }
    }

    static int[] p(int i10, int i11, h hVar) {
        int i12;
        int i13 = hVar.f29163f;
        if (i13 == 0 || (i12 = hVar.f29164g) == 0) {
            return new int[]{i10, i11};
        }
        if (i13 < i10) {
            i11 = (int) ((i13 / i10) * i11);
            i10 = i13;
        }
        if (i12 < i11) {
            i10 = (int) ((i12 / i11) * i10);
        } else {
            i12 = i11;
        }
        return new int[]{i10, i12};
    }

    public static int[] q(Uri uri, Context context) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                String strU = u(uri, context);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (F(strU)) {
                    int[] iArr = {options.outHeight, options.outWidth};
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    return iArr;
                }
                int[] iArr2 = {options.outWidth, options.outHeight};
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return iArr2;
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return new int[]{0, 0};
        }
    }

    static ReadableMap r(Uri uri, Uri uri2, h hVar, Context context) {
        b bVar = new b(uri2, context);
        int[] iArrQ = q(uri2, context);
        String strK = k(uri, context);
        String strV = v(uri, context);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", uri2.toString());
        writableMapCreateMap.putDouble("fileSize", n(uri2, context));
        writableMapCreateMap.putString("fileName", strK);
        writableMapCreateMap.putInt(Snapshot.WIDTH, iArrQ[0]);
        writableMapCreateMap.putInt(Snapshot.HEIGHT, iArrQ[1]);
        writableMapCreateMap.putString("type", s(uri2, context));
        writableMapCreateMap.putString("originalPath", strV);
        if (hVar.f29159b.booleanValue()) {
            writableMapCreateMap.putString("base64", g(uri2, context));
        }
        if (hVar.f29160c.booleanValue()) {
            writableMapCreateMap.putString("timestamp", bVar.b());
            writableMapCreateMap.putString("id", strK);
        }
        return writableMapCreateMap;
    }

    static String s(Uri uri, Context context) {
        if (uri.getScheme().equals("file")) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()));
        }
        if (!uri.getScheme().equals("content")) {
            return "Unknown";
        }
        String type = context.getContentResolver().getType(uri);
        return i.a(type) ? t(uri, context) : type;
    }

    static String t(Uri uri, Context context) {
        String strL = l(uri, context);
        int iLastIndexOf = strL.lastIndexOf(46);
        return iLastIndexOf != -1 ? strL.substring(iLastIndexOf + 1) : "Unknown";
    }

    static String u(Uri uri, Context context) {
        return new androidx.exifinterface.media.a(context.getContentResolver().openInputStream(uri)).g("Orientation");
    }

    static String v(Uri uri, Context context) {
        if (!uri.getScheme().contains("content")) {
            return uri.toString();
        }
        String strM = m(uri, context);
        f(uri, context);
        return strM;
    }

    static ReadableMap w(List<Uri> list, h hVar, Context context) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = list.get(i10);
            Uri uriF = uri.getScheme().contains("content") ? f(uri, context) : uri;
            if (C(uri, context)) {
                writableArrayCreateArray.pushMap(r(uri, G(uriF, context, hVar), hVar, context));
            } else {
                if (!E(uri, context)) {
                    throw new RuntimeException("Unsupported file type");
                }
                if (uri.getScheme().contains("content")) {
                    uriF = f(uri, context);
                }
                writableArrayCreateArray.pushMap(x(uri, uriF, hVar, context));
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putArray("assets", writableArrayCreateArray);
        return writableMapCreateMap;
    }

    static ReadableMap x(Uri uri, Uri uri2, h hVar, Context context) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        k kVar = new k(uri2, context);
        String strK = k(uri, context);
        String strV = v(uri, context);
        writableMapCreateMap.putString("uri", uri2.toString());
        writableMapCreateMap.putDouble("fileSize", n(uri2, context));
        writableMapCreateMap.putInt("duration", kVar.d());
        writableMapCreateMap.putInt("bitrate", kVar.b());
        writableMapCreateMap.putString("fileName", strK);
        writableMapCreateMap.putString("type", s(uri2, context));
        writableMapCreateMap.putInt(Snapshot.WIDTH, kVar.f());
        writableMapCreateMap.putInt(Snapshot.HEIGHT, kVar.e());
        writableMapCreateMap.putString("originalPath", strV);
        if (hVar.f29160c.booleanValue()) {
            writableMapCreateMap.putString("timestamp", kVar.c());
            writableMapCreateMap.putString("id", strK);
        }
        return writableMapCreateMap;
    }

    static boolean y(Activity activity) {
        return androidx.core.content.b.a(activity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static boolean z(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera") || context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
    }
}
