package androidx.preference;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.res.k;
import java.util.List;
import p252q2.b;
import p252q2.c;
import p252q2.e;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Intent f20128A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f20129B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f20130C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f20131D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f20132E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private String f20133F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Object f20134G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f20135H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f20136I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f20137J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f20138K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f20139L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f20140M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f20141N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f20142O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f20143P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f20144Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f20145R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private List<Preference> f20146S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final View.OnClickListener f20147T;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f20148q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f20149u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f20150v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f20151w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f20152x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f20153y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f20154z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.C(view);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f20149u = Integer.MAX_VALUE;
        this.f20150v = 0;
        this.f20130C = true;
        this.f20131D = true;
        this.f20132E = true;
        this.f20135H = true;
        this.f20136I = true;
        this.f20137J = true;
        this.f20138K = true;
        this.f20139L = true;
        this.f20141N = true;
        this.f20143P = true;
        this.f20144Q = e.f44775a;
        this.f20147T = new a();
        this.f20148q = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44884m0, i10, i11);
        this.f20153y = k.l(typedArrayObtainStyledAttributes, f.f44804J0, f.f44887n0, 0);
        this.f20154z = k.m(typedArrayObtainStyledAttributes, f.f44813M0, f.f44905t0);
        this.f20151w = k.n(typedArrayObtainStyledAttributes, f.f44836U0, f.f44899r0);
        this.f20152x = k.n(typedArrayObtainStyledAttributes, f.f44834T0, f.f44908u0);
        this.f20149u = k.d(typedArrayObtainStyledAttributes, f.f44819O0, f.f44911v0, Integer.MAX_VALUE);
        this.f20129B = k.m(typedArrayObtainStyledAttributes, f.f44801I0, f.f44777A0);
        this.f20144Q = k.l(typedArrayObtainStyledAttributes, f.f44816N0, f.f44896q0, e.f44775a);
        this.f20145R = k.l(typedArrayObtainStyledAttributes, f.f44838V0, f.f44914w0, 0);
        this.f20130C = k.b(typedArrayObtainStyledAttributes, f.f44798H0, f.f44893p0, true);
        this.f20131D = k.b(typedArrayObtainStyledAttributes, f.f44825Q0, f.f44902s0, true);
        this.f20132E = k.b(typedArrayObtainStyledAttributes, f.f44822P0, f.f44890o0, true);
        this.f20133F = k.m(typedArrayObtainStyledAttributes, f.f44795G0, f.f44917x0);
        int i12 = f.f44786D0;
        this.f20138K = k.b(typedArrayObtainStyledAttributes, i12, i12, this.f20131D);
        int i13 = f.f44789E0;
        this.f20139L = k.b(typedArrayObtainStyledAttributes, i13, i13, this.f20131D);
        if (typedArrayObtainStyledAttributes.hasValue(f.f44792F0)) {
            this.f20134G = z(typedArrayObtainStyledAttributes, f.f44792F0);
        } else if (typedArrayObtainStyledAttributes.hasValue(f.f44920y0)) {
            this.f20134G = z(typedArrayObtainStyledAttributes, f.f44920y0);
        }
        this.f20143P = k.b(typedArrayObtainStyledAttributes, f.f44828R0, f.f44923z0, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(f.f44831S0);
        this.f20140M = zHasValue;
        if (zHasValue) {
            this.f20141N = k.b(typedArrayObtainStyledAttributes, f.f44831S0, f.f44780B0, true);
        }
        this.f20142O = k.b(typedArrayObtainStyledAttributes, f.f44807K0, f.f44783C0, false);
        int i14 = f.f44810L0;
        this.f20137J = k.b(typedArrayObtainStyledAttributes, i14, i14, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void A(Preference preference, boolean z10) {
        if (this.f20136I == z10) {
            this.f20136I = !z10;
            w(G());
            v();
        }
    }

    public void B() {
        if (u()) {
            x();
            o();
            if (this.f20128A != null) {
                e().startActivity(this.f20128A);
            }
        }
    }

    protected void C(View view) {
        B();
    }

    protected boolean D(boolean z10) {
        if (!H()) {
            return false;
        }
        if (z10 == k(!z10)) {
            return true;
        }
        n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean E(int i10) {
        if (!H()) {
            return false;
        }
        if (i10 == l(~i10)) {
            return true;
        }
        n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean F(String str) {
        if (!H()) {
            return false;
        }
        Object obj = null;
        if (TextUtils.equals(str, m(null))) {
            return true;
        }
        n();
        obj.getClass();
        throw null;
    }

    public boolean G() {
        return !u();
    }

    protected boolean H() {
        return false;
    }

    public boolean b(Object obj) {
        return true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i10 = this.f20149u;
        int i11 = preference.f20149u;
        if (i10 != i11) {
            return i10 - i11;
        }
        CharSequence charSequence = this.f20151w;
        CharSequence charSequence2 = preference.f20151w;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f20151w.toString());
    }

    public Context e() {
        return this.f20148q;
    }

    StringBuilder f() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence charSequenceQ = q();
        if (!TextUtils.isEmpty(charSequenceQ)) {
            sb2.append(charSequenceQ);
            sb2.append(' ');
        }
        CharSequence charSequenceP = p();
        if (!TextUtils.isEmpty(charSequenceP)) {
            sb2.append(charSequenceP);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2;
    }

    public String h() {
        return this.f20129B;
    }

    public Intent j() {
        return this.f20128A;
    }

    protected boolean k(boolean z10) {
        if (!H()) {
            return z10;
        }
        n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected int l(int i10) {
        if (!H()) {
            return i10;
        }
        n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected String m(String str) {
        if (!H()) {
            return str;
        }
        n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public p252q2.a n() {
        return null;
    }

    public b o() {
        return null;
    }

    public CharSequence p() {
        return this.f20152x;
    }

    public CharSequence q() {
        return this.f20151w;
    }

    public boolean t() {
        return !TextUtils.isEmpty(this.f20154z);
    }

    public String toString() {
        return f().toString();
    }

    public boolean u() {
        return this.f20130C && this.f20135H && this.f20136I;
    }

    public void w(boolean z10) {
        List<Preference> list = this.f20146S;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).y(this, z10);
        }
    }

    public void y(Preference preference, boolean z10) {
        if (this.f20135H == z10) {
            this.f20135H = !z10;
            w(G());
            v();
        }
    }

    protected Object z(TypedArray typedArray, int i10) {
        return null;
    }

    protected void v() {
    }

    protected void x() {
    }

    public Preference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f44770g, R.attr.preferenceStyle));
    }
}
