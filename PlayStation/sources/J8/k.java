package J8;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final J8.c f4366m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f4367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f4368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f4369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f4370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    J8.c f4371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    J8.c f4372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    J8.c f4373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    J8.c f4374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f4375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f4376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f4377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f4378l;

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public interface c {
        J8.c a(J8.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new J8.a(i12));
    }

    private static b d(Context context, int i10, int i11, J8.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(p243p8.l.f43176t5);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(p243p8.l.f43185u5, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(p243p8.l.f43212x5, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(p243p8.l.f43221y5, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(p243p8.l.f43203w5, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(p243p8.l.f43194v5, i12);
            J8.c cVarM = m(typedArrayObtainStyledAttributes, p243p8.l.f43230z5, cVar);
            J8.c cVarM2 = m(typedArrayObtainStyledAttributes, p243p8.l.f42784C5, cVarM);
            J8.c cVarM3 = m(typedArrayObtainStyledAttributes, p243p8.l.f42793D5, cVarM);
            J8.c cVarM4 = m(typedArrayObtainStyledAttributes, p243p8.l.f42775B5, cVarM);
            return new b().z(i13, cVarM2).E(i14, cVarM3).u(i15, cVarM4).q(i16, m(typedArrayObtainStyledAttributes, p243p8.l.f42766A5, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new J8.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, J8.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p243p8.l.f43019c4, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43029d4, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43039e4, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static J8.c m(TypedArray typedArray, int i10, J8.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i11 = typedValuePeekValue.type;
        if (i11 == 5) {
            return new J8.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i11 == 6 ? new i(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public f h() {
        return this.f4377k;
    }

    public d i() {
        return this.f4370d;
    }

    public J8.c j() {
        return this.f4374h;
    }

    public d k() {
        return this.f4369c;
    }

    public J8.c l() {
        return this.f4373g;
    }

    public f n() {
        return this.f4378l;
    }

    public f o() {
        return this.f4376j;
    }

    public f p() {
        return this.f4375i;
    }

    public d q() {
        return this.f4367a;
    }

    public J8.c r() {
        return this.f4371e;
    }

    public d s() {
        return this.f4368b;
    }

    public J8.c t() {
        return this.f4372f;
    }

    public boolean u(RectF rectF) {
        boolean z10 = this.f4378l.getClass().equals(f.class) && this.f4376j.getClass().equals(f.class) && this.f4375i.getClass().equals(f.class) && this.f4377k.getClass().equals(f.class);
        float fA = this.f4371e.a(rectF);
        return z10 && ((this.f4372f.a(rectF) > fA ? 1 : (this.f4372f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f4374h.a(rectF) > fA ? 1 : (this.f4374h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f4373g.a(rectF) > fA ? 1 : (this.f4373g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f4368b instanceof j) && (this.f4367a instanceof j) && (this.f4369c instanceof j) && (this.f4370d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f10) {
        return v().o(f10).m();
    }

    public k x(J8.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().C(cVar.a(r())).H(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f4367a = bVar.f4379a;
        this.f4368b = bVar.f4380b;
        this.f4369c = bVar.f4381c;
        this.f4370d = bVar.f4382d;
        this.f4371e = bVar.f4383e;
        this.f4372f = bVar.f4384f;
        this.f4373g = bVar.f4385g;
        this.f4374h = bVar.f4386h;
        this.f4375i = bVar.f4387i;
        this.f4376j = bVar.f4388j;
        this.f4377k = bVar.f4389k;
        this.f4378l = bVar.f4390l;
    }

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f4379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f4380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f4381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f4382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private J8.c f4383e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private J8.c f4384f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private J8.c f4385g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private J8.c f4386h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f4387i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f4388j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f4389k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f f4390l;

        public b() {
            this.f4379a = h.b();
            this.f4380b = h.b();
            this.f4381c = h.b();
            this.f4382d = h.b();
            this.f4383e = new J8.a(0.0f);
            this.f4384f = new J8.a(0.0f);
            this.f4385g = new J8.a(0.0f);
            this.f4386h = new J8.a(0.0f);
            this.f4387i = h.c();
            this.f4388j = h.c();
            this.f4389k = h.c();
            this.f4390l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f4365a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f4313a;
            }
            return -1.0f;
        }

        public b A(d dVar) {
            this.f4379a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                B(fN);
            }
            return this;
        }

        public b B(float f10) {
            this.f4383e = new J8.a(f10);
            return this;
        }

        public b C(J8.c cVar) {
            this.f4383e = cVar;
            return this;
        }

        public b D(int i10, float f10) {
            return F(h.a(i10)).G(f10);
        }

        public b E(int i10, J8.c cVar) {
            return F(h.a(i10)).H(cVar);
        }

        public b F(d dVar) {
            this.f4380b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                G(fN);
            }
            return this;
        }

        public b G(float f10) {
            this.f4384f = new J8.a(f10);
            return this;
        }

        public b H(J8.c cVar) {
            this.f4384f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f10) {
            return B(f10).G(f10).w(f10).s(f10);
        }

        public b p(J8.c cVar) {
            return C(cVar).H(cVar).x(cVar).t(cVar);
        }

        public b q(int i10, J8.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        public b r(d dVar) {
            this.f4382d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        public b s(float f10) {
            this.f4386h = new J8.a(f10);
            return this;
        }

        public b t(J8.c cVar) {
            this.f4386h = cVar;
            return this;
        }

        public b u(int i10, J8.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        public b v(d dVar) {
            this.f4381c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        public b w(float f10) {
            this.f4385g = new J8.a(f10);
            return this;
        }

        public b x(J8.c cVar) {
            this.f4385g = cVar;
            return this;
        }

        public b y(int i10, float f10) {
            return A(h.a(i10)).B(f10);
        }

        public b z(int i10, J8.c cVar) {
            return A(h.a(i10)).C(cVar);
        }

        public b(k kVar) {
            this.f4379a = h.b();
            this.f4380b = h.b();
            this.f4381c = h.b();
            this.f4382d = h.b();
            this.f4383e = new J8.a(0.0f);
            this.f4384f = new J8.a(0.0f);
            this.f4385g = new J8.a(0.0f);
            this.f4386h = new J8.a(0.0f);
            this.f4387i = h.c();
            this.f4388j = h.c();
            this.f4389k = h.c();
            this.f4390l = h.c();
            this.f4379a = kVar.f4367a;
            this.f4380b = kVar.f4368b;
            this.f4381c = kVar.f4369c;
            this.f4382d = kVar.f4370d;
            this.f4383e = kVar.f4371e;
            this.f4384f = kVar.f4372f;
            this.f4385g = kVar.f4373g;
            this.f4386h = kVar.f4374h;
            this.f4387i = kVar.f4375i;
            this.f4388j = kVar.f4376j;
            this.f4389k = kVar.f4377k;
            this.f4390l = kVar.f4378l;
        }
    }

    public k() {
        this.f4367a = h.b();
        this.f4368b = h.b();
        this.f4369c = h.b();
        this.f4370d = h.b();
        this.f4371e = new J8.a(0.0f);
        this.f4372f = new J8.a(0.0f);
        this.f4373g = new J8.a(0.0f);
        this.f4374h = new J8.a(0.0f);
        this.f4375i = h.c();
        this.f4376j = h.c();
        this.f4377k = h.c();
        this.f4378l = h.c();
    }
}
