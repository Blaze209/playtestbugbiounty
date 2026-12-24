package p155ja;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: BitmapUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static Bitmap a(Context context, Uri uri) throws IOException {
        try {
            return f(MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri), c(context, uri));
        } catch (IOException unused) {
            throw new IOException("getBitmap error.");
        }
    }

    public static Bitmap.CompressFormat b(Context context, Uri uri) {
        if (context == null || Be.a.a(uri.toString())) {
            return null;
        }
        String extensionFromMimeType = Objects.equals(uri.getScheme(), "content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
        if (extensionFromMimeType == null) {
            return Bitmap.CompressFormat.JPEG;
        }
        return "png".equals(extensionFromMimeType.toLowerCase(Locale.ENGLISH)) ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    private static int c(Context context, Uri uri) {
        if (context != null && !Be.a.a(uri.toString())) {
            try {
                int i10 = new androidx.exifinterface.media.a(new BufferedInputStream(context.getContentResolver().openInputStream(uri))).i("Orientation", 1);
                if (i10 == 3) {
                    return 180;
                }
                if (i10 != 6) {
                    return i10 != 8 ? 0 : 270;
                }
                return 90;
            } catch (IOException unused) {
            }
        }
        return -1;
    }

    public static boolean d(Bitmap bitmap, Bitmap.CompressFormat compressFormat, File file) throws Throwable {
        int height;
        int width;
        boolean z10 = false;
        if (bitmap == null) {
            return false;
        }
        double height2 = 160.0d / ((double) (bitmap.getWidth() >= bitmap.getHeight() ? bitmap.getHeight() : bitmap.getWidth()));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((double) bitmap.getWidth()) * height2), (int) (((double) bitmap.getHeight()) * height2), true);
        if (bitmapCreateScaledBitmap.getWidth() >= bitmapCreateScaledBitmap.getHeight()) {
            width = (bitmapCreateScaledBitmap.getWidth() - bitmapCreateScaledBitmap.getHeight()) / 2;
            height = 0;
        } else {
            height = (bitmapCreateScaledBitmap.getHeight() - bitmapCreateScaledBitmap.getWidth()) / 2;
            width = 0;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, width, height, 160, 160);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    bitmapCreateBitmap.compress(compressFormat, 100, fileOutputStream2);
                    fileOutputStream2.close();
                    z10 = true;
                } catch (IOException | SecurityException unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return z10;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        } catch (IOException | SecurityException unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        return z10;
    }

    public static boolean e(Bitmap bitmap, Bitmap.CompressFormat compressFormat, File file) throws Throwable {
        double d10;
        int height;
        if (bitmap == null) {
            return false;
        }
        int[] iArr = {768, 640, 512, 256, 128};
        boolean z10 = true;
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = iArr[i10];
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                d10 = i11;
                height = bitmap.getWidth();
            } else {
                d10 = i11;
                height = bitmap.getHeight();
            }
            double d11 = d10 / ((double) height);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((double) bitmap.getWidth()) * d11), (int) (((double) bitmap.getHeight()) * d11), true);
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    bitmapCreateScaledBitmap.compress(compressFormat, 100, fileOutputStream2);
                    fileOutputStream2.close();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                        z10 = false;
                    }
                } catch (IOException | SecurityException unused2) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    z10 = false;
                    if (file.length() < 1048576) {
                        break;
                    }
                    break;
                    return z10;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException | SecurityException unused4) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (file.length() < 1048576 || !z10) {
                break;
                break;
            }
        }
        return z10;
    }

    private static Bitmap f(Bitmap bitmap, int i10) {
        if (bitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        if (i10 == 0) {
            return bitmap;
        }
        matrix.reset();
        matrix.postRotate(i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
