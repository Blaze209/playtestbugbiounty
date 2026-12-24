package com.facebook.react.views.image;

import K5.EnumC0787n;
import K6.m;
import O5.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.W;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p105g5.RunnableC2339b;
import p105g5.r;

/* JADX INFO: compiled from: ReactImageView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0004¡\u0001¢\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0014¢\u0006\u0004\b%\u0010\u0018J\u0015\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00162\u0006\u0010.\u001a\u00020*¢\u0006\u0004\b/\u0010-J\u0015\u00101\u001a\u00020\u00162\u0006\u00100\u001a\u00020*¢\u0006\u0004\b1\u0010-J\u0015\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u00020&¢\u0006\u0004\b3\u0010)J\u0015\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u00020&¢\u0006\u0004\b5\u0010)J\u0015\u00108\u001a\u00020\u00162\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\u00020\u00162\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u00162\u0006\u0010B\u001a\u00020&¢\u0006\u0004\bC\u0010)J\u0017\u0010F\u001a\u00020\u00162\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00162\b\u0010H\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bI\u0010#J\u0017\u0010J\u001a\u00020\u00162\b\u0010H\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bJ\u0010#J\u0015\u0010L\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u0014¢\u0006\u0004\bL\u0010\u0018J\u0015\u0010N\u001a\u00020\u00162\u0006\u0010M\u001a\u00020*¢\u0006\u0004\bN\u0010-J\u0017\u0010Q\u001a\u00020\u00162\b\u0010P\u001a\u0004\u0018\u00010O¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0014H\u0016¢\u0006\u0004\bS\u0010\u001aJ\u0017\u0010V\u001a\u00020\u00162\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0016¢\u0006\u0004\bX\u0010\u001cJ\u001f\u0010\\\u001a\u00020\u00162\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010YH\u0007¢\u0006\u0004\b\\\u0010]J/\u0010b\u001a\u00020\u00162\u0006\u0010^\u001a\u00020*2\u0006\u0010_\u001a\u00020*2\u0006\u0010`\u001a\u00020*2\u0006\u0010a\u001a\u00020*H\u0014¢\u0006\u0004\bb\u0010cR$\u0010\u0005\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001d0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010lR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010uR\u0016\u00100\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR \u0010\u0084\u0001\u001a\t\u0018\u00010\u0081\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\"\u0010\u008c\u0001\u001a\u000b\u0012\u0004\u0012\u00020Z\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u008f\u0001\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0091\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010zR\u0018\u0010\u0093\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\u007fR\u001a\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0097\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010tR\u0018\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010\u009b\u0001\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u001aR\u001a\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009c\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006£\u0001"}, d2 = {"Lcom/facebook/react/views/image/h;", "Lk5/d;", "Landroid/content/Context;", "context", "Ld5/b;", "draweeControllerBuilder", "Lcom/facebook/react/views/image/a;", "globalImageLoadListener", "", "callerContext", "<init>", "(Landroid/content/Context;Ld5/b;Lcom/facebook/react/views/image/a;Ljava/lang/Object;)V", "", "cacheControl", "Ly6/a;", "j", "(Ljava/lang/String;)Ly6/a;", "LU5/b$c;", "k", "(Ly6/a;)LU5/b$c;", "", "doResize", "Lqc/E;", "o", "(Z)V", "l", "()Z", "p", "()V", "LR6/a;", "imageSource", "q", "(LR6/a;)Z", "uri", "r", "(Ljava/lang/String;)V", "shouldNotify", "setShouldNotifyLoadEvents", "", "blurRadius", "setBlurRadius", "(F)V", "", "backgroundColor", "setBackgroundColor", "(I)V", "borderColor", "setBorderColor", "overlayColor", "setOverlayColor", "borderWidth", "setBorderWidth", Snapshot.BORDER_RADIUS, "setBorderRadius", "Lg5/r;", "scaleType", "setScaleType", "(Lg5/r;)V", "Landroid/graphics/Shader$TileMode;", "tileMode", "setTileMode", "(Landroid/graphics/Shader$TileMode;)V", "Lcom/facebook/react/views/image/c;", "resizeMethod", "setResizeMethod", "(Lcom/facebook/react/views/image/c;)V", "multiplier", "setResizeMultiplier", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "setSource", "(Lcom/facebook/react/bridge/ReadableArray;)V", "name", "setDefaultSource", "setLoadingIndicatorSource", "enabled", "setProgressiveRenderingEnabled", "durationMs", "setFadeDuration", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "setHeaders", "(Lcom/facebook/react/bridge/ReadableMap;)V", "hasOverlappingRendering", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "n", "Ld5/d;", "LO5/l;", "controllerListener", "setControllerListener", "(Ld5/d;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "A", "Ld5/b;", "B", "Ljava/lang/Object;", "", "C", "Ljava/util/List;", "D", "LR6/a;", "getImageSource$ReactAndroid_release", "()LR6/a;", "setImageSource$ReactAndroid_release", "(LR6/a;)V", "E", "cachedImageSource", "Landroid/graphics/drawable/Drawable;", "F", "Landroid/graphics/drawable/Drawable;", "defaultImageDrawable", "G", "loadingImageDrawable", "H", "I", "Lg5/r;", "J", "Landroid/graphics/Shader$TileMode;", "K", "Z", "isDirty", "Lcom/facebook/react/views/image/h$b;", "L", "Lcom/facebook/react/views/image/h$b;", "tilePostprocessor", "LT5/a;", "M", "LT5/a;", "iterativeBoxBlurPostProcessor", "Lcom/facebook/react/views/image/g;", "N", "Lcom/facebook/react/views/image/g;", "downloadListener", "O", "Ld5/d;", "controllerForTesting", "P", "fadeDurationMs", "Q", "progressiveRenderingEnabled", "R", "Lcom/facebook/react/bridge/ReadableMap;", "S", "resizeMultiplier", "T", "Lcom/facebook/react/views/image/c;", "m", "isTiled", "LJ5/f;", "getResizeOptions", "()LJ5/f;", "resizeOptions", "U", "b", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h extends p165k5.d {

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final Matrix f25610V = new Matrix();

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final p057d5.b<?, ?, ?, ?> draweeControllerBuilder;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Object callerContext;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final List<R6.a> sources;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private R6.a imageSource;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private R6.a cachedImageSource;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private Drawable defaultImageDrawable;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private Drawable loadingImageDrawable;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private int overlayColor;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private r scaleType;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private Shader.TileMode tileMode;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private b tilePostprocessor;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private T5.a iterativeBoxBlurPostProcessor;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private g<l> downloadListener;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private p057d5.d<l> controllerForTesting;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private int fadeDurationMs;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private boolean progressiveRenderingEnabled;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private ReadableMap headers;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private float resizeMultiplier;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private com.facebook.react.views.image.c resizeMethod;

    /* JADX INFO: renamed from: com.facebook.react.views.image.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReactImageView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/views/image/h$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lh5/a;", "b", "(Landroid/content/Context;)Lh5/a;", "", "REMOTE_IMAGE_FADE_DURATION_MS", "I", "Landroid/graphics/Matrix;", "tileMatrix", "Landroid/graphics/Matrix;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final p120h5.a b(Context context) {
            p120h5.b bVar = new p120h5.b(context.getResources());
            p120h5.d dVarA = p120h5.d.a(0.0f);
            dVarA.o(true);
            p120h5.a aVarA = bVar.u(dVarA).a();
            kotlin.jvm.internal.l.f(aVarA, "build(...)");
            return aVarA;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ReactImageView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/views/image/h$b;", "LU5/a;", "<init>", "(Lcom/facebook/react/views/image/h;)V", "Landroid/graphics/Bitmap;", "source", "LH5/d;", "bitmapFactory", "LP4/a;", "a", "(Landroid/graphics/Bitmap;LH5/d;)LP4/a;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class b extends U5.a {
        public b() {
        }

        @Override // U5.a, U5.d
        public P4.a<Bitmap> a(Bitmap source, H5.d bitmapFactory) {
            kotlin.jvm.internal.l.g(source, "source");
            kotlin.jvm.internal.l.g(bitmapFactory, "bitmapFactory");
            Rect rect = new Rect(0, 0, h.this.getWidth(), h.this.getHeight());
            h.this.scaleType.a(h.f25610V, rect, source.getWidth(), source.getHeight(), 0.0f, 0.0f);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            BitmapShader bitmapShader = new BitmapShader(source, h.this.tileMode, h.this.tileMode);
            bitmapShader.setLocalMatrix(h.f25610V);
            paint.setShader(bitmapShader);
            P4.a<Bitmap> aVarA = bitmapFactory.a(h.this.getWidth(), h.this.getHeight());
            kotlin.jvm.internal.l.f(aVarA, "createBitmap(...)");
            try {
                new Canvas(aVarA.m0()).drawRect(rect, paint);
                P4.a<Bitmap> aVarClone = aVarA.clone();
                kotlin.jvm.internal.l.f(aVarClone, "clone(...)");
                return aVarClone;
            } finally {
                P4.a.i0(aVarA);
            }
        }
    }

    /* JADX INFO: compiled from: ReactImageView.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f25633b;

        static {
            int[] iArr = new int[p376y6.a.values().length];
            try {
                iArr[p376y6.a.ONLY_IF_CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f25632a = iArr;
            int[] iArr2 = new int[com.facebook.react.views.image.c.values().length];
            try {
                iArr2[com.facebook.react.views.image.c.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[com.facebook.react.views.image.c.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            f25633b = iArr2;
        }
    }

    /* JADX INFO: compiled from: ReactImageView.kt */
    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/facebook/react/views/image/h$d", "Lcom/facebook/react/views/image/g;", "LO5/l;", "", "loaded", "total", "Lqc/E;", "x", "(II)V", "", "id", "", "callerContext", "p", "(Ljava/lang/String;Ljava/lang/Object;)V", "imageInfo", "Landroid/graphics/drawable/Animatable;", "animatable", "y", "(Ljava/lang/String;LO5/l;Landroid/graphics/drawable/Animatable;)V", "", "throwable", "k", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends g<l> {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ EventDispatcher f25634y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ h f25635z;

        d(EventDispatcher eventDispatcher, h hVar) {
            this.f25634y = eventDispatcher;
            this.f25635z = hVar;
        }

        @Override // p057d5.d
        public void k(String id2, Throwable throwable) {
            kotlin.jvm.internal.l.g(id2, "id");
            kotlin.jvm.internal.l.g(throwable, "throwable");
            EventDispatcher eventDispatcher = this.f25634y;
            if (eventDispatcher == null) {
                return;
            }
            eventDispatcher.c(com.facebook.react.views.image.b.INSTANCE.a(J0.f(this.f25635z), this.f25635z.getId(), throwable));
        }

        @Override // p057d5.d
        public void p(String id2, Object callerContext) {
            kotlin.jvm.internal.l.g(id2, "id");
            EventDispatcher eventDispatcher = this.f25634y;
            if (eventDispatcher == null) {
                return;
            }
            eventDispatcher.c(com.facebook.react.views.image.b.INSTANCE.d(J0.f(this.f25635z), this.f25635z.getId()));
        }

        @Override // com.facebook.react.views.image.g
        public void x(int loaded, int total) {
            if (this.f25634y == null || this.f25635z.getImageSource() == null) {
                return;
            }
            EventDispatcher eventDispatcher = this.f25634y;
            com.facebook.react.views.image.b.Companion companion = com.facebook.react.views.image.b.INSTANCE;
            int iF = J0.f(this.f25635z);
            int id2 = this.f25635z.getId();
            R6.a imageSource = this.f25635z.getImageSource();
            eventDispatcher.c(companion.e(iF, id2, imageSource != null ? imageSource.getSource() : null, loaded, total));
        }

        @Override // p057d5.d
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void g(String id2, l imageInfo, Animatable animatable) {
            EventDispatcher eventDispatcher;
            kotlin.jvm.internal.l.g(id2, "id");
            if (imageInfo == null || this.f25635z.getImageSource() == null || (eventDispatcher = this.f25634y) == null) {
                return;
            }
            com.facebook.react.views.image.b.Companion companion = com.facebook.react.views.image.b.INSTANCE;
            int iF = J0.f(this.f25635z);
            int id3 = this.f25635z.getId();
            R6.a imageSource = this.f25635z.getImageSource();
            eventDispatcher.c(companion.c(iF, id3, imageSource != null ? imageSource.getSource() : null, imageInfo.getWidth(), imageInfo.getHeight()));
            this.f25634y.c(companion.b(J0.f(this.f25635z), this.f25635z.getId()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, p057d5.b<?, ?, ?, ?> draweeControllerBuilder, a aVar, Object obj) {
        super(context, INSTANCE.b(context));
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(draweeControllerBuilder, "draweeControllerBuilder");
        this.draweeControllerBuilder = draweeControllerBuilder;
        this.callerContext = obj;
        this.sources = new ArrayList();
        this.scaleType = com.facebook.react.views.image.d.b();
        this.tileMode = com.facebook.react.views.image.d.a();
        this.fadeDurationMs = -1;
        this.resizeMultiplier = 1.0f;
        this.resizeMethod = com.facebook.react.views.image.c.AUTO;
        setLegacyVisibilityHandlingEnabled(true);
    }

    private final J5.f getResizeOptions() {
        int iRound = Math.round(getWidth() * this.resizeMultiplier);
        int iRound2 = Math.round(getHeight() * this.resizeMultiplier);
        if (iRound <= 0 || iRound2 <= 0) {
            return null;
        }
        return new J5.f(iRound, iRound2, 0.0f, 0.0f, 12, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r2.equals("default") == false) goto L19;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p376y6.a j(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L39
            int r0 = r2.hashCode()
            switch(r0) {
                case -1564134880: goto L2b;
                case -934641255: goto L1f;
                case 706834161: goto L13;
                case 1544803905: goto La;
                default: goto L9;
            }
        L9:
            goto L33
        La:
            java.lang.String r0 = "default"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L39
            goto L33
        L13:
            java.lang.String r0 = "only-if-cached"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1c
            goto L33
        L1c:
            y6.a r2 = p376y6.a.ONLY_IF_CACHED
            goto L3b
        L1f:
            java.lang.String r0 = "reload"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L28
            goto L33
        L28:
            y6.a r2 = p376y6.a.RELOAD
            goto L3b
        L2b:
            java.lang.String r0 = "force-cache"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L36
        L33:
            y6.a r2 = p376y6.a.DEFAULT
            goto L3b
        L36:
            y6.a r2 = p376y6.a.FORCE_CACHE
            goto L3b
        L39:
            y6.a r2 = p376y6.a.DEFAULT
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.h.j(java.lang.String):y6.a");
    }

    private final U5.b.c k(p376y6.a cacheControl) {
        return c.f25632a[cacheControl.ordinal()] == 1 ? U5.b.c.DISK_CACHE : U5.b.c.FULL_FETCH;
    }

    private final boolean l() {
        return this.sources.size() > 1;
    }

    private final boolean m() {
        return this.tileMode != Shader.TileMode.CLAMP;
    }

    private final void o(boolean doResize) {
        R6.a aVar = this.imageSource;
        if (aVar == null) {
            return;
        }
        Uri uri = aVar.getUri();
        p376y6.a cacheControl = aVar.getCacheControl();
        U5.b.c cVarK = k(cacheControl);
        ArrayList arrayList = new ArrayList();
        T5.a aVar2 = this.iterativeBoxBlurPostProcessor;
        if (aVar2 != null) {
            arrayList.add(aVar2);
        }
        b bVar = this.tilePostprocessor;
        if (bVar != null) {
            arrayList.add(bVar);
        }
        U5.d dVarA = e.INSTANCE.a(arrayList);
        J5.f resizeOptions = doResize ? getResizeOptions() : null;
        if (cacheControl == p376y6.a.RELOAD) {
            Z4.d.a().g(uri);
        }
        U5.c cVarI = U5.c.x(uri).J(dVarA).N(resizeOptions).y(true).K(this.progressiveRenderingEnabled).I(cVarK);
        com.facebook.react.views.image.c cVar = this.resizeMethod;
        com.facebook.react.views.image.c cVar2 = com.facebook.react.views.image.c.NONE;
        if (cVar == cVar2) {
            cVarI.E(EnumC0787n.NEVER);
        }
        p376y6.b.Companion companion = p376y6.b.INSTANCE;
        kotlin.jvm.internal.l.d(cVarI);
        p376y6.b bVarB = companion.b(cVarI, this.headers, cacheControl);
        p057d5.b<?, ?, ?, ?> bVar2 = this.draweeControllerBuilder;
        kotlin.jvm.internal.l.e(bVar2, "null cannot be cast to non-null type com.facebook.drawee.controller.AbstractDraweeControllerBuilder<*, com.facebook.imagepipeline.request.ImageRequest, com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>, com.facebook.imagepipeline.image.ImageInfo>");
        bVar2.A();
        bVar2.E(bVarB).B(true).a(getController());
        Object obj = this.callerContext;
        if (obj != null) {
            kotlin.jvm.internal.l.f(bVar2.C(obj), "setCallerContext(...)");
        }
        R6.a aVar3 = this.cachedImageSource;
        if (aVar3 != null) {
            U5.c cVarK2 = U5.c.x(aVar3.getUri()).J(dVarA).N(resizeOptions).y(true).K(this.progressiveRenderingEnabled);
            if (this.resizeMethod == cVar2) {
                cVarK2.E(EnumC0787n.NEVER);
            }
            kotlin.jvm.internal.l.f(bVar2.F(cVarK2.a()), "setLowResImageRequest(...)");
        }
        g<l> gVar = this.downloadListener;
        if (gVar == null || this.controllerForTesting == null) {
            p057d5.d<l> dVar = this.controllerForTesting;
            if (dVar != null) {
                bVar2.D(dVar);
            } else if (gVar != null) {
                bVar2.D(gVar);
            }
        } else {
            p057d5.f fVar = new p057d5.f();
            fVar.a(this.downloadListener);
            fVar.a(this.controllerForTesting);
            bVar2.D(fVar);
        }
        if (this.downloadListener != null) {
            getHierarchy().y(this.downloadListener);
        }
        setController(bVar2.b());
        bVar2.A();
    }

    private final void p() {
        this.imageSource = null;
        if (this.sources.isEmpty()) {
            List<R6.a> list = this.sources;
            R6.a.Companion companion = R6.a.INSTANCE;
            Context context = getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            list.add(companion.a(context));
        } else if (l()) {
            R6.b.a aVarA = R6.b.a(getWidth(), getHeight(), this.sources);
            this.imageSource = aVarA.bestResult;
            this.cachedImageSource = aVarA.bestResultInCache;
            return;
        }
        this.imageSource = this.sources.get(0);
    }

    private final boolean q(R6.a imageSource) {
        int i10 = c.f25633b[this.resizeMethod.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
        } else if (!T4.f.l(imageSource.getUri()) && !T4.f.m(imageSource.getUri())) {
            return false;
        }
        return true;
    }

    private final void r(String uri) {
        if (!p090f6.a.DEBUG || p211n6.b.e()) {
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        M6.c.d((ReactContext) context, "ReactImageView: Image source \"" + uri + "\" doesn't exist");
    }

    /* JADX INFO: renamed from: getImageSource$ReactAndroid_release, reason: from getter */
    public final R6.a getImageSource() {
        return this.imageSource;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public final void n() {
        if (this.isDirty) {
            if (!l() || (getWidth() > 0 && getHeight() > 0)) {
                p();
                R6.a aVar = this.imageSource;
                if (aVar == null) {
                    return;
                }
                boolean zQ = q(aVar);
                if (!zQ || (getWidth() > 0 && getHeight() > 0)) {
                    if (!m() || (getWidth() > 0 && getHeight() > 0)) {
                        p120h5.a hierarchy = getHierarchy();
                        hierarchy.t(this.scaleType);
                        Drawable drawable = this.defaultImageDrawable;
                        if (drawable != null) {
                            hierarchy.w(drawable, this.scaleType);
                        }
                        Drawable drawable2 = this.loadingImageDrawable;
                        if (drawable2 != null) {
                            hierarchy.w(drawable2, r.f34039g);
                        }
                        p120h5.d dVarO = hierarchy.o();
                        if (dVarO != null) {
                            int i10 = this.overlayColor;
                            if (i10 != 0) {
                                dVarO.n(i10);
                            } else {
                                dVarO.p(h5.d.a.BITMAP_ONLY);
                            }
                            hierarchy.z(dVarO);
                        }
                        int i11 = this.fadeDurationMs;
                        if (i11 < 0) {
                            i11 = aVar.get_isResource() ? 0 : 300;
                        }
                        hierarchy.v(i11);
                        o(zQ);
                        this.isDirty = false;
                    }
                }
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.l.g(canvas, "canvas");
        C1941a.a(this, canvas);
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e10) {
            if (this.downloadListener != null) {
                Context context = getContext();
                kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcherC = J0.c((ReactContext) context, getId());
                if (eventDispatcherC != null) {
                    eventDispatcherC.c(com.facebook.react.views.image.b.INSTANCE.a(J0.f(this), getId(), e10));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        if (w10 <= 0 || h10 <= 0) {
            return;
        }
        this.isDirty = this.isDirty || l() || m();
        n();
    }

    @Override // android.view.View
    public void setBackgroundColor(int backgroundColor) {
        C1941a.o(this, Integer.valueOf(backgroundColor));
    }

    public final void setBlurRadius(float blurRadius) {
        int iB = ((int) C1950e0.f25333a.b(blurRadius)) / 2;
        this.iterativeBoxBlurPostProcessor = iB == 0 ? null : new T5.a(2, iB);
        this.isDirty = true;
    }

    public final void setBorderColor(int borderColor) {
        C1941a.q(this, m.ALL, Integer.valueOf(borderColor));
    }

    public final void setBorderRadius(float borderRadius) {
        C1941a.r(this, K6.d.BORDER_RADIUS, Float.isNaN(borderRadius) ? null : new LengthPercentage(C1950e0.f25333a.d(borderRadius), W.POINT));
    }

    public final void setBorderWidth(float borderWidth) {
        C1941a.t(this, m.ALL, Float.valueOf(borderWidth));
    }

    public final void setControllerListener(p057d5.d<l> controllerListener) {
        this.controllerForTesting = controllerListener;
        this.isDirty = true;
        n();
    }

    public final void setDefaultSource(String name) {
        R6.c cVarA = R6.c.INSTANCE.a();
        Context context = getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        Drawable drawableE = cVarA.e(context, name);
        if (kotlin.jvm.internal.l.c(this.defaultImageDrawable, drawableE)) {
            return;
        }
        this.defaultImageDrawable = drawableE;
        this.isDirty = true;
    }

    public final void setFadeDuration(int durationMs) {
        this.fadeDurationMs = durationMs;
    }

    public final void setHeaders(ReadableMap headers) {
        this.headers = headers;
    }

    public final void setImageSource$ReactAndroid_release(R6.a aVar) {
        this.imageSource = aVar;
    }

    public final void setLoadingIndicatorSource(String name) {
        R6.c cVarA = R6.c.INSTANCE.a();
        Context context = getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        Drawable drawableE = cVarA.e(context, name);
        RunnableC2339b runnableC2339b = drawableE != null ? new RunnableC2339b(drawableE, 1000) : null;
        if (kotlin.jvm.internal.l.c(this.loadingImageDrawable, runnableC2339b)) {
            return;
        }
        this.loadingImageDrawable = runnableC2339b;
        this.isDirty = true;
    }

    public final void setOverlayColor(int overlayColor) {
        if (this.overlayColor != overlayColor) {
            this.overlayColor = overlayColor;
            this.isDirty = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean enabled) {
        this.progressiveRenderingEnabled = enabled;
    }

    public final void setResizeMethod(com.facebook.react.views.image.c resizeMethod) {
        kotlin.jvm.internal.l.g(resizeMethod, "resizeMethod");
        if (this.resizeMethod != resizeMethod) {
            this.resizeMethod = resizeMethod;
            this.isDirty = true;
        }
    }

    public final void setResizeMultiplier(float multiplier) {
        if (Math.abs(this.resizeMultiplier - multiplier) > 9.999999747378752E-5d) {
            this.resizeMultiplier = multiplier;
            this.isDirty = true;
        }
    }

    public final void setScaleType(r scaleType) {
        kotlin.jvm.internal.l.g(scaleType, "scaleType");
        if (this.scaleType != scaleType) {
            this.scaleType = scaleType;
            this.isDirty = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean shouldNotify) {
        if (shouldNotify == (this.downloadListener != null)) {
            return;
        }
        if (shouldNotify) {
            Context context = getContext();
            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.downloadListener = new d(J0.c((ReactContext) context, getId()), this);
        } else {
            this.downloadListener = null;
        }
        this.isDirty = true;
    }

    public final void setSource(ReadableArray sources) {
        ArrayList arrayList = new ArrayList();
        if (sources == null || sources.size() == 0) {
            R6.a.Companion companion = R6.a.INSTANCE;
            Context context = getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            arrayList.add(companion.a(context));
        } else {
            if (sources.size() == 1) {
                ReadableMap map = sources.getMap(0);
                if (map == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                p376y6.a aVarJ = j(map.getString("cache"));
                Context context2 = getContext();
                kotlin.jvm.internal.l.f(context2, "getContext(...)");
                R6.a aVar = new R6.a(context2, map.getString("uri"), 0.0d, 0.0d, aVarJ, 12, null);
                if (kotlin.jvm.internal.l.c(Uri.EMPTY, aVar.getUri())) {
                    r(map.getString("uri"));
                    R6.a.Companion companion2 = R6.a.INSTANCE;
                    Context context3 = getContext();
                    kotlin.jvm.internal.l.f(context3, "getContext(...)");
                    aVar = companion2.a(context3);
                }
                arrayList.add(aVar);
            } else {
                int size = sources.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ReadableMap map2 = sources.getMap(i10);
                    if (map2 != null) {
                        p376y6.a aVarJ2 = j(map2.getString("cache"));
                        Context context4 = getContext();
                        kotlin.jvm.internal.l.f(context4, "getContext(...)");
                        R6.a aVar2 = new R6.a(context4, map2.getString("uri"), map2.getDouble(Snapshot.WIDTH), map2.getDouble(Snapshot.HEIGHT), aVarJ2);
                        if (kotlin.jvm.internal.l.c(Uri.EMPTY, aVar2.getUri())) {
                            r(map2.getString("uri"));
                            R6.a.Companion companion3 = R6.a.INSTANCE;
                            Context context5 = getContext();
                            kotlin.jvm.internal.l.f(context5, "getContext(...)");
                            aVar2 = companion3.a(context5);
                        }
                        arrayList.add(aVar2);
                    }
                }
            }
        }
        if (kotlin.jvm.internal.l.c(this.sources, arrayList)) {
            return;
        }
        this.sources.clear();
        this.sources.addAll(arrayList);
        this.isDirty = true;
    }

    public final void setTileMode(Shader.TileMode tileMode) {
        kotlin.jvm.internal.l.g(tileMode, "tileMode");
        if (this.tileMode != tileMode) {
            this.tileMode = tileMode;
            this.tilePostprocessor = m() ? new b() : null;
            this.isDirty = true;
        }
    }
}
