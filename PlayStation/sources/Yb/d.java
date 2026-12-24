package Yb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SystemDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "context", "", "iconName", "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    public static final Drawable a(Context context, String str) {
        l.g(context, "context");
        if (str == null) {
            return null;
        }
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        if (identifier > 0) {
            return p083f.a.b(context, identifier);
        }
        int identifier2 = context.getResources().getIdentifier(str, "drawable", "android");
        if (identifier2 > 0) {
            return p083f.a.b(context, identifier2);
        }
        Log.w("TabScreen", "TabScreen could not resolve drawable resource with the name " + str);
        return null;
    }
}
