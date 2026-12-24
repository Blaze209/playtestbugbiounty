package com.facebook.react.views.image;

import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p105g5.r;

/* JADX INFO: compiled from: ImageResizeMode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/views/image/d;", "", "<init>", "()V", "", "resizeModeValue", "Lg5/r;", "c", "(Ljava/lang/String;)Lg5/r;", "Landroid/graphics/Shader$TileMode;", "d", "(Ljava/lang/String;)Landroid/graphics/Shader$TileMode;", "b", "()Lg5/r;", "a", "()Landroid/graphics/Shader$TileMode;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f25605a = new d();

    private d() {
    }

    public static final Shader.TileMode a() {
        return Shader.TileMode.CLAMP;
    }

    public static final r b() {
        r CENTER_CROP = r.f34041i;
        l.f(CENTER_CROP, "CENTER_CROP");
        return CENTER_CROP;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final r c(String resizeModeValue) {
        if (resizeModeValue != null) {
            switch (resizeModeValue.hashCode()) {
                case -1881872635:
                    if (resizeModeValue.equals("stretch")) {
                        r FIT_XY = r.f34033a;
                        l.f(FIT_XY, "FIT_XY");
                        return FIT_XY;
                    }
                    break;
                case -1364013995:
                    if (resizeModeValue.equals("center")) {
                        r CENTER_INSIDE = r.f34040h;
                        l.f(CENTER_INSIDE, "CENTER_INSIDE");
                        return CENTER_INSIDE;
                    }
                    break;
                case -934531685:
                    if (resizeModeValue.equals("repeat")) {
                        return i.INSTANCE.a();
                    }
                    break;
                case 3387192:
                    if (resizeModeValue.equals("none")) {
                        return i.INSTANCE.a();
                    }
                    break;
                case 94852023:
                    if (resizeModeValue.equals("cover")) {
                        r CENTER_CROP = r.f34041i;
                        l.f(CENTER_CROP, "CENTER_CROP");
                        return CENTER_CROP;
                    }
                    break;
                case 951526612:
                    if (resizeModeValue.equals("contain")) {
                        r FIT_CENTER = r.f34037e;
                        l.f(FIT_CENTER, "FIT_CENTER");
                        return FIT_CENTER;
                    }
                    break;
            }
        }
        if (resizeModeValue != null) {
            M4.a.J("ReactNative", "Invalid resize mode: '" + resizeModeValue + "'");
        }
        return b();
    }

    public static final Shader.TileMode d(String resizeModeValue) {
        if (l.c("contain", resizeModeValue) || l.c("cover", resizeModeValue) || l.c("stretch", resizeModeValue) || l.c("center", resizeModeValue) || l.c("none", resizeModeValue)) {
            return Shader.TileMode.CLAMP;
        }
        if (l.c("repeat", resizeModeValue)) {
            return Shader.TileMode.REPEAT;
        }
        if (resizeModeValue != null) {
            M4.a.J("ReactNative", "Invalid resize mode: '" + resizeModeValue + "'");
        }
        return a();
    }
}
