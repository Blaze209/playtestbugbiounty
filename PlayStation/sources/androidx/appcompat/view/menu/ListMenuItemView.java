package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.h0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ImageView f14059A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private LinearLayout f14060B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f14061C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f14062D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Context f14063E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f14064F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Drawable f14065G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f14066H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private LayoutInflater f14067I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f14068J;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f14069q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f14070u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RadioButton f14071v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f14072w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CheckBox f14073x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f14074y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f14075z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31236E);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f14060B;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(p067e.g.f31388h, (ViewGroup) this, false);
        this.f14073x = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(p067e.g.f31389i, (ViewGroup) this, false);
        this.f14070u = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(p067e.g.f31391k, (ViewGroup) this, false);
        this.f14071v = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f14067I == null) {
            this.f14067I = LayoutInflater.from(getContext());
        }
        return this.f14067I;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f14075z;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f14059A;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f14059A.getLayoutParams();
        rect.top += this.f14059A.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(g gVar, int i10) {
        this.f14069q = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f14069q;
    }

    public void h(boolean z10, char c10) {
        int i10 = (z10 && this.f14069q.A()) ? 0 : 8;
        if (i10 == 0) {
            this.f14074y.setText(this.f14069q.h());
        }
        if (this.f14074y.getVisibility() != i10) {
            this.f14074y.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f14061C);
        TextView textView = (TextView) findViewById(p067e.f.f31351M);
        this.f14072w = textView;
        int i10 = this.f14062D;
        if (i10 != -1) {
            textView.setTextAppearance(this.f14063E, i10);
        }
        this.f14074y = (TextView) findViewById(p067e.f.f31344F);
        ImageView imageView = (ImageView) findViewById(p067e.f.f31347I);
        this.f14075z = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f14065G);
        }
        this.f14059A = (ImageView) findViewById(p067e.f.f31373s);
        this.f14060B = (LinearLayout) findViewById(p067e.f.f31367m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f14070u != null && this.f14064F) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f14070u.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f14071v == null && this.f14073x == null) {
            return;
        }
        if (this.f14069q.m()) {
            if (this.f14071v == null) {
                g();
            }
            compoundButton = this.f14071v;
            view = this.f14073x;
        } else {
            if (this.f14073x == null) {
                c();
            }
            compoundButton = this.f14073x;
            view = this.f14071v;
        }
        if (z10) {
            compoundButton.setChecked(this.f14069q.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f14073x;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f14071v;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f14069q.m()) {
            if (this.f14071v == null) {
                g();
            }
            compoundButton = this.f14071v;
        } else {
            if (this.f14073x == null) {
                c();
            }
            compoundButton = this.f14073x;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f14068J = z10;
        this.f14064F = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f14059A;
        if (imageView != null) {
            imageView.setVisibility((this.f14066H || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f14069q.z() || this.f14068J;
        if (z10 || this.f14064F) {
            ImageView imageView = this.f14070u;
            if (imageView == null && drawable == null && !this.f14064F) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f14064F) {
                this.f14070u.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f14070u;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f14070u.getVisibility() != 0) {
                this.f14070u.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f14072w.getVisibility() != 8) {
                this.f14072w.setVisibility(8);
            }
        } else {
            this.f14072w.setText(charSequence);
            if (this.f14072w.getVisibility() != 0) {
                this.f14072w.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        h0 h0VarV = h0.v(getContext(), attributeSet, p067e.j.f31513T1, i10, 0);
        this.f14061C = h0VarV.g(p067e.j.f31521V1);
        this.f14062D = h0VarV.n(p067e.j.f31517U1, -1);
        this.f14064F = h0VarV.a(p067e.j.f31525W1, false);
        this.f14063E = context;
        this.f14065G = h0VarV.g(p067e.j.f31529X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, p067e.a.f31233B, 0);
        this.f14066H = typedArrayObtainStyledAttributes.hasValue(0);
        h0VarV.x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
