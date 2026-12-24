package Yb;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.i;
import androidx.fragment.app.j;
import androidx.fragment.app.q;
import com.facebook.react.Z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: FragmentManagerHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LYb/b;", "", "<init>", "()V", "Lcom/facebook/react/Z;", "rootView", "Landroidx/fragment/app/q;", "b", "(Lcom/facebook/react/Z;)Landroidx/fragment/app/q;", "Landroid/view/ViewGroup;", "view", "a", "(Landroid/view/ViewGroup;)Landroidx/fragment/app/q;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11366a = new b();

    private b() {
    }

    private final q b(Z rootView) {
        boolean z10;
        Context context = rootView.getContext();
        while (true) {
            z10 = context instanceof j;
            if (z10 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z10) {
            throw new IllegalStateException("[RNScreens] In order to use react-native-screens components your app's activity need to extend ReactActivity");
        }
        j jVar = (j) context;
        if (jVar.i0().u0().isEmpty()) {
            return jVar.i0();
        }
        try {
            return q.g0(rootView).E();
        } catch (IllegalStateException unused) {
            return jVar.i0();
        }
    }

    public final q a(ViewGroup view) {
        boolean z10;
        l.g(view, "view");
        ViewParent parent = view;
        while (true) {
            z10 = parent instanceof Z;
            if (z10 || (parent instanceof Xb.b) || parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
        }
        if (!(parent instanceof Xb.b)) {
            if (z10) {
                return b((Z) parent);
            }
            throw new IllegalStateException(("[RNScreens] Expected parent to be a ReactRootView, instead found: " + parent.getClass().getName()).toString());
        }
        i associatedFragment = ((Xb.b) parent).getAssociatedFragment();
        if (associatedFragment != null) {
            return associatedFragment.E();
        }
        throw new IllegalStateException(("[RNScreens] Parent fragment providing view " + parent + " returned nullish fragment").toString());
    }
}
