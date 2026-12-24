package p290sa;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: SurfaceManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lsa/a;", "Landroid/view/ViewOutlineProvider;", "<init>", "()V", "", "dp", "Landroid/content/Context;", "context", "a", "(FLandroid/content/Context;)F", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "Lqc/E;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends ViewOutlineProvider {
    private final float a(float dp, Context context) {
        return dp * context.getResources().getDisplayMetrics().density;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        l.g(view, "view");
        l.g(outline, "outline");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        int iA = (int) a(0.0f, context);
        int width = view.getWidth() - iA;
        int height = view.getHeight() - iA;
        Context context2 = view.getContext();
        l.f(context2, "getContext(...)");
        outline.setRoundRect(iA, iA, width, height, a(15.0f, context2));
    }
}
