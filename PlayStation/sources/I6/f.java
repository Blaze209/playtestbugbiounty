package I6;

import K6.BorderRadiusStyle;
import K6.ComputedBorderRadius;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.C1950e0;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2926j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import p262qc.E;

/* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 Y2\u00020\u0001:\u0001ZBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ?\u0010!\u001a\u00020\u0000\"\n\b\u0000\u0010\u001d*\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b.\u0010&J\u0017\u0010/\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u00106\u001a\u0004\b7\u00108R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u00109\u001a\u0004\b:\u0010;R(\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010<\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010=\u001a\u0004\b>\u0010?R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010<\u001a\u0004\u0018\u00010\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010@\u001a\u0004\bA\u0010BR(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010C\u001a\u0004\bD\u0010ER(\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010<\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\bF\u00108R(\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010<\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010=\u001a\u0004\bG\u0010?R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010<\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010H\u001a\u0004\b4\u0010IR$\u0010P\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010X\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006["}, d2 = {"LI6/f;", "Landroid/graphics/drawable/LayerDrawable;", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "originalBackground", "outerShadows", "LI6/d;", "cssBackground", "LI6/a;", AppStateModule.APP_STATE_BACKGROUND, "LI6/b;", "border", "feedbackUnderlay", "innerShadows", "LI6/j;", "outline", "<init>", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/LayerDrawable;LI6/d;LI6/a;LI6/b;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/LayerDrawable;LI6/j;)V", "layer", "", "id", "", "u", "(Landroid/graphics/drawable/Drawable;I)Z", "Lqc/E;", "r", "(Landroid/graphics/drawable/Drawable;I)V", "g", "T", "newLayer", "Lkotlin/Function1;", "setNewLayer", "A", "(Landroid/graphics/drawable/Drawable;ILkotlin/jvm/functions/Function1;)LI6/f;", "x", "(LI6/d;)LI6/f;", "B", "(Landroid/graphics/drawable/LayerDrawable;)LI6/f;", "v", "(LI6/a;)LI6/f;", "w", "(LI6/b;)LI6/f;", "newUnderlay", "y", "(Landroid/graphics/drawable/Drawable;)LI6/f;", "z", "C", "(LI6/j;)LI6/f;", "Landroid/graphics/Outline;", "getOutline", "(Landroid/graphics/Outline;)V", "q", "Landroid/content/Context;", "Landroid/graphics/drawable/Drawable;", "o", "()Landroid/graphics/drawable/Drawable;", "LI6/d;", "l", "()LI6/d;", "value", "Landroid/graphics/drawable/LayerDrawable;", "p", "()Landroid/graphics/drawable/LayerDrawable;", "LI6/a;", "h", "()LI6/a;", "LI6/b;", "i", "()LI6/b;", "m", "n", "LI6/j;", "()LI6/j;", "LK6/c;", "LK6/c;", "j", "()LK6/c;", "s", "(LK6/c;)V", "borderInsets", "LK6/e;", "D", "LK6/e;", "k", "()LK6/e;", "t", "(LK6/e;)V", Snapshot.BORDER_RADIUS, "E", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f extends LayerDrawable {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final a f3855E = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private LayerDrawable innerShadows;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private I6.j outline;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private K6.c borderInsets;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private BorderRadiusStyle borderRadius;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Drawable originalBackground;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final I6.d cssBackground;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private LayerDrawable outerShadows;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private I6.a background;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private I6.b border;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Drawable feedbackUnderlay;

    /* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"LI6/f$a;", "", "<init>", "()V", "", "ORIGINAL_BACKGROUND_ID", "I", "OUTER_SHADOWS_ID", "CSS_BACKGROUND_ID", "BACKGROUND_ID", "BORDER_ID", "FEEDBACK_UNDERLAY_ID", "INNER_SHADOWS_ID", "OUTLINE_ID", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends C2926j implements Function1<I6.a, E> {
        b(Object obj) {
            super(1, obj, Mc.i.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        public final void h(I6.a aVar) {
            ((Mc.i) this.receiver).set(aVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(I6.a aVar) {
            h(aVar);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class d extends C2926j implements Function1<I6.b, E> {
        d(Object obj) {
            super(1, obj, Mc.i.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        public final void h(I6.b bVar) {
            ((Mc.i) this.receiver).set(bVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(I6.b bVar) {
            h(bVar);
            return E.f45250a;
        }
    }

    /* JADX INFO: renamed from: I6.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class C0055f extends C2926j implements Function1<Drawable, E> {
        C0055f(Object obj) {
            super(1, obj, Mc.i.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        public final void h(Drawable drawable) {
            ((Mc.i) this.receiver).set(drawable);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(Drawable drawable) {
            h(drawable);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class h extends C2926j implements Function1<LayerDrawable, E> {
        h(Object obj) {
            super(1, obj, Mc.i.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        public final void h(LayerDrawable layerDrawable) {
            ((Mc.i) this.receiver).set(layerDrawable);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(LayerDrawable layerDrawable) {
            h(layerDrawable);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class j extends C2926j implements Function1<LayerDrawable, E> {
        j(Object obj) {
            super(1, obj, Mc.i.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        public final void h(LayerDrawable layerDrawable) {
            ((Mc.i) this.receiver).set(layerDrawable);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(LayerDrawable layerDrawable) {
            h(layerDrawable);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: CompositeBackgroundDrawable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class l extends C2926j implements Function1<I6.j, E> {
        l(Object obj) {
            super(1, obj, Mc.i.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        public final void h(I6.j jVar) {
            ((Mc.i) this.receiver).set(jVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(I6.j jVar) {
            h(jVar);
            return E.f45250a;
        }
    }

    public /* synthetic */ f(Context context, Drawable drawable, LayerDrawable layerDrawable, I6.d dVar, I6.a aVar, I6.b bVar, Drawable drawable2, LayerDrawable layerDrawable2, I6.j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : drawable, (i10 & 4) != 0 ? null : layerDrawable, (i10 & 8) != 0 ? null : dVar, (i10 & 16) != 0 ? null : aVar, (i10 & 32) != 0 ? null : bVar, (i10 & 64) != 0 ? null : drawable2, (i10 & 128) != 0 ? null : layerDrawable2, (i10 & 256) == 0 ? jVar : null);
    }

    private final <T extends Drawable> f A(T newLayer, int id2, Function1<? super T, E> setNewLayer) {
        setNewLayer.invoke(newLayer);
        if (p211n6.b.k() && u(newLayer, id2)) {
            return this;
        }
        f fVar = new f(this.context, this.originalBackground, this.outerShadows, this.cssBackground, this.background, this.border, this.feedbackUnderlay, this.innerShadows, this.outline);
        fVar.borderInsets = this.borderInsets;
        fVar.borderRadius = this.borderRadius;
        return fVar;
    }

    private final void g(Drawable layer, int id2) {
        if (layer == null) {
            return;
        }
        addLayer(layer);
        layer.setCallback(this);
        setId(getNumberOfLayers() - 1, id2);
        invalidateSelf();
    }

    private final void r(Drawable layer, int id2) {
        if (layer == null) {
            return;
        }
        if (getNumberOfLayers() == 0) {
            g(layer, id2);
            return;
        }
        int numberOfLayers = getNumberOfLayers();
        for (int i10 = 0; i10 < numberOfLayers; i10++) {
            if (id2 < getId(i10)) {
                Drawable drawable = getDrawable(i10);
                kotlin.jvm.internal.l.f(drawable, "getDrawable(...)");
                int id3 = getId(i10);
                setDrawable(i10, layer);
                setId(i10, id2);
                r(drawable, id3);
                return;
            }
            if (i10 == getNumberOfLayers() - 1) {
                g(layer, id2);
                return;
            }
        }
    }

    private final boolean u(Drawable layer, int id2) {
        if (layer == null) {
            return findDrawableByLayerId(id2) == null;
        }
        if (findDrawableByLayerId(id2) == null) {
            r(layer, id2);
        } else {
            setDrawableByLayerId(id2, layer);
        }
        invalidateSelf();
        return true;
    }

    public final f B(LayerDrawable outerShadows) {
        return A(outerShadows, 1, new j(new p(this) { // from class: I6.f.k
            @Override // Mc.m
            public Object get() {
                return ((f) this.receiver).getOuterShadows();
            }

            @Override // Mc.i
            public void set(Object obj) {
                ((f) this.receiver).outerShadows = (LayerDrawable) obj;
            }
        }));
    }

    public final f C(I6.j outline) {
        return A(outline, 7, new l(new p(this) { // from class: I6.f.m
            @Override // Mc.m
            public Object get() {
                return ((f) this.receiver).getOutline();
            }

            @Override // Mc.i
            public void set(Object obj) {
                ((f) this.receiver).outline = (I6.j) obj;
            }
        }));
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        kotlin.jvm.internal.l.g(outline, "outline");
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        if (borderRadiusStyle == null || !borderRadiusStyle.c()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        BorderRadiusStyle borderRadiusStyle2 = this.borderRadius;
        ComputedBorderRadius computedBorderRadiusD = borderRadiusStyle2 != null ? borderRadiusStyle2.d(getLayoutDirection(), this.context, getBounds().width(), getBounds().height()) : null;
        K6.c cVar = this.borderInsets;
        RectF rectFA = cVar != null ? cVar.a(getLayoutDirection(), this.context) : null;
        if (computedBorderRadiusD != null) {
            RectF rectF = new RectF(getBounds());
            C1950e0 c1950e0 = C1950e0.f25333a;
            path.addRoundRect(rectF, new float[]{c1950e0.b(computedBorderRadiusD.getTopLeft().getHorizontal() + (rectFA != null ? rectFA.left : 0.0f)), c1950e0.b(computedBorderRadiusD.getTopLeft().getVertical() + (rectFA != null ? rectFA.top : 0.0f)), c1950e0.b(computedBorderRadiusD.getTopRight().getHorizontal() + (rectFA != null ? rectFA.right : 0.0f)), c1950e0.b(computedBorderRadiusD.getTopRight().getVertical() + (rectFA != null ? rectFA.top : 0.0f)), c1950e0.b(computedBorderRadiusD.getBottomRight().getHorizontal() + (rectFA != null ? rectFA.right : 0.0f)), c1950e0.b(computedBorderRadiusD.getBottomRight().getVertical() + (rectFA != null ? rectFA.bottom : 0.0f)), c1950e0.b(computedBorderRadiusD.getBottomLeft().getHorizontal() + (rectFA != null ? rectFA.left : 0.0f)), c1950e0.b(computedBorderRadiusD.getBottomLeft().getVertical() + (rectFA != null ? rectFA.bottom : 0.0f))}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final I6.a getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final I6.b getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final K6.c getBorderInsets() {
        return this.borderInsets;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final I6.d getCssBackground() {
        return this.cssBackground;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Drawable getFeedbackUnderlay() {
        return this.feedbackUnderlay;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final LayerDrawable getInnerShadows() {
        return this.innerShadows;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Drawable getOriginalBackground() {
        return this.originalBackground;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final LayerDrawable getOuterShadows() {
        return this.outerShadows;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final I6.j getOutline() {
        return this.outline;
    }

    public final void s(K6.c cVar) {
        this.borderInsets = cVar;
    }

    public final void t(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    public final f v(I6.a background) {
        return A(background, 3, new b(new p(this) { // from class: I6.f.c
            @Override // Mc.m
            public Object get() {
                return ((f) this.receiver).getBackground();
            }

            @Override // Mc.i
            public void set(Object obj) {
                ((f) this.receiver).background = (I6.a) obj;
            }
        }));
    }

    public final f w(I6.b border) {
        return A(border, 4, new d(new p(this) { // from class: I6.f.e
            @Override // Mc.m
            public Object get() {
                return ((f) this.receiver).getBorder();
            }

            @Override // Mc.i
            public void set(Object obj) {
                ((f) this.receiver).border = (I6.b) obj;
            }
        }));
    }

    public final f x(I6.d cssBackground) {
        f fVar = new f(this.context, this.originalBackground, this.outerShadows, cssBackground, this.background, this.border, this.feedbackUnderlay, this.innerShadows, this.outline);
        fVar.borderInsets = this.borderInsets;
        fVar.borderRadius = this.borderRadius;
        return fVar;
    }

    public final f y(Drawable newUnderlay) {
        return A(newUnderlay, 5, new C0055f(new p(this) { // from class: I6.f.g
            @Override // Mc.m
            public Object get() {
                return ((f) this.receiver).getFeedbackUnderlay();
            }

            @Override // Mc.i
            public void set(Object obj) {
                ((f) this.receiver).feedbackUnderlay = (Drawable) obj;
            }
        }));
    }

    public final f z(LayerDrawable innerShadows) {
        return A(innerShadows, 6, new h(new p(this) { // from class: I6.f.i
            @Override // Mc.m
            public Object get() {
                return ((f) this.receiver).getInnerShadows();
            }

            @Override // Mc.i
            public void set(Object obj) {
                ((f) this.receiver).innerShadows = (LayerDrawable) obj;
            }
        }));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, Drawable drawable, LayerDrawable layerDrawable, I6.d dVar, I6.a aVar, I6.b bVar, Drawable drawable2, LayerDrawable layerDrawable2, I6.j jVar) {
        super(new Drawable[0]);
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
        this.originalBackground = drawable;
        this.cssBackground = dVar;
        this.outerShadows = layerDrawable;
        this.background = aVar;
        this.border = bVar;
        this.feedbackUnderlay = drawable2;
        this.innerShadows = layerDrawable2;
        this.outline = jVar;
        setPaddingMode(1);
        g(drawable, 0);
        g(layerDrawable, 1);
        g(dVar, 2);
        g(aVar, 3);
        g(bVar, 4);
        g(drawable2, 5);
        g(layerDrawable2, 6);
        g(jVar, 7);
    }
}
