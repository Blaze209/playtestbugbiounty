package com.imagepicker;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: ImageMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends g {
    public b(Uri uri, Context context) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                String strG = new androidx.exifinterface.media.a(inputStreamOpenInputStream).g("DateTime");
                if (strG != null) {
                    this.f29155a = a(strG, "yyyy:MM:dd HH:mm:ss");
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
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
        } catch (Exception e10) {
            Log.e("RNIP", "Could not load image metadata: " + e10.getMessage());
        }
    }

    public String b() {
        return this.f29155a;
    }
}
