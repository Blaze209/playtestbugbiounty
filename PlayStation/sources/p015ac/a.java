package p015ac;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.swmansion.rnscreens.A;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ScreensAnimation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lac/a;", "Landroid/view/animation/Animation;", "Lcom/swmansion/rnscreens/A;", "mFragment", "<init>", "(Lcom/swmansion/rnscreens/A;)V", "", "interpolatedTime", "Landroid/view/animation/Transformation;", "t", "Lqc/E;", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "q", "Lcom/swmansion/rnscreens/A;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends Animation {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final A mFragment;

    public a(A mFragment) {
        l.g(mFragment, "mFragment");
        this.mFragment = mFragment;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float interpolatedTime, Transformation t10) {
        l.g(t10, "t");
        super.applyTransformation(interpolatedTime, t10);
        A a10 = this.mFragment;
        a10.s2(interpolatedTime, !a10.A0());
    }
}
