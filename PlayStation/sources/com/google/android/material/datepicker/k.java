package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import androidx.core.view.M;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h;
import androidx.fragment.app.x;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k<S> extends DialogInterfaceOnCancelListenerC1429h {

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    static final Object f27572q1 = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    static final Object f27573r1 = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    static final Object f27574s1 = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private final LinkedHashSet<l<? super S>> f27575M0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private final LinkedHashSet<View.OnClickListener> f27576N0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f27577O0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f27578P0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f27579Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f27580R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private r<S> f27581S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f27582T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private g f27583U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private i<S> f27584V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private int f27585W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private CharSequence f27586X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f27587Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private int f27588Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f27589a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private CharSequence f27590b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f27591c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private CharSequence f27592d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private int f27593e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private CharSequence f27594f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f27595g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private CharSequence f27596h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TextView f27597i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private TextView f27598j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private CheckableImageButton f27599k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private J8.g f27600l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private Button f27601m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private boolean f27602n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private CharSequence f27603o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private CharSequence f27604p1;

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class a implements View.OnClickListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = k.this.f27575M0.iterator();
            while (it.hasNext()) {
                ((l) it.next()).a(k.this.M2());
            }
            k.this.n2();
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = k.this.f27576N0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            k.this.n2();
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class c implements M {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f27607q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ View f27608u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f27609v;

        c(int i10, View view, int i11) {
            this.f27607q = i10;
            this.f27608u = view;
            this.f27609v = i11;
        }

        @Override // androidx.core.view.M
        public H0 a(View view, H0 h10) {
            int i10 = h10.f(H0.m.g()).f16212b;
            if (this.f27607q >= 0) {
                this.f27608u.getLayoutParams().height = this.f27607q + i10;
                View view2 = this.f27608u;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f27608u;
            view3.setPadding(view3.getPaddingLeft(), this.f27609v + i10, this.f27608u.getPaddingRight(), this.f27608u.getPaddingBottom());
            return h10;
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class d extends q<S> {
        d() {
        }

        @Override // com.google.android.material.datepicker.q
        public void a(S s10) {
            k kVar = k.this;
            kVar.V2(kVar.K2());
            k.this.f27601m1.setEnabled(k.this.H2().n());
        }
    }

    private static Drawable F2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, p083f.a.b(context, p243p8.e.f42618d));
        stateListDrawable.addState(new int[0], p083f.a.b(context, p243p8.e.f42619e));
        return stateListDrawable;
    }

    private void G2(Window window) {
        if (this.f27602n1) {
            return;
        }
        View viewFindViewById = Q1().findViewById(p243p8.f.f42660g);
        com.google.android.material.internal.d.a(window, true, com.google.android.material.internal.u.d(viewFindViewById), null);
        C1382f0.B0(viewFindViewById, new c(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f27602n1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.material.datepicker.d<S> H2() {
        if (this.f27580R0 == null) {
            this.f27580R0 = (com.google.android.material.datepicker.d) D().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f27580R0;
    }

    private static CharSequence I2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String J2() {
        return H2().k(P1());
    }

    private static int L2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(p243p8.d.f42571c0);
        int i10 = n.w().f27619w;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(p243p8.d.f42575e0) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(p243p8.d.f42581h0));
    }

    private int N2(Context context) {
        int i10 = this.f27579Q0;
        return i10 != 0 ? i10 : H2().l(context);
    }

    private void O2(Context context) {
        this.f27599k1.setTag(f27574s1);
        this.f27599k1.setImageDrawable(F2(context));
        this.f27599k1.setChecked(this.f27588Z0 != 0);
        C1382f0.n0(this.f27599k1, null);
        X2(this.f27599k1);
        this.f27599k1.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f27571q.S2(view);
            }
        });
    }

    static boolean P2(Context context) {
        return T2(context, R.attr.windowFullscreen);
    }

    private boolean Q2() {
        return a0().getConfiguration().orientation == 2;
    }

    static boolean R2(Context context) {
        return T2(context, p243p8.b.f42493U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        this.f27601m1.setEnabled(H2().n());
        this.f27599k1.toggle();
        this.f27588Z0 = this.f27588Z0 == 1 ? 0 : 1;
        X2(this.f27599k1);
        U2();
    }

    static boolean T2(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(G8.b.d(context, p243p8.b.f42476D, i.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    private void U2() {
        int iN2 = N2(P1());
        m mVarC2 = i.C2(H2(), iN2, this.f27582T0, this.f27583U0);
        this.f27584V0 = mVarC2;
        if (this.f27588Z0 == 1) {
            mVarC2 = m.m2(H2(), iN2, this.f27582T0);
        }
        this.f27581S0 = mVarC2;
        W2();
        V2(K2());
        x xVarN = E().n();
        xVarN.n(p243p8.f.f42678y, this.f27581S0);
        xVarN.i();
        this.f27581S0.k2(new d());
    }

    private void W2() {
        this.f27597i1.setText((this.f27588Z0 == 1 && Q2()) ? this.f27604p1 : this.f27603o1);
    }

    private void X2(CheckableImageButton checkableImageButton) {
        this.f27599k1.setContentDescription(this.f27588Z0 == 1 ? checkableImageButton.getContext().getString(p243p8.j.f42727w) : checkableImageButton.getContext().getString(p243p8.j.f42729y));
    }

    public String K2() {
        return H2().e(F());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, androidx.fragment.app.i
    public final void L0(Bundle bundle) {
        super.L0(bundle);
        if (bundle == null) {
            bundle = D();
        }
        this.f27579Q0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f27580R0 = (com.google.android.material.datepicker.d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f27582T0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f27583U0 = (g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f27585W0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f27586X0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f27588Z0 = bundle.getInt("INPUT_MODE_KEY");
        this.f27589a1 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f27590b1 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f27591c1 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f27592d1 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f27593e1 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f27594f1 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f27595g1 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f27596h1 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f27586X0;
        if (text == null) {
            text = P1().getResources().getText(this.f27585W0);
        }
        this.f27603o1 = text;
        this.f27604p1 = I2(text);
    }

    public final S M2() {
        return H2().q();
    }

    @Override // androidx.fragment.app.i
    public final View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f27587Y0 ? p243p8.h.f42701s : p243p8.h.f42700r, viewGroup);
        Context context = viewInflate.getContext();
        g gVar = this.f27583U0;
        if (gVar != null) {
            gVar.s(context);
        }
        if (this.f27587Y0) {
            viewInflate.findViewById(p243p8.f.f42678y).setLayoutParams(new LinearLayout.LayoutParams(L2(context), -2));
        } else {
            viewInflate.findViewById(p243p8.f.f42679z).setLayoutParams(new LinearLayout.LayoutParams(L2(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(p243p8.f.f42632E);
        this.f27598j1 = textView;
        C1382f0.p0(textView, 1);
        this.f27599k1 = (CheckableImageButton) viewInflate.findViewById(p243p8.f.f42633F);
        this.f27597i1 = (TextView) viewInflate.findViewById(p243p8.f.f42634G);
        O2(context);
        this.f27601m1 = (Button) viewInflate.findViewById(p243p8.f.f42657d);
        if (H2().n()) {
            this.f27601m1.setEnabled(true);
        } else {
            this.f27601m1.setEnabled(false);
        }
        this.f27601m1.setTag(f27572q1);
        CharSequence charSequence = this.f27590b1;
        if (charSequence != null) {
            this.f27601m1.setText(charSequence);
        } else {
            int i10 = this.f27589a1;
            if (i10 != 0) {
                this.f27601m1.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f27592d1;
        if (charSequence2 != null) {
            this.f27601m1.setContentDescription(charSequence2);
        } else if (this.f27591c1 != 0) {
            this.f27601m1.setContentDescription(F().getResources().getText(this.f27591c1));
        }
        this.f27601m1.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(p243p8.f.f42654a);
        button.setTag(f27573r1);
        CharSequence charSequence3 = this.f27594f1;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f27593e1;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f27596h1;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f27595g1 != 0) {
            button.setContentDescription(F().getResources().getText(this.f27595g1));
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    void V2(String str) {
        this.f27598j1.setContentDescription(J2());
        this.f27598j1.setText(str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, androidx.fragment.app.i
    public final void h1(Bundle bundle) {
        super.h1(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f27579Q0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f27580R0);
        com.google.android.material.datepicker.a.b bVar = new com.google.android.material.datepicker.a.b(this.f27582T0);
        i<S> iVar = this.f27584V0;
        n nVarX2 = iVar == null ? null : iVar.x2();
        if (nVarX2 != null) {
            bVar.b(nVarX2.f27621y);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f27583U0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f27585W0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f27586X0);
        bundle.putInt("INPUT_MODE_KEY", this.f27588Z0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f27589a1);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f27590b1);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f27591c1);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f27592d1);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f27593e1);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f27594f1);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f27595g1);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f27596h1);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, androidx.fragment.app.i
    public void i1() {
        super.i1();
        Window window = v2().getWindow();
        if (this.f27587Y0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f27600l1);
            G2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = a0().getDimensionPixelOffset(p243p8.d.f42579g0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f27600l1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new A8.a(v2(), rect));
        }
        U2();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, androidx.fragment.app.i
    public void j1() {
        this.f27581S0.l2();
        super.j1();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f27577O0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f27578P0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) n0();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h
    public final Dialog r2(Bundle bundle) {
        Dialog dialog = new Dialog(P1(), N2(P1()));
        Context context = dialog.getContext();
        this.f27587Y0 = P2(context);
        this.f27600l1 = new J8.g(context, null, p243p8.b.f42476D, p243p8.k.f42731A);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p243p8.l.f43147q3, p243p8.b.f42476D, p243p8.k.f42731A);
        int color = typedArrayObtainStyledAttributes.getColor(p243p8.l.f43156r3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f27600l1.O(context);
        this.f27600l1.Z(ColorStateList.valueOf(color));
        this.f27600l1.Y(C1382f0.u(dialog.getWindow().getDecorView()));
        return dialog;
    }
}
