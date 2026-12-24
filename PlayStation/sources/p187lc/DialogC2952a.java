package p187lc;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;

/* JADX INFO: renamed from: lc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC2952a extends Dialog {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39361q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f39362u;

    /* JADX INFO: renamed from: lc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedDialog.java */
    class DialogInterfaceOnKeyListenerC0447a implements DialogInterface.OnKeyListener {
        DialogInterfaceOnKeyListenerC0447a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (i10 != 4) {
                return true;
            }
            DialogC2952a.this.d();
            return true;
        }
    }

    public DialogC2952a(Context context, boolean z10) {
        super(context);
        this.f39361q = false;
        this.f39362u = z10;
        b(context);
    }

    private void b(Context context) {
        c();
        setOnKeyListener(new DialogInterfaceOnKeyListenerC0447a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.f39361q) {
            return;
        }
        this.f39361q = true;
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        ((ViewGroup) getWindow().getDecorView()).getChildAt(0).startAnimation(translateAnimation);
        translateAnimation.setAnimationListener(new b());
    }

    private void e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        ((ViewGroup) getWindow().getDecorView()).getChildAt(0).startAnimation(translateAnimation);
        super.show();
    }

    public void c() {
        requestWindowFeature(1);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().addFlags(2);
        getWindow().addFlags(1024);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(getWindow().getAttributes());
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 80;
        layoutParams.dimAmount = 0.8f;
        getWindow().setAttributes(layoutParams);
        getWindow().setWindowAnimations(R.anim.slide_in_left);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        d();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f39362u) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            getWindow().setAttributes(attributes);
        }
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        c();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void show() {
        e();
    }

    public DialogC2952a(Context context, int i10) {
        super(context, i10);
        this.f39361q = false;
        this.f39362u = false;
        b(context);
    }

    /* JADX INFO: renamed from: lc.a$b */
    /* JADX INFO: compiled from: AnimatedDialog.java */
    class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            DialogC2952a.this.dismiss();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
