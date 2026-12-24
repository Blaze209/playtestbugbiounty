package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.swmansion.rnscreens.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSearchView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\nR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010-\u001a\u00020'2\u0006\u0010(\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/swmansion/rnscreens/c;", "Landroidx/appcompat/widget/SearchView;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/i;", "fragment", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/i;)V", "Lqc/E;", "r0", "()V", "q0", "", "text", "setText", "(Ljava/lang/String;)V", "Landroidx/appcompat/widget/SearchView$l;", "listener", "setOnCloseListener", "(Landroidx/appcompat/widget/SearchView$l;)V", "Landroid/view/View$OnClickListener;", "setOnSearchClickListener", "(Landroid/view/View$OnClickListener;)V", "onAttachedToWindow", "onDetachedFromWindow", "J0", "Landroidx/appcompat/widget/SearchView$l;", "onCloseListener", "K0", "Landroid/view/View$OnClickListener;", "onSearchClickedListener", "La/F;", "L0", "La/F;", "onBackPressedCallback", "Lcom/swmansion/rnscreens/h;", "M0", "Lcom/swmansion/rnscreens/h;", "backPressOverrider", "", "value", "getOverrideBackAction", "()Z", "setOverrideBackAction", "(Z)V", "overrideBackAction", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class C2085c extends SearchView {

    /* JADX INFO: renamed from: J0, reason: collision with root package name and from kotlin metadata */
    private SearchView.l onCloseListener;

    /* JADX INFO: renamed from: K0, reason: collision with root package name and from kotlin metadata */
    private View.OnClickListener onSearchClickedListener;

    /* JADX INFO: renamed from: L0, reason: collision with root package name and from kotlin metadata */
    private p002a.F onBackPressedCallback;

    /* JADX INFO: renamed from: M0, reason: collision with root package name and from kotlin metadata */
    private final C2090h backPressOverrider;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.c$a */
    /* JADX INFO: compiled from: CustomSearchView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/swmansion/rnscreens/c$a", "La/F;", "Lqc/E;", "d", "()V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends p002a.F {
        a() {
            super(true);
        }

        @Override // p002a.F
        public void d() {
            C2085c.this.setIconified(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2085c(Context context, androidx.fragment.app.i fragment) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(fragment, "fragment");
        a aVar = new a();
        this.onBackPressedCallback = aVar;
        this.backPressOverrider = new C2090h(fragment, aVar);
        super.setOnSearchClickListener(new View.OnClickListener() { // from class: com.swmansion.rnscreens.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2085c.o0(this.f30297q, view);
            }
        });
        super.setOnCloseListener(new SearchView.l() { // from class: com.swmansion.rnscreens.b
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean a() {
                return C2085c.p0(this.f30299a);
            }
        });
        setMaxWidth(Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(C2085c c2085c, View view) {
        View.OnClickListener onClickListener = c2085c.onSearchClickedListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        c2085c.backPressOverrider.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p0(C2085c c2085c) {
        SearchView.l lVar = c2085c.onCloseListener;
        boolean zA = lVar != null ? lVar.a() : false;
        c2085c.backPressOverrider.c();
        return zA;
    }

    public final boolean getOverrideBackAction() {
        return this.backPressOverrider.getOverrideBackAction();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (L()) {
            return;
        }
        this.backPressOverrider.b();
    }

    @Override // androidx.appcompat.widget.SearchView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.backPressOverrider.c();
    }

    public final void q0() {
        d0("", false);
    }

    public final void r0() {
        setIconified(false);
        requestFocusFromTouch();
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnCloseListener(SearchView.l listener) {
        this.onCloseListener = listener;
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnSearchClickListener(View.OnClickListener listener) {
        this.onSearchClickedListener = listener;
    }

    public final void setOverrideBackAction(boolean z10) {
        this.backPressOverrider.d(z10);
    }

    public final void setText(String text) {
        kotlin.jvm.internal.l.g(text, "text");
        d0(text, false);
    }
}
