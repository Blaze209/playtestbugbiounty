package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import app.notifee.core.event.BlockStateEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import p340w0.f;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f16215k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f16217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f16218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f16219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f16222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f16223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f16224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f16225j;

    static class a {
        static IconCompat a(Object obj) {
            f.g(obj);
            int iD = d(obj);
            if (iD == 2) {
                return IconCompat.k(null, c(obj), b(obj));
            }
            if (iD == 4) {
                return IconCompat.h(e(obj));
            }
            if (iD == 6) {
                return IconCompat.e(e(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f16217b = obj;
            return iconCompat;
        }

        static int b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        static String c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        static int d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            }
        }

        static Uri e(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        static Drawable f(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        static Icon g(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f16216a) {
                case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                    return (Icon) iconCompat.f16217b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f16217b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.n(), iconCompat.f16220e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f16217b, iconCompat.f16220e, iconCompat.f16221f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f16217b);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iconCreateWithBitmap = b.b((Bitmap) iconCompat.f16217b);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.q());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.q());
                        }
                        InputStream inputStreamR = iconCompat.r(context);
                        if (inputStreamR == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.q());
                        }
                        iconCreateWithBitmap = b.b(BitmapFactory.decodeStream(inputStreamR));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f16222g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f16223h;
            if (mode != IconCompat.f16215k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    static class b {
        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f16216a = -1;
        this.f16218c = null;
        this.f16219d = null;
        this.f16220e = 0;
        this.f16221f = 0;
        this.f16222g = null;
        this.f16223h = f16215k;
        this.f16224i = null;
    }

    public static IconCompat b(Icon icon) {
        return a.a(icon);
    }

    static Bitmap c(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat d(Bitmap bitmap) {
        p340w0.b.c(bitmap);
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.f16217b = bitmap;
        return iconCompat;
    }

    public static IconCompat e(Uri uri) {
        p340w0.b.c(uri);
        return f(uri.toString());
    }

    public static IconCompat f(String str) {
        p340w0.b.c(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f16217b = str;
        return iconCompat;
    }

    public static IconCompat g(Bitmap bitmap) {
        p340w0.b.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f16217b = bitmap;
        return iconCompat;
    }

    public static IconCompat h(Uri uri) {
        p340w0.b.c(uri);
        return i(uri.toString());
    }

    public static IconCompat i(String str) {
        p340w0.b.c(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f16217b = str;
        return iconCompat;
    }

    public static IconCompat j(Context context, int i10) {
        p340w0.b.c(context);
        return k(context.getResources(), context.getPackageName(), i10);
    }

    public static IconCompat k(Resources resources, String str, int i10) {
        p340w0.b.c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f16220e = i10;
        if (resources != null) {
            try {
                iconCompat.f16217b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f16217b = str;
        }
        iconCompat.f16225j = str;
        return iconCompat;
    }

    static Resources o(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", str), e10);
            return null;
        }
    }

    private static String y(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "BITMAP_MASKABLE";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public void a(Context context) {
        Object obj;
        if (this.f16216a != 2 || (obj = this.f16217b) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(":")) {
            String str2 = str.split(":", -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(":", -1)[0];
            if ("0_resource_name_obfuscated".equals(str4)) {
                Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                return;
            }
            String strN = n();
            int identifier = o(context, strN).getIdentifier(str4, str3, str5);
            if (this.f16220e != identifier) {
                Log.i("IconCompat", "Id has changed for " + strN + " " + str);
                this.f16220e = identifier;
            }
        }
    }

    public Bitmap l() {
        int i10 = this.f16216a;
        if (i10 == -1) {
            Object obj = this.f16217b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f16217b;
        }
        if (i10 == 5) {
            return c((Bitmap) this.f16217b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int m() {
        int i10 = this.f16216a;
        if (i10 == -1) {
            return a.b(this.f16217b);
        }
        if (i10 == 2) {
            return this.f16220e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String n() {
        int i10 = this.f16216a;
        if (i10 == -1) {
            return a.c(this.f16217b);
        }
        if (i10 == 2) {
            String str = this.f16225j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f16217b).split(":", -1)[0] : this.f16225j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int p() {
        int i10 = this.f16216a;
        return i10 == -1 ? a.d(this.f16217b) : i10;
    }

    public Uri q() {
        int i10 = this.f16216a;
        if (i10 == -1) {
            return a.e(this.f16217b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f16217b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream r(Context context) {
        Uri uriQ = q();
        String scheme = uriQ.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriQ);
            } catch (Exception e10) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriQ, e10);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f16217b));
        } catch (FileNotFoundException e11) {
            Log.w("IconCompat", "Unable to load image from path: " + uriQ, e11);
            return null;
        }
    }

    public Drawable s(Context context) {
        a(context);
        return a.f(x(context), context);
    }

    public void t() {
        this.f16223h = PorterDuff.Mode.valueOf(this.f16224i);
        switch (this.f16216a) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                Parcelable parcelable = this.f16219d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f16217b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                Parcelable parcelable2 = this.f16219d;
                if (parcelable2 != null) {
                    this.f16217b = parcelable2;
                    return;
                }
                byte[] bArr = this.f16218c;
                this.f16217b = bArr;
                this.f16216a = 3;
                this.f16220e = 0;
                this.f16221f = bArr.length;
                return;
            case 2:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                String str = new String(this.f16218c, Charset.forName("UTF-16"));
                this.f16217b = str;
                if (this.f16216a == 2 && this.f16225j == null) {
                    this.f16225j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f16217b = this.f16218c;
                return;
        }
    }

    public String toString() {
        if (this.f16216a == -1) {
            return String.valueOf(this.f16217b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(y(this.f16216a));
        switch (this.f16216a) {
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f16217b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f16217b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f16225j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(m())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f16220e);
                if (this.f16221f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f16221f);
                }
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                sb2.append(" uri=");
                sb2.append(this.f16217b);
                break;
        }
        if (this.f16222g != null) {
            sb2.append(" tint=");
            sb2.append(this.f16222g);
        }
        if (this.f16223h != f16215k) {
            sb2.append(" mode=");
            sb2.append(this.f16223h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void u(boolean z10) {
        this.f16224i = this.f16223h.name();
        switch (this.f16216a) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f16219d = (Parcelable) this.f16217b;
                return;
            case 0:
            default:
                return;
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                if (!z10) {
                    this.f16219d = (Parcelable) this.f16217b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f16217b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f16218c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f16218c = ((String) this.f16217b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f16218c = (byte[]) this.f16217b;
                return;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                this.f16218c = this.f16217b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Bundle v() {
        Bundle bundle = new Bundle();
        switch (this.f16216a) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                bundle.putParcelable("obj", (Parcelable) this.f16217b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                bundle.putParcelable("obj", (Bitmap) this.f16217b);
                break;
            case 2:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                bundle.putString("obj", (String) this.f16217b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f16217b);
                break;
        }
        bundle.putInt("type", this.f16216a);
        bundle.putInt("int1", this.f16220e);
        bundle.putInt("int2", this.f16221f);
        bundle.putString("string1", this.f16225j);
        ColorStateList colorStateList = this.f16222g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f16223h;
        if (mode != f16215k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @Deprecated
    public Icon w() {
        return x(null);
    }

    public Icon x(Context context) {
        return a.g(this, context);
    }

    IconCompat(int i10) {
        this.f16218c = null;
        this.f16219d = null;
        this.f16220e = 0;
        this.f16221f = 0;
        this.f16222g = null;
        this.f16223h = f16215k;
        this.f16224i = null;
        this.f16216a = i10;
    }
}
