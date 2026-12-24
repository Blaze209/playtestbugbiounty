package com.sony.sie.metropolis.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: ThumbnailImageCreator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000fJ;\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J)\u0010!\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b!\u0010 J)\u0010#\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b#\u0010 ¨\u0006&"}, d2 = {"Lcom/sony/sie/metropolis/image/ThumbnailImageCreator;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactApplicationContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Landroid/content/Context;", "context", "", "path", "", "defaultId", "Landroid/graphics/Bitmap;", "createBitmap", "(Landroid/content/Context;Ljava/lang/String;I)Landroid/graphics/Bitmap;", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "id", "backgroundColor", "", "padding", "createBitmapFromResource", "(Landroid/content/Context;ILjava/lang/Integer;Ljava/lang/Double;)Landroid/graphics/Bitmap;", "bitmap", "save", "(Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/lang/String;", "getName", "()Ljava/lang/String;", "uri", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lqc/E;", "createAvatarImage", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "createGameImage", "resourceName", "createLocalImage", "Companion", "a", "app_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ThumbnailImageCreator extends ReactContextBaseJavaModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.sony.sie.metropolis.image.ThumbnailImageCreator$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThumbnailImageCreator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/sony/sie/metropolis/image/ThumbnailImageCreator$a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "a", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "app_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bitmap a(Bitmap bitmap) {
            Bitmap bitmapCreateBitmap;
            Rect rect;
            float f10;
            Rect rect2;
            l.g(bitmap, "bitmap");
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > height) {
                bitmapCreateBitmap = Bitmap.createBitmap(height, height, Bitmap.Config.ARGB_8888);
                int i10 = (width - height) / 2;
                rect = new Rect(i10, 0, i10 + height, height);
                rect2 = new Rect(0, 0, height, height);
                f10 = height / 2;
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
                int i11 = (height - width) / 2;
                rect = new Rect(0, i11, width, i11 + width);
                f10 = width / 2;
                rect2 = new Rect(0, 0, width, width);
            }
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(-1);
            canvas.drawCircle(f10, f10, f10, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            bitmap.recycle();
            return bitmapCreateBitmap;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbnailImageCreator(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        l.g(reactApplicationContext, "reactApplicationContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E createAvatarImage$lambda$0(ThumbnailImageCreator thumbnailImageCreator, String str, Promise promise, String str2) {
        ReactApplicationContext reactApplicationContext = thumbnailImageCreator.getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        Bitmap bitmapCreateBitmap = thumbnailImageCreator.createBitmap(reactApplicationContext, str, La.b.f5638b);
        if (bitmapCreateBitmap == null) {
            promise.reject(new Exception("can not create image: " + str));
            return E.f45250a;
        }
        Bitmap bitmapA = INSTANCE.a(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
        ReactApplicationContext reactApplicationContext2 = thumbnailImageCreator.getReactApplicationContext();
        l.f(reactApplicationContext2, "getReactApplicationContext(...)");
        thumbnailImageCreator.save(reactApplicationContext2, bitmapA, str2);
        bitmapA.recycle();
        promise.resolve(str2);
        return E.f45250a;
    }

    private final Bitmap createBitmap(Context context, String path, int defaultId) {
        Bitmap bitmapCreateBitmap;
        if (path != null && (bitmapCreateBitmap = createBitmap(path)) != null) {
            return bitmapCreateBitmap;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        return createBitmapFromResource(reactApplicationContext, defaultId, -1, Double.valueOf(0.1d));
    }

    private final Bitmap createBitmapFromResource(Context context, int id2, Integer backgroundColor, Double padding) {
        Drawable drawableE = androidx.core.content.b.e(context, id2);
        if (drawableE == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableE.getIntrinsicWidth(), drawableE.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        l.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (backgroundColor != null) {
            canvas.drawColor(backgroundColor.intValue());
        }
        int width = padding != null ? (int) (((double) canvas.getWidth()) * padding.doubleValue()) : 0;
        int height = padding != null ? (int) (((double) canvas.getHeight()) * padding.doubleValue()) : 0;
        drawableE.setBounds(width, height, canvas.getWidth() - width, canvas.getHeight() - height);
        drawableE.draw(canvas);
        return bitmapCreateBitmap;
    }

    static /* synthetic */ Bitmap createBitmapFromResource$default(ThumbnailImageCreator thumbnailImageCreator, Context context, int i10, Integer num, Double d10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        if ((i11 & 8) != 0) {
            d10 = null;
        }
        return thumbnailImageCreator.createBitmapFromResource(context, i10, num, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E createGameImage$lambda$1(ThumbnailImageCreator thumbnailImageCreator, String str, Promise promise, String str2) {
        ReactApplicationContext reactApplicationContext = thumbnailImageCreator.getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        Bitmap bitmapCreateBitmap = thumbnailImageCreator.createBitmap(reactApplicationContext, str, La.b.f5637a);
        if (bitmapCreateBitmap == null) {
            promise.reject(new Exception("can not create image: " + str));
            return E.f45250a;
        }
        ReactApplicationContext reactApplicationContext2 = thumbnailImageCreator.getReactApplicationContext();
        l.f(reactApplicationContext2, "getReactApplicationContext(...)");
        thumbnailImageCreator.save(reactApplicationContext2, bitmapCreateBitmap, str2);
        bitmapCreateBitmap.recycle();
        promise.resolve(str2);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E createLocalImage$lambda$2(ThumbnailImageCreator thumbnailImageCreator, String str, Promise promise, String str2) {
        int identifier = thumbnailImageCreator.getReactApplicationContext().getResources().getIdentifier(str, "drawable", thumbnailImageCreator.getReactApplicationContext().getPackageName());
        if (identifier == 0) {
            promise.reject(new Exception("Invalid resourceName: " + str));
            return E.f45250a;
        }
        ReactApplicationContext reactApplicationContext = thumbnailImageCreator.getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        Bitmap bitmapCreateBitmapFromResource$default = createBitmapFromResource$default(thumbnailImageCreator, reactApplicationContext, identifier, null, null, 12, null);
        if (bitmapCreateBitmapFromResource$default == null) {
            promise.reject(new Exception("can not create image: " + str));
            return E.f45250a;
        }
        ReactApplicationContext reactApplicationContext2 = thumbnailImageCreator.getReactApplicationContext();
        l.f(reactApplicationContext2, "getReactApplicationContext(...)");
        thumbnailImageCreator.save(reactApplicationContext2, bitmapCreateBitmapFromResource$default, str2);
        bitmapCreateBitmapFromResource$default.recycle();
        promise.resolve(str2);
        return E.f45250a;
    }

    private final String save(Context context, Bitmap bitmap, String path) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                Cc.a.a(fileOutputStream, null);
                return path;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @ReactMethod
    public final void createAvatarImage(final String uri, final String path, final Promise promise) {
        l.g(path, "path");
        l.g(promise, "promise");
        p337vc.a.b(false, false, null, null, 0, new Fc.a() { // from class: com.sony.sie.metropolis.image.a
            @Override // Fc.a
            public final Object invoke() {
                return ThumbnailImageCreator.createAvatarImage$lambda$0(this.f29968q, uri, promise, path);
            }
        }, 31, null);
    }

    @ReactMethod
    public final void createGameImage(final String uri, final String path, final Promise promise) {
        l.g(path, "path");
        l.g(promise, "promise");
        p337vc.a.b(false, false, null, null, 0, new Fc.a() { // from class: com.sony.sie.metropolis.image.b
            @Override // Fc.a
            public final Object invoke() {
                return ThumbnailImageCreator.createGameImage$lambda$1(this.f29972q, uri, promise, path);
            }
        }, 31, null);
    }

    @ReactMethod
    public final void createLocalImage(final String resourceName, final String path, final Promise promise) {
        l.g(path, "path");
        l.g(promise, "promise");
        p337vc.a.b(false, false, null, null, 0, new Fc.a() { // from class: com.sony.sie.metropolis.image.c
            @Override // Fc.a
            public final Object invoke() {
                return ThumbnailImageCreator.createLocalImage$lambda$2(this.f29976q, resourceName, promise, path);
            }
        }, 31, null);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ThumbnailImageCreator";
    }

    private final Bitmap createBitmap(String path) {
        try {
            return BitmapFactory.decodeStream(new URL(path).openConnection().getInputStream());
        } catch (IOException unused) {
            return null;
        }
    }
}
