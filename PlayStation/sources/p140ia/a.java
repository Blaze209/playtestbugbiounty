package p140ia;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.format.DateFormat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: compiled from: EditImage.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private WritableMap c(Context context, Bitmap.CompressFormat compressFormat, String str) throws IOException {
        Bitmap bitmapA = p155ja.a.a(context, Uri.parse(str));
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", str);
        writableMapCreateMap.putInt(Snapshot.WIDTH, bitmapA.getWidth());
        writableMapCreateMap.putInt(Snapshot.HEIGHT, bitmapA.getHeight());
        writableMapCreateMap.putString("imageType", compressFormat.name().toLowerCase());
        return writableMapCreateMap;
    }

    private WritableMap d(Bitmap.CompressFormat compressFormat, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", str);
        writableMapCreateMap.putString("imageType", compressFormat.name().toLowerCase());
        return writableMapCreateMap;
    }

    private File e(Context context, Bitmap.CompressFormat compressFormat, int i10) throws Exception {
        if (context == null) {
            throw new Exception("context nothing.");
        }
        File file = new File(context.getFilesDir().getAbsolutePath() + "/message/image");
        String str = DateFormat.format("yyyyMMdd_HHmmssmm", Calendar.getInstance()).toString() + "_" + i10;
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new Exception("messageDir.mkdirs() error");
        }
        return new File(file, str + "." + compressFormat.toString());
    }

    public WritableArray a(Context context, ReadableArray readableArray) throws Exception {
        if (context == null) {
            throw new Exception("context nothing.");
        }
        if (readableArray == null || readableArray.size() < 1) {
            throw new FileNotFoundException("No Image Path.");
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            String string = readableArray.getString(i10);
            if (string == null || string.length() < 1) {
                throw new FileNotFoundException("Image Path is empty.");
            }
            Uri uri = Uri.parse(string);
            Bitmap bitmapA = p155ja.a.a(context, uri);
            Bitmap.CompressFormat compressFormatB = p155ja.a.b(context, uri);
            if (compressFormatB == null) {
                throw new Exception("CompressFormat get failed");
            }
            File fileE = e(context, compressFormatB, i10);
            if (!p155ja.a.e(bitmapA, compressFormatB, fileE)) {
                throw new Exception("Resize image failed");
            }
            writableArrayCreateArray.pushMap(c(context, compressFormatB, "file://" + fileE.getPath()));
        }
        return writableArrayCreateArray;
    }

    public WritableMap b(Context context, String str) throws Exception {
        if (context == null) {
            throw new Exception("context nothing.");
        }
        if (str == null || str.length() < 1) {
            throw new FileNotFoundException("Image Path is failed.");
        }
        Uri uri = Uri.parse(str);
        Bitmap bitmapA = p155ja.a.a(context, uri);
        Bitmap.CompressFormat compressFormatB = p155ja.a.b(context, uri);
        if (compressFormatB == null) {
            throw new Exception("CompressFormat get failed");
        }
        File fileE = e(context, compressFormatB, 0);
        if (!p155ja.a.d(bitmapA, compressFormatB, fileE)) {
            throw new Exception("Trim image failed");
        }
        return d(compressFormatB, "file://" + fileE.getPath());
    }
}
