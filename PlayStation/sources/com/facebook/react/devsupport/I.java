package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LogBoxDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/devsupport/I;", "Landroid/app/Dialog;", "Landroid/app/Activity;", "context", "Landroid/view/View;", "reactRootView", "<init>", "(Landroid/app/Activity;Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lqc/E;", "onCreate", "(Landroid/os/Bundle;)V", "q", "Landroid/view/View;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class I extends Dialog {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final View reactRootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Activity context, View view) {
        super(context, com.facebook.react.r.f25018a);
        kotlin.jvm.internal.l.g(context, "context");
        this.reactRootView = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H0 c(int i10, View view, H0 windowInsets) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(windowInsets, "windowInsets");
        androidx.core.graphics.d dVarF = windowInsets.f(i10);
        kotlin.jvm.internal.l.f(dVarF, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.l.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).setMargins(dVarF.f16211a, dVarF.f16212b, dVarF.f16213c, dVarF.f16214d);
        return H0.f16315b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H0 d(Fc.o oVar, View p10, H0 p11) {
        kotlin.jvm.internal.l.g(p10, "p0");
        kotlin.jvm.internal.l.g(p11, "p1");
        return (H0) oVar.invoke(p10, p11);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.reactRootView;
        if (view != null) {
            final int iG = H0.m.g() | H0.m.a();
            final Fc.o oVar = new Fc.o() { // from class: com.facebook.react.devsupport.G
                @Override // Fc.o
                public final Object invoke(Object obj, Object obj2) {
                    return I.c(iG, (View) obj, (H0) obj2);
                }
            };
            C1382f0.B0(view, new androidx.core.view.M() { // from class: com.facebook.react.devsupport.H
                @Override // androidx.core.view.M
                public final H0 a(View view2, H0 h10) {
                    return I.d(oVar, view2, h10);
                }
            });
        }
    }
}
