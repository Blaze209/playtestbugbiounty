package p064dc;

import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.H0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: InsetsKt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\t\u001a\u00060\u0007j\u0002`\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n*\n\u0010\u000b\"\u00020\u00072\u00020\u0007*\n\u0010\r\"\u00020\f2\u00020\f¨\u0006\u000e"}, d2 = {"Landroid/view/View;", "", "insetType", "Landroid/view/WindowInsets;", "sourceWindowInsets", "", "ignoreVisibility", "Landroidx/core/graphics/d;", "Lcom/swmansion/rnscreens/utils/InsetsCompat;", "a", "(Landroid/view/View;ILandroid/view/WindowInsets;Z)Landroidx/core/graphics/d;", "InsetsCompat", "Landroid/graphics/Insets;", "InsetsPlatform", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    public static final androidx.core.graphics.d a(View view, int i10, WindowInsets windowInsets, boolean z10) {
        l.g(view, "<this>");
        if (windowInsets == null) {
            androidx.core.graphics.d NONE = androidx.core.graphics.d.f16210e;
            l.f(NONE, "NONE");
            return NONE;
        }
        H0 h0Y = H0.y(windowInsets, view);
        l.f(h0Y, "toWindowInsetsCompat(...)");
        if (z10) {
            androidx.core.graphics.d dVarG = h0Y.g(i10);
            l.d(dVarG);
            return dVarG;
        }
        androidx.core.graphics.d dVarF = h0Y.f(i10);
        l.d(dVarF);
        return dVarF;
    }

    public static /* synthetic */ androidx.core.graphics.d b(View view, int i10, WindowInsets windowInsets, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            windowInsets = view.getRootWindowInsets();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return a(view, i10, windowInsets, z10);
    }
}
