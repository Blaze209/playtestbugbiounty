package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.P;

/* JADX INFO: compiled from: FragmentAnim.java */
/* JADX INFO: loaded from: classes.dex */
class k {
    private static int a(i iVar, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? iVar.W() : iVar.X();
        }
        return z10 ? iVar.G() : iVar.J();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    @SuppressLint({"ResourceType"})
    static a b(Context context, i iVar, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int iS = iVar.S();
        int iA = a(iVar, z10, z11);
        iVar.U1(0, 0, 0, 0);
        ViewGroup viewGroup = iVar.f16886a0;
        if (viewGroup != null && viewGroup.getTag(P0.b.f6900c) != null) {
            iVar.f16886a0.setTag(P0.b.f6900c, null);
        }
        ViewGroup viewGroup2 = iVar.f16886a0;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationM0 = iVar.M0(iS, z10, iA);
        if (animationM0 != null) {
            return new a(animationM0);
        }
        Animator animatorN0 = iVar.N0(iS, z10, iA);
        if (animatorN0 != null) {
            return new a(animatorN0);
        }
        if (iA == 0 && iS != 0) {
            iA = d(context, iS, z10);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? P0.a.f6896e : P0.a.f6897f;
        }
        if (i10 == 8194) {
            return z10 ? P0.a.f6892a : P0.a.f6893b;
        }
        if (i10 == 8197) {
            return z10 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? P0.a.f6894c : P0.a.f6895d;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f16949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f16950b;

        a(Animation animation) {
            this.f16949a = animation;
            this.f16950b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f16949a = null;
            this.f16950b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ViewGroup f16951q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final View f16952u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f16953v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f16954w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f16955x;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f16955x = true;
            this.f16951q = viewGroup;
            this.f16952u = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.f16955x = true;
            if (this.f16953v) {
                return !this.f16954w;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f16953v = true;
                P.a(this.f16951q, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f16953v || !this.f16955x) {
                this.f16951q.endViewTransition(this.f16952u);
                this.f16954w = true;
            } else {
                this.f16955x = false;
                this.f16951q.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f16955x = true;
            if (this.f16953v) {
                return !this.f16954w;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f16953v = true;
                P.a(this.f16951q, this);
            }
            return true;
        }
    }
}
