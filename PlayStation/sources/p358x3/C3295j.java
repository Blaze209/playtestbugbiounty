package p358x3;

import D3.e;
import K3.j;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.r;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: x3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LottieAnimationView.java */
/* JADX INFO: loaded from: classes.dex */
public class C3295j extends r {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f49402J = "j";

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final P<Throwable> f49403K = new P() { // from class: x3.g
        @Override // p358x3.P
        public final void onResult(Object obj) {
            C3295j.v((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final L f49404A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f49405B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f49406C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f49407D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f49408E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f49409F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Set<b> f49410G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Set<S> f49411H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private W<C3296k> f49412I;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final P<C3296k> f49413w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final P<Throwable> f49414x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private P<Throwable> f49415y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f49416z;

    /* JADX INFO: renamed from: x3.j$a */
    /* JADX INFO: compiled from: LottieAnimationView.java */
    private static class a extends View.BaseSavedState {
        public static final Parcelable.Creator<a> CREATOR = new C0579a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f49417q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f49418u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        float f49419v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f49420w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f49421x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f49422y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f49423z;

        /* JADX INFO: renamed from: x3.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LottieAnimationView.java */
        class C0579a implements Parcelable.Creator<a> {
            C0579a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        /* synthetic */ a(Parcel parcel, C3294i c3294i) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f49417q);
            parcel.writeFloat(this.f49419v);
            parcel.writeInt(this.f49420w ? 1 : 0);
            parcel.writeString(this.f49421x);
            parcel.writeInt(this.f49422y);
            parcel.writeInt(this.f49423z);
        }

        a(Parcelable parcelable) {
            super(parcelable);
        }

        private a(Parcel parcel) {
            super(parcel);
            this.f49417q = parcel.readString();
            this.f49419v = parcel.readFloat();
            this.f49420w = parcel.readInt() == 1;
            this.f49421x = parcel.readString();
            this.f49422y = parcel.readInt();
            this.f49423z = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: x3.j$b */
    /* JADX INFO: compiled from: LottieAnimationView.java */
    private enum b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX INFO: renamed from: x3.j$c */
    /* JADX INFO: compiled from: LottieAnimationView.java */
    private static class c implements P<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<C3295j> f49431a;

        public c(C3295j c3295j) {
            this.f49431a = new WeakReference<>(c3295j);
        }

        @Override // p358x3.P
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            C3295j c3295j = this.f49431a.get();
            if (c3295j == null) {
                return;
            }
            if (c3295j.f49416z != 0) {
                c3295j.setImageResource(c3295j.f49416z);
            }
            (c3295j.f49415y == null ? C3295j.f49403K : c3295j.f49415y).onResult(th);
        }
    }

    /* JADX INFO: renamed from: x3.j$d */
    /* JADX INFO: compiled from: LottieAnimationView.java */
    private static class d implements P<C3296k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<C3295j> f49432a;

        public d(C3295j c3295j) {
            this.f49432a = new WeakReference<>(c3295j);
        }

        @Override // p358x3.P
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(C3296k c3296k) {
            C3295j c3295j = this.f49432a.get();
            if (c3295j == null) {
                return;
            }
            c3295j.setComposition(c3296k);
        }
    }

    public C3295j(Context context) {
        super(context);
        this.f49413w = new d(this);
        this.f49414x = new c(this);
        this.f49416z = 0;
        this.f49404A = new L();
        this.f49407D = false;
        this.f49408E = false;
        this.f49409F = true;
        this.f49410G = new HashSet();
        this.f49411H = new HashSet();
        r(null, Z.f49350a);
    }

    private void E() {
        boolean zS = s();
        setImageDrawable(null);
        setImageDrawable(this.f49404A);
        if (zS) {
            this.f49404A.B0();
        }
    }

    private void G(float f10, boolean z10) {
        if (z10) {
            this.f49410G.add(b.SET_PROGRESS);
        }
        this.f49404A.b1(f10);
    }

    private void m() {
        W<C3296k> w10 = this.f49412I;
        if (w10 != null) {
            w10.k(this.f49413w);
            this.f49412I.j(this.f49414x);
        }
    }

    private void n() {
        this.f49404A.v();
    }

    private W<C3296k> p(final String str) {
        if (isInEditMode()) {
            return new W<>(new Callable() { // from class: x3.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f49398a.t(str);
                }
            }, true);
        }
        return this.f49409F ? C3305u.l(getContext(), str) : C3305u.m(getContext(), str, null);
    }

    private W<C3296k> q(final int i10) {
        if (isInEditMode()) {
            return new W<>(new Callable() { // from class: x3.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f49400a.u(i10);
                }
            }, true);
        }
        return this.f49409F ? C3305u.w(getContext(), i10) : C3305u.x(getContext(), i10, null);
    }

    private void r(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a0.f49355a, i10, 0);
        this.f49409F = typedArrayObtainStyledAttributes.getBoolean(a0.f49358d, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(a0.f49370p);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(a0.f49365k);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(a0.f49375u);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(a0.f49370p, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(a0.f49365k);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(a0.f49375u)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(a0.f49364j, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(a0.f49357c, false)) {
            this.f49408E = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a0.f49368n, false)) {
            this.f49404A.d1(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49373s)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(a0.f49373s, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49372r)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(a0.f49372r, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49374t)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(a0.f49374t, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49360f)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(a0.f49360f, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49359e)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(a0.f49359e, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49362h)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(a0.f49362h));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(a0.f49367m));
        G(typedArrayObtainStyledAttributes.getFloat(a0.f49369o, 0.0f), typedArrayObtainStyledAttributes.hasValue(a0.f49369o));
        o(typedArrayObtainStyledAttributes.getBoolean(a0.f49363i, false));
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49361g)) {
            k(new e("**"), T.f49304K, new L3.c(new c0(p083f.a.a(getContext(), typedArrayObtainStyledAttributes.getResourceId(a0.f49361g, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49371q)) {
            int i11 = a0.f49371q;
            b0 b0Var = b0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, b0Var.ordinal());
            if (iOrdinal >= b0.values().length) {
                iOrdinal = b0Var.ordinal();
            }
            setRenderMode(b0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49356b)) {
            int i12 = a0.f49356b;
            EnumC3286a enumC3286a = EnumC3286a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i12, enumC3286a.ordinal());
            if (iOrdinal2 >= b0.values().length) {
                iOrdinal2 = enumC3286a.ordinal();
            }
            setAsyncUpdates(EnumC3286a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(a0.f49366l, false));
        if (typedArrayObtainStyledAttributes.hasValue(a0.f49376v)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(a0.f49376v, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setCompositionTask(W<C3296k> w10) {
        U<C3296k> uE = w10.e();
        L l10 = this.f49404A;
        if (uE != null && l10 == getDrawable() && l10.J() == uE.b()) {
            return;
        }
        this.f49410G.add(b.SET_ANIMATION);
        n();
        m();
        this.f49412I = w10.d(this.f49413w).c(this.f49414x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ U t(String str) {
        return this.f49409F ? C3305u.n(getContext(), str) : C3305u.o(getContext(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ U u(int i10) {
        return this.f49409F ? C3305u.y(getContext(), i10) : C3305u.z(getContext(), i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(Throwable th) {
        if (!j.k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        K3.d.d("Unable to load composition.", th);
    }

    public void A(InputStream inputStream, String str) {
        setCompositionTask(C3305u.p(inputStream, str));
    }

    public void B(ZipInputStream zipInputStream, String str) {
        setCompositionTask(C3305u.D(zipInputStream, str));
    }

    public void C(String str, String str2) {
        A(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void D(String str, String str2) {
        setCompositionTask(C3305u.B(getContext(), str, str2));
    }

    public void F(int i10, int i11) {
        this.f49404A.U0(i10, i11);
    }

    public EnumC3286a getAsyncUpdates() {
        return this.f49404A.E();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f49404A.F();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f49404A.H();
    }

    public boolean getClipToCompositionBounds() {
        return this.f49404A.I();
    }

    public C3296k getComposition() {
        Drawable drawable = getDrawable();
        L l10 = this.f49404A;
        if (drawable == l10) {
            return l10.J();
        }
        return null;
    }

    public long getDuration() {
        C3296k composition = getComposition();
        if (composition != null) {
            return (long) composition.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f49404A.M();
    }

    public String getImageAssetsFolder() {
        return this.f49404A.O();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f49404A.Q();
    }

    public float getMaxFrame() {
        return this.f49404A.S();
    }

    public float getMinFrame() {
        return this.f49404A.T();
    }

    public Y getPerformanceTracker() {
        return this.f49404A.U();
    }

    public float getProgress() {
        return this.f49404A.V();
    }

    public b0 getRenderMode() {
        return this.f49404A.W();
    }

    public int getRepeatCount() {
        return this.f49404A.X();
    }

    public int getRepeatMode() {
        return this.f49404A.Y();
    }

    public float getSpeed() {
        return this.f49404A.Z();
    }

    public void i(Animator.AnimatorListener animatorListener) {
        this.f49404A.q(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof L) && ((L) drawable).W() == b0.SOFTWARE) {
            this.f49404A.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        L l10 = this.f49404A;
        if (drawable2 == l10) {
            super.invalidateDrawable(l10);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean j(S s10) {
        C3296k composition = getComposition();
        if (composition != null) {
            s10.a(composition);
        }
        return this.f49411H.add(s10);
    }

    public <T> void k(e eVar, T t10, L3.c<T> cVar) {
        this.f49404A.r(eVar, t10, cVar);
    }

    public void l() {
        this.f49408E = false;
        this.f49410G.add(b.PLAY_OPTION);
        this.f49404A.u();
    }

    public void o(boolean z10) {
        this.f49404A.A(M.MergePathsApi19, z10);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f49408E) {
            return;
        }
        this.f49404A.y0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.f49405B = aVar.f49417q;
        Set<b> set = this.f49410G;
        b bVar = b.SET_ANIMATION;
        if (!set.contains(bVar) && !TextUtils.isEmpty(this.f49405B)) {
            setAnimation(this.f49405B);
        }
        this.f49406C = aVar.f49418u;
        if (!this.f49410G.contains(bVar) && (i10 = this.f49406C) != 0) {
            setAnimation(i10);
        }
        if (!this.f49410G.contains(b.SET_PROGRESS)) {
            G(aVar.f49419v, false);
        }
        if (!this.f49410G.contains(b.PLAY_OPTION) && aVar.f49420w) {
            x();
        }
        if (!this.f49410G.contains(b.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(aVar.f49421x);
        }
        if (!this.f49410G.contains(b.SET_REPEAT_MODE)) {
            setRepeatMode(aVar.f49422y);
        }
        if (this.f49410G.contains(b.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(aVar.f49423z);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f49417q = this.f49405B;
        aVar.f49418u = this.f49406C;
        aVar.f49419v = this.f49404A.V();
        aVar.f49420w = this.f49404A.e0();
        aVar.f49421x = this.f49404A.O();
        aVar.f49422y = this.f49404A.Y();
        aVar.f49423z = this.f49404A.X();
        return aVar;
    }

    public boolean s() {
        return this.f49404A.d0();
    }

    public void setAnimation(int i10) {
        this.f49406C = i10;
        this.f49405B = null;
        setCompositionTask(q(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        C(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f49409F ? C3305u.A(getContext(), str) : C3305u.B(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f49404A.E0(z10);
    }

    public void setAsyncUpdates(EnumC3286a enumC3286a) {
        this.f49404A.F0(enumC3286a);
    }

    public void setCacheComposition(boolean z10) {
        this.f49409F = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        this.f49404A.G0(z10);
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f49404A.H0(z10);
    }

    public void setComposition(C3296k c3296k) {
        if (C3290e.f49387a) {
            Log.v(f49402J, "Set Composition \n" + c3296k);
        }
        this.f49404A.setCallback(this);
        this.f49407D = true;
        boolean zI0 = this.f49404A.I0(c3296k);
        if (this.f49408E) {
            this.f49404A.y0();
        }
        this.f49407D = false;
        if (getDrawable() != this.f49404A || zI0) {
            if (!zI0) {
                E();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<S> it = this.f49411H.iterator();
            while (it.hasNext()) {
                it.next().a(c3296k);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f49404A.J0(str);
    }

    public void setFailureListener(P<Throwable> p10) {
        this.f49415y = p10;
    }

    public void setFallbackResource(int i10) {
        this.f49416z = i10;
    }

    public void setFontAssetDelegate(C3287b c3287b) {
        this.f49404A.K0(c3287b);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f49404A.L0(map);
    }

    public void setFrame(int i10) {
        this.f49404A.M0(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f49404A.N0(z10);
    }

    public void setImageAssetDelegate(InterfaceC3288c interfaceC3288c) {
        this.f49404A.O0(interfaceC3288c);
    }

    public void setImageAssetsFolder(String str) {
        this.f49404A.P0(str);
    }

    @Override // androidx.appcompat.widget.r, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f49406C = 0;
        this.f49405B = null;
        m();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.r, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f49406C = 0;
        this.f49405B = null;
        m();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.r, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f49406C = 0;
        this.f49405B = null;
        m();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f49404A.Q0(z10);
    }

    public void setMaxFrame(int i10) {
        this.f49404A.R0(i10);
    }

    public void setMaxProgress(float f10) {
        this.f49404A.T0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f49404A.V0(str);
    }

    public void setMinFrame(int i10) {
        this.f49404A.W0(i10);
    }

    public void setMinProgress(float f10) {
        this.f49404A.Y0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f49404A.Z0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f49404A.a1(z10);
    }

    public void setProgress(float f10) {
        G(f10, true);
    }

    public void setRenderMode(b0 b0Var) {
        this.f49404A.c1(b0Var);
    }

    public void setRepeatCount(int i10) {
        this.f49410G.add(b.SET_REPEAT_COUNT);
        this.f49404A.d1(i10);
    }

    public void setRepeatMode(int i10) {
        this.f49410G.add(b.SET_REPEAT_MODE);
        this.f49404A.e1(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f49404A.f1(z10);
    }

    public void setSpeed(float f10) {
        this.f49404A.g1(f10);
    }

    public void setTextDelegate(d0 d0Var) {
        this.f49404A.h1(d0Var);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f49404A.i1(z10);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        L l10;
        if (!this.f49407D && drawable == (l10 = this.f49404A) && l10.d0()) {
            w();
        } else if (!this.f49407D && (drawable instanceof L)) {
            L l11 = (L) drawable;
            if (l11.d0()) {
                l11.x0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void w() {
        this.f49408E = false;
        this.f49404A.x0();
    }

    public void x() {
        this.f49410G.add(b.PLAY_OPTION);
        this.f49404A.y0();
    }

    public void y() {
        this.f49410G.add(b.PLAY_OPTION);
        this.f49404A.B0();
    }

    public void z() {
        this.f49404A.C0();
    }

    public void setMaxFrame(String str) {
        this.f49404A.S0(str);
    }

    public void setMinFrame(String str) {
        this.f49404A.X0(str);
    }

    public void setAnimation(String str) {
        this.f49405B = str;
        this.f49406C = 0;
        setCompositionTask(p(str));
    }
}
