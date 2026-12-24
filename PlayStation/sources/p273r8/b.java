package p273r8;

import G8.c;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.internal.r;
import java.util.Locale;
import p243p8.d;
import p243p8.i;
import p243p8.j;
import p243p8.k;
import p243p8.l;

/* JADX INFO: compiled from: BadgeState.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f45722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float f45723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f45724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f45725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f45726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f45727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f45728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f45729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f45730j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f45731k;

    b(Context context, int i10, int i11, int i12, a aVar) {
        a aVar2 = new a();
        this.f45722b = aVar2;
        aVar = aVar == null ? new a() : aVar;
        if (i10 != 0) {
            aVar.f45755q = i10;
        }
        TypedArray typedArrayC = c(context, aVar.f45755q, i11, i12);
        Resources resources = context.getResources();
        this.f45723c = typedArrayC.getDimensionPixelSize(l.f42850K, -1);
        this.f45729i = context.getResources().getDimensionPixelSize(d.f42563X);
        this.f45730j = context.getResources().getDimensionPixelSize(d.f42565Z);
        this.f45724d = typedArrayC.getDimensionPixelSize(l.f42940U, -1);
        this.f45725e = typedArrayC.getDimension(l.f42922S, resources.getDimension(d.f42606u));
        this.f45727g = typedArrayC.getDimension(l.f42967X, resources.getDimension(d.f42608v));
        this.f45726f = typedArrayC.getDimension(l.f42841J, resources.getDimension(d.f42606u));
        this.f45728h = typedArrayC.getDimension(l.f42931T, resources.getDimension(d.f42608v));
        boolean z10 = true;
        this.f45731k = typedArrayC.getInt(l.f43035e0, 1);
        aVar2.f45733B = aVar.f45733B == -2 ? 255 : aVar.f45733B;
        if (aVar.f45735D != -2) {
            aVar2.f45735D = aVar.f45735D;
        } else if (typedArrayC.hasValue(l.f43025d0)) {
            aVar2.f45735D = typedArrayC.getInt(l.f43025d0, 0);
        } else {
            aVar2.f45735D = -1;
        }
        if (aVar.f45734C != null) {
            aVar2.f45734C = aVar.f45734C;
        } else if (typedArrayC.hasValue(l.f42877N)) {
            aVar2.f45734C = typedArrayC.getString(l.f42877N);
        }
        aVar2.f45739H = aVar.f45739H;
        aVar2.f45740I = aVar.f45740I == null ? context.getString(j.f42714j) : aVar.f45740I;
        aVar2.f45741J = aVar.f45741J == 0 ? i.f42702a : aVar.f45741J;
        aVar2.f45742K = aVar.f45742K == 0 ? j.f42719o : aVar.f45742K;
        if (aVar.f45744M != null && !aVar.f45744M.booleanValue()) {
            z10 = false;
        }
        aVar2.f45744M = Boolean.valueOf(z10);
        aVar2.f45736E = aVar.f45736E == -2 ? typedArrayC.getInt(l.f43005b0, -2) : aVar.f45736E;
        aVar2.f45737F = aVar.f45737F == -2 ? typedArrayC.getInt(l.f43015c0, -2) : aVar.f45737F;
        aVar2.f45759x = Integer.valueOf(aVar.f45759x == null ? typedArrayC.getResourceId(l.f42859L, k.f42734a) : aVar.f45759x.intValue());
        aVar2.f45760y = Integer.valueOf(aVar.f45760y == null ? typedArrayC.getResourceId(l.f42868M, 0) : aVar.f45760y.intValue());
        aVar2.f45761z = Integer.valueOf(aVar.f45761z == null ? typedArrayC.getResourceId(l.f42949V, k.f42734a) : aVar.f45761z.intValue());
        aVar2.f45732A = Integer.valueOf(aVar.f45732A == null ? typedArrayC.getResourceId(l.f42958W, 0) : aVar.f45732A.intValue());
        aVar2.f45756u = Integer.valueOf(aVar.f45756u == null ? J(context, typedArrayC, l.f42823H) : aVar.f45756u.intValue());
        aVar2.f45758w = Integer.valueOf(aVar.f45758w == null ? typedArrayC.getResourceId(l.f42886O, k.f42736c) : aVar.f45758w.intValue());
        if (aVar.f45757v != null) {
            aVar2.f45757v = aVar.f45757v;
        } else if (typedArrayC.hasValue(l.f42895P)) {
            aVar2.f45757v = Integer.valueOf(J(context, typedArrayC, l.f42895P));
        } else {
            aVar2.f45757v = Integer.valueOf(new G8.d(context, aVar2.f45758w.intValue()).i().getDefaultColor());
        }
        aVar2.f45743L = Integer.valueOf(aVar.f45743L == null ? typedArrayC.getInt(l.f42832I, 8388661) : aVar.f45743L.intValue());
        aVar2.f45745N = Integer.valueOf(aVar.f45745N == null ? typedArrayC.getDimensionPixelSize(l.f42913R, resources.getDimensionPixelSize(d.f42564Y)) : aVar.f45745N.intValue());
        aVar2.f45746O = Integer.valueOf(aVar.f45746O == null ? typedArrayC.getDimensionPixelSize(l.f42904Q, resources.getDimensionPixelSize(d.f42610w)) : aVar.f45746O.intValue());
        aVar2.f45747P = Integer.valueOf(aVar.f45747P == null ? typedArrayC.getDimensionPixelOffset(l.f42976Y, 0) : aVar.f45747P.intValue());
        aVar2.f45748Q = Integer.valueOf(aVar.f45748Q == null ? typedArrayC.getDimensionPixelOffset(l.f43045f0, 0) : aVar.f45748Q.intValue());
        aVar2.f45749R = Integer.valueOf(aVar.f45749R == null ? typedArrayC.getDimensionPixelOffset(l.f42985Z, aVar2.f45747P.intValue()) : aVar.f45749R.intValue());
        aVar2.f45750S = Integer.valueOf(aVar.f45750S == null ? typedArrayC.getDimensionPixelOffset(l.f43054g0, aVar2.f45748Q.intValue()) : aVar.f45750S.intValue());
        aVar2.f45753V = Integer.valueOf(aVar.f45753V == null ? typedArrayC.getDimensionPixelOffset(l.f42995a0, 0) : aVar.f45753V.intValue());
        aVar2.f45751T = Integer.valueOf(aVar.f45751T == null ? 0 : aVar.f45751T.intValue());
        aVar2.f45752U = Integer.valueOf(aVar.f45752U == null ? 0 : aVar.f45752U.intValue());
        aVar2.f45754W = Boolean.valueOf(aVar.f45754W == null ? typedArrayC.getBoolean(l.f42814G, false) : aVar.f45754W.booleanValue());
        typedArrayC.recycle();
        if (aVar.f45738G == null) {
            aVar2.f45738G = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            aVar2.f45738G = aVar.f45738G;
        }
        this.f45721a = aVar;
    }

    private static int J(Context context, TypedArray typedArray, int i10) {
        return c.a(context, typedArray, i10).getDefaultColor();
    }

    private TypedArray c(Context context, int i10, int i11, int i12) {
        AttributeSet attributeSet;
        int styleAttribute;
        if (i10 != 0) {
            AttributeSet attributeSetI = com.google.android.material.drawable.d.i(context, i10, "badge");
            styleAttribute = attributeSetI.getStyleAttribute();
            attributeSet = attributeSetI;
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        return r.i(context, attributeSet, l.f42805F, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    a A() {
        return this.f45721a;
    }

    String B() {
        return this.f45722b.f45734C;
    }

    int C() {
        return this.f45722b.f45758w.intValue();
    }

    int D() {
        return this.f45722b.f45750S.intValue();
    }

    int E() {
        return this.f45722b.f45748Q.intValue();
    }

    boolean F() {
        return this.f45722b.f45735D != -1;
    }

    boolean G() {
        return this.f45722b.f45734C != null;
    }

    boolean H() {
        return this.f45722b.f45754W.booleanValue();
    }

    boolean I() {
        return this.f45722b.f45744M.booleanValue();
    }

    void K(int i10) {
        this.f45721a.f45733B = i10;
        this.f45722b.f45733B = i10;
    }

    void L(int i10) {
        this.f45721a.f45756u = Integer.valueOf(i10);
        this.f45722b.f45756u = Integer.valueOf(i10);
    }

    void M(int i10) {
        this.f45721a.f45757v = Integer.valueOf(i10);
        this.f45722b.f45757v = Integer.valueOf(i10);
    }

    void N(int i10) {
        this.f45721a.f45735D = i10;
        this.f45722b.f45735D = i10;
    }

    void O(String str) {
        this.f45721a.f45734C = str;
        this.f45722b.f45734C = str;
    }

    void P(boolean z10) {
        this.f45721a.f45744M = Boolean.valueOf(z10);
        this.f45722b.f45744M = Boolean.valueOf(z10);
    }

    void a() {
        N(-1);
    }

    void b() {
        O(null);
    }

    int d() {
        return this.f45722b.f45751T.intValue();
    }

    int e() {
        return this.f45722b.f45752U.intValue();
    }

    int f() {
        return this.f45722b.f45733B;
    }

    int g() {
        return this.f45722b.f45756u.intValue();
    }

    int h() {
        return this.f45722b.f45743L.intValue();
    }

    int i() {
        return this.f45722b.f45745N.intValue();
    }

    int j() {
        return this.f45722b.f45760y.intValue();
    }

    int k() {
        return this.f45722b.f45759x.intValue();
    }

    int l() {
        return this.f45722b.f45757v.intValue();
    }

    int m() {
        return this.f45722b.f45746O.intValue();
    }

    int n() {
        return this.f45722b.f45732A.intValue();
    }

    int o() {
        return this.f45722b.f45761z.intValue();
    }

    int p() {
        return this.f45722b.f45742K;
    }

    CharSequence q() {
        return this.f45722b.f45739H;
    }

    CharSequence r() {
        return this.f45722b.f45740I;
    }

    int s() {
        return this.f45722b.f45741J;
    }

    int t() {
        return this.f45722b.f45749R.intValue();
    }

    int u() {
        return this.f45722b.f45747P.intValue();
    }

    int v() {
        return this.f45722b.f45753V.intValue();
    }

    int w() {
        return this.f45722b.f45736E;
    }

    int x() {
        return this.f45722b.f45737F;
    }

    int y() {
        return this.f45722b.f45735D;
    }

    Locale z() {
        return this.f45722b.f45738G;
    }

    /* JADX INFO: compiled from: BadgeState.java */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0508a();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private Integer f45732A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f45733B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private String f45734C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private int f45735D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private int f45736E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private int f45737F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private Locale f45738G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private CharSequence f45739H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private CharSequence f45740I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private int f45741J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private int f45742K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private Integer f45743L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private Boolean f45744M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private Integer f45745N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        private Integer f45746O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private Integer f45747P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        private Integer f45748Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        private Integer f45749R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        private Integer f45750S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        private Integer f45751T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        private Integer f45752U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        private Integer f45753V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        private Boolean f45754W;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f45755q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Integer f45756u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Integer f45757v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Integer f45758w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Integer f45759x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private Integer f45760y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private Integer f45761z;

        /* JADX INFO: renamed from: r8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BadgeState.java */
        class C0508a implements Parcelable.Creator<a> {
            C0508a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a() {
            this.f45733B = 255;
            this.f45735D = -2;
            this.f45736E = -2;
            this.f45737F = -2;
            this.f45744M = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f45755q);
            parcel.writeSerializable(this.f45756u);
            parcel.writeSerializable(this.f45757v);
            parcel.writeSerializable(this.f45758w);
            parcel.writeSerializable(this.f45759x);
            parcel.writeSerializable(this.f45760y);
            parcel.writeSerializable(this.f45761z);
            parcel.writeSerializable(this.f45732A);
            parcel.writeInt(this.f45733B);
            parcel.writeString(this.f45734C);
            parcel.writeInt(this.f45735D);
            parcel.writeInt(this.f45736E);
            parcel.writeInt(this.f45737F);
            CharSequence charSequence = this.f45739H;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.f45740I;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.f45741J);
            parcel.writeSerializable(this.f45743L);
            parcel.writeSerializable(this.f45745N);
            parcel.writeSerializable(this.f45746O);
            parcel.writeSerializable(this.f45747P);
            parcel.writeSerializable(this.f45748Q);
            parcel.writeSerializable(this.f45749R);
            parcel.writeSerializable(this.f45750S);
            parcel.writeSerializable(this.f45753V);
            parcel.writeSerializable(this.f45751T);
            parcel.writeSerializable(this.f45752U);
            parcel.writeSerializable(this.f45744M);
            parcel.writeSerializable(this.f45738G);
            parcel.writeSerializable(this.f45754W);
        }

        a(Parcel parcel) {
            this.f45733B = 255;
            this.f45735D = -2;
            this.f45736E = -2;
            this.f45737F = -2;
            this.f45744M = Boolean.TRUE;
            this.f45755q = parcel.readInt();
            this.f45756u = (Integer) parcel.readSerializable();
            this.f45757v = (Integer) parcel.readSerializable();
            this.f45758w = (Integer) parcel.readSerializable();
            this.f45759x = (Integer) parcel.readSerializable();
            this.f45760y = (Integer) parcel.readSerializable();
            this.f45761z = (Integer) parcel.readSerializable();
            this.f45732A = (Integer) parcel.readSerializable();
            this.f45733B = parcel.readInt();
            this.f45734C = parcel.readString();
            this.f45735D = parcel.readInt();
            this.f45736E = parcel.readInt();
            this.f45737F = parcel.readInt();
            this.f45739H = parcel.readString();
            this.f45740I = parcel.readString();
            this.f45741J = parcel.readInt();
            this.f45743L = (Integer) parcel.readSerializable();
            this.f45745N = (Integer) parcel.readSerializable();
            this.f45746O = (Integer) parcel.readSerializable();
            this.f45747P = (Integer) parcel.readSerializable();
            this.f45748Q = (Integer) parcel.readSerializable();
            this.f45749R = (Integer) parcel.readSerializable();
            this.f45750S = (Integer) parcel.readSerializable();
            this.f45753V = (Integer) parcel.readSerializable();
            this.f45751T = (Integer) parcel.readSerializable();
            this.f45752U = (Integer) parcel.readSerializable();
            this.f45744M = (Boolean) parcel.readSerializable();
            this.f45738G = (Locale) parcel.readSerializable();
            this.f45754W = (Boolean) parcel.readSerializable();
        }
    }
}
