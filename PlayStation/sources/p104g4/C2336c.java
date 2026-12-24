package p104g4;

import X3.c;
import X3.h;
import X3.i;
import X3.l;
import Z3.v;
import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p007a4.b;
import p284s4.f;
import p284s4.k;

/* JADX INFO: renamed from: g4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class C2336c implements l<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h<Integer> f33822b = h.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h<Bitmap.CompressFormat> f33823c = h.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f33824a;

    public C2336c(b bVar) {
        this.f33824a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, i iVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) iVar.c(f33823c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // X3.l
    public c a(i iVar) {
        return c.TRANSFORMED;
    }

    @Override // X3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(v<Bitmap> vVar, File file, i iVar) {
        boolean z10;
        Bitmap bitmap = vVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, iVar);
        p299t4.b.c("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = f.b();
            int iIntValue = ((Integer) iVar.c(f33822b)).intValue();
            OutputStream cVar = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar = this.f33824a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f33824a) : fileOutputStream;
                        bitmap.compress(compressFormatD, iIntValue, cVar);
                        cVar.close();
                        try {
                            cVar.close();
                        } catch (IOException unused) {
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        e = e10;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z10 = false;
                    } catch (Throwable th) {
                        th = th;
                        cVar = fileOutputStream;
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                e = e11;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + k.h(bitmap) + " in " + f.a(jB) + ", options format: " + iVar.c(f33823c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            p299t4.b.d();
            return z10;
        } catch (Throwable th3) {
            p299t4.b.d();
            throw th3;
        }
    }
}
