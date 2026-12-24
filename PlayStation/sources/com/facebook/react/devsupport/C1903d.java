package com.facebook.react.devsupport;

import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.devsupport.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultDevSupportManagerFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0081\u0001\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/facebook/react/devsupport/d;", "Lcom/facebook/react/devsupport/z;", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "Lcom/facebook/react/devsupport/P;", "reactInstanceManagerHelper", "", "packagerPathForJSBundleName", "", "enableOnCreate", "Lj6/i;", "redBoxHandler", "Lj6/a;", "devBundleDownloadListener", "", "minNumShakes", "", "LB6/f;", "customPackagerCommandHandlers", "Ld6/h;", "surfaceDelegateFactory", "Lj6/b;", "devLoadingViewManager", "Lj6/h;", "pausedInDebuggerOverlayManager", "Lj6/d;", "a", "(Landroid/content/Context;Lcom/facebook/react/devsupport/P;Ljava/lang/String;ZLj6/i;Lj6/a;ILjava/util/Map;Ld6/h;Lj6/b;Lj6/h;)Lj6/d;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1903d implements InterfaceC1924z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f24633a = new a(null);

    /* JADX INFO: renamed from: com.facebook.react.devsupport.d$a */
    /* JADX INFO: compiled from: DefaultDevSupportManagerFactory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/facebook/react/devsupport/d$a;", "", "<init>", "()V", "", "DEVSUPPORT_IMPL_PACKAGE", "Ljava/lang/String;", "DEVSUPPORT_IMPL_CLASS", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.facebook.react.devsupport.InterfaceC1924z
    public p151j6.d a(Context applicationContext, P reactInstanceManagerHelper, String packagerPathForJSBundleName, boolean enableOnCreate, p151j6.i redBoxHandler, p151j6.a devBundleDownloadListener, int minNumShakes, Map<String, ? extends B6.f> customPackagerCommandHandlers, p058d6.h surfaceDelegateFactory, p151j6.b devLoadingViewManager, p151j6.h pausedInDebuggerOverlayManager) {
        kotlin.jvm.internal.l.g(applicationContext, "applicationContext");
        kotlin.jvm.internal.l.g(reactInstanceManagerHelper, "reactInstanceManagerHelper");
        if (!enableOnCreate) {
            return new W();
        }
        try {
            String str = "com.facebook.react.devsupport.BridgeDevSupportManager";
            kotlin.jvm.internal.l.f(str, "toString(...)");
            Object objNewInstance = Class.forName(str).getConstructor(Context.class, P.class, String.class, Boolean.TYPE, p151j6.i.class, p151j6.a.class, Integer.TYPE, Map.class, p058d6.h.class, p151j6.b.class, p151j6.h.class).newInstance(applicationContext, reactInstanceManagerHelper, packagerPathForJSBundleName, Boolean.TRUE, redBoxHandler, devBundleDownloadListener, Integer.valueOf(minNumShakes), customPackagerCommandHandlers, surfaceDelegateFactory, devLoadingViewManager, pausedInDebuggerOverlayManager);
            kotlin.jvm.internal.l.e(objNewInstance, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.DevSupportManager");
            return (p151j6.d) objNewInstance;
        } catch (Exception unused) {
            return new O(applicationContext);
        }
    }
}
