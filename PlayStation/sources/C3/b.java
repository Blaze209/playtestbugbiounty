package C3;

import K3.d;
import K3.j;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.Map;
import p358x3.InterfaceC3288c;
import p358x3.O;

/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f1273d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, O> f1276c;

    public b(Drawable.Callback callback, String str, InterfaceC3288c interfaceC3288c, Map<String, O> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f1275b = str;
        } else {
            this.f1275b = str + '/';
        }
        this.f1276c = map;
        d(interfaceC3288c);
        if (callback instanceof View) {
            this.f1274a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f1274a = null;
        }
    }

    private Bitmap c(String str, Bitmap bitmap) {
        synchronized (f1273d) {
            this.f1276c.get(str).g(bitmap);
        }
        return bitmap;
    }

    public Bitmap a(String str) {
        O o10 = this.f1276c.get(str);
        if (o10 == null) {
            return null;
        }
        Bitmap bitmapB = o10.b();
        if (bitmapB != null) {
            return bitmapB;
        }
        Context context = this.f1274a;
        if (context == null) {
            return null;
        }
        String strC = o10.c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                return c(str, j.m(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), o10.f(), o10.d()));
            } catch (IllegalArgumentException e10) {
                d.d("data URL did not have correct base64 format.", e10);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f1275b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f1275b + strC), null, options);
                if (bitmapDecodeStream != null) {
                    return c(str, j.m(bitmapDecodeStream, o10.f(), o10.d()));
                }
                d.c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e11) {
                d.d("Unable to decode image `" + str + "`.", e11);
                return null;
            }
        } catch (IOException e12) {
            d.d("Unable to open asset.", e12);
            return null;
        }
    }

    public boolean b(Context context) {
        if (context == null) {
            return this.f1274a == null;
        }
        if (this.f1274a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f1274a;
    }

    public void d(InterfaceC3288c interfaceC3288c) {
    }
}
