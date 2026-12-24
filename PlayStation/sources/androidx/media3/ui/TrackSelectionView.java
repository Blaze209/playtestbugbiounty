package androidx.media3.ui;

import T8.AbstractC1093y;
import Z0.C1276u;
import Z0.a0;
import Z0.b0;
import Z0.h0;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;
import p237p2.n;

/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f19973A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f19974B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private n f19975C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private CheckedTextView[][] f19976D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f19977E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Comparator<c> f19978F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f19979q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final LayoutInflater f19980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CheckedTextView f19981v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CheckedTextView f19982w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b f19983x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List<h0.a> f19984y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Map<a0, b0> f19985z;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.c(view);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h0.a f19987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19988b;

        public c(h0.a aVar, int i10) {
            this.f19987a = aVar;
            this.f19988b = i10;
        }

        public C1276u a() {
            return this.f19987a.d(this.f19988b);
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static Map<a0, b0> b(Map<a0, b0> map, List<h0.a> list, boolean z10) {
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            b0 b0Var = map.get(list.get(i10).c());
            if (b0Var != null && (z10 || map2.isEmpty())) {
                map2.put(b0Var.f12082a, b0Var);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(View view) {
        if (view == this.f19981v) {
            e();
        } else if (view == this.f19982w) {
            d();
        } else {
            f(view);
        }
        i();
    }

    private void d() {
        this.f19977E = false;
        this.f19985z.clear();
    }

    private void e() {
        this.f19977E = true;
        this.f19985z.clear();
    }

    private void f(View view) {
        this.f19977E = false;
        c cVar = (c) C1774a.f(view.getTag());
        a0 a0VarC = cVar.f19987a.c();
        int i10 = cVar.f19988b;
        b0 b0Var = this.f19985z.get(a0VarC);
        if (b0Var == null) {
            if (!this.f19974B && this.f19985z.size() > 0) {
                this.f19985z.clear();
            }
            this.f19985z.put(a0VarC, new b0(a0VarC, AbstractC1093y.A(Integer.valueOf(i10))));
            return;
        }
        ArrayList arrayList = new ArrayList(b0Var.f12083b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zG = g(cVar.f19987a);
        boolean z10 = zG || h();
        if (zIsChecked && z10) {
            arrayList.remove(Integer.valueOf(i10));
            if (arrayList.isEmpty()) {
                this.f19985z.remove(a0VarC);
                return;
            } else {
                this.f19985z.put(a0VarC, new b0(a0VarC, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zG) {
            this.f19985z.put(a0VarC, new b0(a0VarC, AbstractC1093y.A(Integer.valueOf(i10))));
        } else {
            arrayList.add(Integer.valueOf(i10));
            this.f19985z.put(a0VarC, new b0(a0VarC, arrayList));
        }
    }

    private boolean g(h0.a aVar) {
        return this.f19973A && aVar.g();
    }

    private boolean h() {
        return this.f19974B && this.f19984y.size() > 1;
    }

    private void i() {
        this.f19981v.setChecked(this.f19977E);
        this.f19982w.setChecked(!this.f19977E && this.f19985z.size() == 0);
        for (int i10 = 0; i10 < this.f19976D.length; i10++) {
            b0 b0Var = this.f19985z.get(this.f19984y.get(i10).c());
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f19976D[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (b0Var != null) {
                        this.f19976D[i10][i11].setChecked(b0Var.f12083b.contains(Integer.valueOf(((c) C1774a.f(checkedTextViewArr[i11].getTag())).f19988b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    private void j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f19984y.isEmpty()) {
            this.f19981v.setEnabled(false);
            this.f19982w.setEnabled(false);
            return;
        }
        this.f19981v.setEnabled(true);
        this.f19982w.setEnabled(true);
        this.f19976D = new CheckedTextView[this.f19984y.size()][];
        boolean zH = h();
        for (int i10 = 0; i10 < this.f19984y.size(); i10++) {
            h0.a aVar = this.f19984y.get(i10);
            boolean zG = g(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f19976D;
            int i11 = aVar.f12211a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            c[] cVarArr = new c[i11];
            for (int i12 = 0; i12 < aVar.f12211a; i12++) {
                cVarArr[i12] = new c(aVar, i12);
            }
            Comparator<c> comparator = this.f19978F;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f19980u.inflate(p237p2.k.f42320b, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f19980u.inflate((zG || zH) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f19979q);
                checkedTextView.setText(this.f19975C.a(cVarArr[i13].a()));
                checkedTextView.setTag(cVarArr[i13]);
                if (aVar.j(i13)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f19983x);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f19976D[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
        }
        i();
    }

    public boolean getIsDisabled() {
        return this.f19977E;
    }

    public Map<a0, b0> getOverrides() {
        return this.f19985z;
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f19973A != z10) {
            this.f19973A = z10;
            j();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f19974B != z10) {
            this.f19974B = z10;
            if (!z10 && this.f19985z.size() > 1) {
                Map<a0, b0> mapB = b(this.f19985z, this.f19984y, false);
                this.f19985z.clear();
                this.f19985z.putAll(mapB);
            }
            j();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f19981v.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(n nVar) {
        this.f19975C = (n) C1774a.f(nVar);
        j();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f19979q = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f19980u = layoutInflaterFrom;
        b bVar = new b();
        this.f19983x = bVar;
        this.f19975C = new p237p2.e(getResources());
        this.f19984y = new ArrayList();
        this.f19985z = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f19981v = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(p237p2.l.f42337q);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(p237p2.k.f42320b, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f19982w = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(p237p2.l.f42336p);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
