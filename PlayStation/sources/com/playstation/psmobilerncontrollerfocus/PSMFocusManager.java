package com.playstation.psmobilerncontrollerfocus;

import Fc.p;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.playstation.psmobilerncontrollerfocus.PSMFocusManager;
import com.rnlineargradient.LinearGradientManager;
import io.branch.rnbranch.RNBranchModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p335va.j;
import p350wa.c;
import p350wa.i;

/* JADX INFO: compiled from: PSMFocusManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = PSMFocusManager.NAME)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0013\b\u0007\u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u0002:\u0004\u0081\u0001\u0082\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u00152\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\n2\u0006\u0010#\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J)\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0013H\u0002¢\u0006\u0004\b,\u0010-J+\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010.\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b/\u00100J#\u00102\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\u001bJ\u001f\u00105\u001a\u00020\n2\u0006\u0010.\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b5\u0010*J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\u001eH\u0002¢\u0006\u0004\b7\u0010!J\u000f\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u0010\u001bJ\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\u001bJ\u0015\u0010:\u001a\u00020\n2\u0006\u00101\u001a\u00020\b¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\n¢\u0006\u0004\b<\u0010\u001bJ\u0017\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020'H\u0007¢\u0006\u0004\bB\u0010CJ)\u0010H\u001a\u00020\n2\u0006\u0010D\u001a\u00020'2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010G\u001a\u00020\bH\u0007¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020\bH\u0007¢\u0006\u0004\bK\u0010;J\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020LH\u0007¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020=H\u0007¢\u0006\u0004\bQ\u0010@J!\u0010T\u001a\u00020\n2\b\u0010R\u001a\u0004\u0018\u00010\b2\u0006\u0010S\u001a\u00020'H\u0007¢\u0006\u0004\bT\u0010*J\u0019\u0010U\u001a\u00020\n2\b\u0010R\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bU\u0010;J\u000f\u0010V\u001a\u00020\nH\u0007¢\u0006\u0004\bV\u0010\u001bJ\u000f\u0010W\u001a\u00020\nH\u0007¢\u0006\u0004\bW\u0010\u001bJ\u000f\u0010X\u001a\u00020\nH\u0007¢\u0006\u0004\bX\u0010\u001bJ\u000f\u0010Y\u001a\u00020\nH\u0007¢\u0006\u0004\bY\u0010\u001bJ\u0017\u0010[\u001a\u00020\n2\u0006\u0010Z\u001a\u00020'H\u0007¢\u0006\u0004\b[\u0010CJ\u0017\u0010]\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\bH\u0007¢\u0006\u0004\b]\u0010;J\u0017\u0010`\u001a\u00020\n2\u0006\u0010_\u001a\u00020^H\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\n2\u0006\u0010Z\u001a\u00020'H\u0007¢\u0006\u0004\bb\u0010CJ\u0017\u0010c\u001a\u00020\n2\u0006\u0010Z\u001a\u00020'H\u0007¢\u0006\u0004\bc\u0010CJ\u0017\u0010d\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\bH\u0007¢\u0006\u0004\bd\u0010;J\r\u0010e\u001a\u00020\n¢\u0006\u0004\be\u0010\u001bJ\u000f\u0010f\u001a\u00020\bH\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bh\u0010!J\u0017\u0010i\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bi\u0010!R\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010m\u001a\u00020'8\u0002X\u0082D¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010oR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR \u0010s\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010rR\u0016\u0010t\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010nR\u0016\u0010u\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\"\u0010w\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010n\u001a\u0004\bx\u0010y\"\u0004\bz\u0010CR\"\u0010{\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010n\u001a\u0004\b|\u0010y\"\u0004\b}\u0010CR\u0011\u0010\u007f\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b~\u0010y¨\u0006\u0083\u0001"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/PSMFocusManager;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lwa/a$b;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactApplicationContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/Function0;", "", "msgClosure", "Lqc/E;", "logDebug", "(LFc/a;)V", "", "", RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, "Lcom/facebook/react/bridge/WritableMap;", "paramsToWriteableMap", "(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;", "", "list", "Lcom/facebook/react/bridge/WritableArray;", "listToWriteableArray", "(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;", "sendEvent", "(Ljava/util/Map;)V", "startObservers", "()V", "cancelActivity", "registerPreconnectedControllers", "Lwa/a$c;", "controller", "observeConnectionEvents", "(Lwa/a$c;)V", "observeDisconnectionEvents", "pressedButton", "Lcom/playstation/psmobilerncontrollerfocus/e$a;", "getSearchDirectionFromButton", "(Ljava/lang/String;)Lcom/playstation/psmobilerncontrollerfocus/e$a;", "", "isPress", "handleButtonOnPressEvents", "(Ljava/lang/String;Z)V", "controllers", "buildControllerConnectionStatusEvent", "(Ljava/util/List;)Ljava/util/Map;", "buttonId", "buildButtonPressEvent", "(Ljava/lang/String;Z)Ljava/util/Map;", "focusPath", "buildFocusEvent", "(Ljava/lang/String;)Ljava/util/Map;", "sendControllerConnectionStatusEvent", "sendButtonPressEvent", "gameController", "registerButtonPressEvents", "startObserving", "stopObserving", "sendFocusEvent", "(Ljava/lang/String;)V", "updateFocusHighlightSettings", "Lcom/facebook/react/bridge/ReadableArray;", LinearGradientManager.PROP_COLORS, "updateHighlightStyle", "(Lcom/facebook/react/bridge/ReadableArray;)V", "animated", "updateFocusHighlightAnimated", "(Z)V", "enabled", "Lcom/facebook/react/bridge/ReadableMap;", "soundConfig", "focusMoved", "updateSoundConfig", "(ZLcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)V", "key", "playSound", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "supportedEvents", "(Lcom/facebook/react/bridge/Promise;)V", "strings", "updateButtonEventAllowList", "string", "fromTouch", "requestFocus", "recoverFocus", "clearFocus", "enableFocus", "disableFocus", "hideFocus", "value", "autoRepeatRespectsParentBounds", "eventName", "addListener", "", "count", "removeListeners", "(I)V", "updateAccessibilityEnabled", "updateRemoteEnabled", "updateActiveContainer", "resetPressedState", "getName", "()Ljava/lang/String;", "didConnect", "didDisconnect", "Landroid/os/Handler;", "mainThreadHandler", "Landroid/os/Handler;", "loggingEnabled", "Z", "Ljava/util/List;", "", "isPressed", "Ljava/util/Map;", "buttonEventAllowList", "hasListeners", "listenerCount", "I", "focusEnabled", "getFocusEnabled", "()Z", "setFocusEnabled", "accessibilityEnabled", "getAccessibilityEnabled", "setAccessibilityEnabled", "getHasController", "hasController", "Companion", "a", "b", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PSMFocusManager extends ReactContextBaseJavaModule implements wa.a.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NAME = "PSMFocusManager";
    public static final float autoRepeatDelay = 0.3f;
    public static final float autoRepeatInterval = 0.1f;
    public static final String buttonPressEvent = "buttonPressEvent";
    public static final String controllerConnectionStatusEvent = "controllerConnectionStatusEvent";
    public static final String focusEvent = "focusEvent";
    public static final String psmControllerEvent = "PSMControllerEvent";
    private static PSMFocusManager shared;
    private boolean accessibilityEnabled;
    private final Map<String, Boolean> buttonEventAllowList;
    private List<? extends wa.a.c> controllers;
    private boolean focusEnabled;
    private boolean hasListeners;
    private final Map<String, Boolean> isPressed;
    private int listenerCount;
    private final boolean loggingEnabled;
    private final Handler mainThreadHandler;

    /* JADX INFO: compiled from: PSMFocusManager.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003R\"\u0010\u0014\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/PSMFocusManager$a;", "", "<init>", "()V", "Lcom/playstation/psmobilerncontrollerfocus/e$a;", "direction", "Lqc/E;", "e", "(Lcom/playstation/psmobilerncontrollerfocus/e$a;)V", "g", "", "pressed", "b", "(Lcom/playstation/psmobilerncontrollerfocus/e$a;Z)V", "c", "Z", "getAutoRepeatRespectsBounds", "()Z", "d", "(Z)V", "autoRepeatRespectsBounds", "", "Ljava/util/List;", "repeatStack", "Landroid/os/Handler;", "Landroid/os/Handler;", "autoRepeatHandler", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "autoRepeatedFocusNextTask", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static boolean autoRepeatRespectsBounds;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private static Runnable autoRepeatedFocusNextTask;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f29540a = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final List<e.a> repeatStack = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private static final Handler autoRepeatHandler = new Handler(Looper.getMainLooper());

        private a() {
        }

        private final void e(final e.a direction) {
            final float f10 = 100.0f;
            Runnable runnable = new Runnable() { // from class: va.i
                @Override // java.lang.Runnable
                public final void run() {
                    PSMFocusManager.a.f(direction, f10);
                }
            };
            autoRepeatedFocusNextTask = runnable;
            autoRepeatHandler.postDelayed(runnable, (long) 300.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(e.a aVar, float f10) {
            e.f29567a.n(aVar, autoRepeatRespectsBounds);
            Runnable runnable = autoRepeatedFocusNextTask;
            if (runnable != null) {
                autoRepeatHandler.postDelayed(runnable, (long) f10);
            }
        }

        private final void g() {
            Runnable runnable = autoRepeatedFocusNextTask;
            if (runnable != null) {
                autoRepeatHandler.removeCallbacks(runnable);
            }
            autoRepeatedFocusNextTask = null;
        }

        public final void b(e.a direction, boolean pressed) {
            l.g(direction, "direction");
            List<e.a> list = repeatStack;
            e.a aVar = (e.a) C3181o.i0(list);
            if (!pressed) {
                list.remove(direction);
            } else if (!list.contains(direction)) {
                list.add(direction);
            }
            e.a aVar2 = (e.a) C3181o.i0(list);
            if (aVar2 == aVar) {
                return;
            }
            g();
            if (aVar2 != null) {
                e(aVar2);
            }
        }

        public final void c() {
            repeatStack.clear();
            g();
        }

        public final void d(boolean z10) {
            autoRepeatRespectsBounds = z10;
        }
    }

    /* JADX INFO: renamed from: com.playstation.psmobilerncontrollerfocus.PSMFocusManager$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PSMFocusManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/PSMFocusManager$b;", "", "<init>", "()V", "Lcom/playstation/psmobilerncontrollerfocus/PSMFocusManager;", "value", "shared", "Lcom/playstation/psmobilerncontrollerfocus/PSMFocusManager;", "a", "()Lcom/playstation/psmobilerncontrollerfocus/PSMFocusManager;", "", PSMFocusManager.controllerConnectionStatusEvent, "Ljava/lang/String;", PSMFocusManager.buttonPressEvent, PSMFocusManager.focusEvent, "", "autoRepeatDelay", "F", "autoRepeatInterval", "NAME", "psmControllerEvent", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PSMFocusManager a() {
            return PSMFocusManager.shared;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PSMFocusManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        l.g(reactApplicationContext, "reactApplicationContext");
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
        this.controllers = C3181o.l();
        this.isPressed = new LinkedHashMap();
        this.buttonEventAllowList = new LinkedHashMap();
        if (this.loggingEnabled) {
            Log.d(NAME, "init");
        }
        shared = this;
        i.o(i.f48158a, reactApplicationContext, null, 2, null);
        registerPreconnectedControllers();
        startObservers();
    }

    private final Map<String, String> buildButtonPressEvent(String buttonId, boolean isPress) {
        return I.l(t.a("type", buttonPressEvent), t.a("subType", isPress ? "onPress" : "onRelease"), t.a("buttonId", buttonId));
    }

    private final Map<String, Object> buildControllerConnectionStatusEvent(List<? extends wa.a.c> controllers) {
        ArrayList arrayList = new ArrayList(C3181o.w(controllers, 10));
        for (wa.a.c cVar : controllers) {
            arrayList.add(I.l(t.a("vendor", cVar.getVendorName()), t.a("type", cVar.getProductCategory()), t.a("hasPSShapes", Boolean.valueOf(cVar.getHasPSShapes())), t.a("directlyAttached", Boolean.valueOf(cVar.getIsAttachedToDevice()))));
        }
        return I.l(t.a("type", controllerConnectionStatusEvent), t.a("hasController", Boolean.valueOf(getHasController())), t.a("connectedControllers", arrayList));
    }

    private final Map<String, Object> buildFocusEvent(String focusPath) {
        return I.l(t.a("type", focusEvent), t.a("focusPath", focusPath));
    }

    private final void cancelActivity() {
        if (this.loggingEnabled) {
            Log.d(NAME, "cancelActivity");
        }
        p350wa.a.INSTANCE.c(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r2.equals("LEFT_STICK_UP") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (r2.equals("DPAD_RIGHT") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r2.equals("LEFT_STICK_RIGHT") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
    
        if (r2.equals("DPAD_LEFT") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004a, code lost:
    
        if (r2.equals("DPAD_DOWN") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r2.equals("DPAD_UP") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        return com.playstation.psmobilerncontrollerfocus.e.a.up;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return com.playstation.psmobilerncontrollerfocus.e.a.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return com.playstation.psmobilerncontrollerfocus.e.a.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return com.playstation.psmobilerncontrollerfocus.e.a.down;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r2.equals("LEFT_STICK_LEFT") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r2.equals("LEFT_STICK_DOWN") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.playstation.psmobilerncontrollerfocus.e.a getSearchDirectionFromButton(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -1721778389: goto L50;
                case -1067127502: goto L44;
                case -1066899305: goto L38;
                case 468198709: goto L2c;
                case 1291520876: goto L23;
                case 1338057218: goto L1a;
                case 1677260361: goto L11;
                case 1677488558: goto L8;
                default: goto L7;
            }
        L7:
            goto L58
        L8:
            java.lang.String r0 = "LEFT_STICK_LEFT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L41
            goto L58
        L11:
            java.lang.String r0 = "LEFT_STICK_DOWN"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L4d
            goto L58
        L1a:
            java.lang.String r0 = "LEFT_STICK_UP"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L5a
            goto L58
        L23:
            java.lang.String r0 = "DPAD_RIGHT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L35
            goto L58
        L2c:
            java.lang.String r0 = "LEFT_STICK_RIGHT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L35
            goto L58
        L35:
            com.playstation.psmobilerncontrollerfocus.e$a r2 = com.playstation.psmobilerncontrollerfocus.e.a.right
            goto L5c
        L38:
            java.lang.String r0 = "DPAD_LEFT"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L41
            goto L58
        L41:
            com.playstation.psmobilerncontrollerfocus.e$a r2 = com.playstation.psmobilerncontrollerfocus.e.a.left
            goto L5c
        L44:
            java.lang.String r0 = "DPAD_DOWN"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L4d
            goto L58
        L4d:
            com.playstation.psmobilerncontrollerfocus.e$a r2 = com.playstation.psmobilerncontrollerfocus.e.a.down
            goto L5c
        L50:
            java.lang.String r0 = "DPAD_UP"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L5a
        L58:
            r2 = 0
            goto L5c
        L5a:
            com.playstation.psmobilerncontrollerfocus.e$a r2 = com.playstation.psmobilerncontrollerfocus.e.a.up
        L5c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.playstation.psmobilerncontrollerfocus.PSMFocusManager.getSearchDirectionFromButton(java.lang.String):com.playstation.psmobilerncontrollerfocus.e$a");
    }

    private final void handleButtonOnPressEvents(String pressedButton, boolean isPress) {
        if (this.loggingEnabled) {
            Log.d(NAME, "handleButtonOnPressEvents " + pressedButton + " " + isPress);
        }
        if (this.focusEnabled) {
            final e.a searchDirectionFromButton = getSearchDirectionFromButton(pressedButton);
            if (isPress) {
                if (l.c(pressedButton, "A_OR_CROSS")) {
                    e.f29567a.A();
                } else if (l.c(pressedButton, "B_OR_CIRCLE")) {
                    e.f29567a.B();
                }
                if (searchDirectionFromButton != null) {
                    this.mainThreadHandler.post(new Runnable() { // from class: va.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            PSMFocusManager.handleButtonOnPressEvents$lambda$11$lambda$10(searchDirectionFromButton);
                        }
                    });
                }
            }
            if (searchDirectionFromButton != null) {
                a.f29540a.b(searchDirectionFromButton, isPress);
            }
        }
        if (this.buttonEventAllowList.getOrDefault(pressedButton, Boolean.FALSE).booleanValue()) {
            sendButtonPressEvent(pressedButton, isPress);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleButtonOnPressEvents$lambda$11$lambda$10(e.a aVar) {
        e.o(e.f29567a, aVar, false, 2, null);
    }

    private final WritableArray listToWriteableArray(List<?> list) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (Object obj : list) {
            if (obj instanceof Integer) {
                writableNativeArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Float) {
                writableNativeArray.pushDouble(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                writableNativeArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                writableNativeArray.pushString((String) obj);
            } else if (obj instanceof Boolean) {
                writableNativeArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof List) {
                writableNativeArray.pushArray(listToWriteableArray((List) obj));
            } else if (obj instanceof Map) {
                l.e(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                writableNativeArray.pushMap(paramsToWriteableMap((Map) obj));
            }
        }
        return writableNativeArray;
    }

    private final void logDebug(Fc.a<String> msgClosure) {
        if (this.loggingEnabled) {
            Log.d(NAME, msgClosure.invoke());
        }
    }

    private final void observeConnectionEvents(wa.a.c controller) {
        if (this.loggingEnabled) {
            Log.d(NAME, "observeConnectionEvents " + controller);
        }
        if (this.controllers.contains(controller)) {
            return;
        }
        this.controllers = p350wa.a.INSTANCE.b();
        registerButtonPressEvents(controller);
        sendControllerConnectionStatusEvent();
        updateFocusHighlightSettings();
    }

    private final void observeDisconnectionEvents(wa.a.c controller) {
        if (this.loggingEnabled) {
            Log.d(NAME, "observeDisconnectionEvents " + controller);
        }
        this.controllers = p350wa.a.INSTANCE.b();
        sendControllerConnectionStatusEvent();
        updateFocusHighlightSettings();
    }

    private final WritableMap paramsToWriteableMap(Map<String, ? extends Object> params) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                writableNativeMap.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Float) {
                writableNativeMap.putDouble(key, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                writableNativeMap.putDouble(key, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                writableNativeMap.putString(key, (String) value);
            } else if (value instanceof Boolean) {
                writableNativeMap.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof List) {
                writableNativeMap.putArray(key, listToWriteableArray((List) value));
            } else if (value instanceof Map) {
                l.e(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                writableNativeMap.putMap(key, paramsToWriteableMap((Map) value));
            }
        }
        return writableNativeMap;
    }

    private final void registerButtonPressEvents(wa.a.c gameController) {
        for (Map.Entry<String, p350wa.c> entry : gameController.getExtendedGamepad().c().entrySet()) {
            final String key = entry.getKey();
            entry.getValue().d(new p() { // from class: va.e
                @Override // Fc.p
                public final Object j(Object obj, Object obj2, Object obj3) {
                    return PSMFocusManager.registerButtonPressEvents$lambda$21$lambda$20(this.f47860q, key, (c) obj, ((Float) obj2).floatValue(), ((Boolean) obj3).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E registerButtonPressEvents$lambda$21$lambda$20(PSMFocusManager pSMFocusManager, String str, p350wa.c cVar, float f10, boolean z10) {
        l.g(cVar, "<unused var>");
        boolean z11 = f10 >= 0.5f;
        if (pSMFocusManager.isPressed.getOrDefault(str, Boolean.FALSE).booleanValue()) {
            if (!z11) {
                if (pSMFocusManager.loggingEnabled) {
                    Log.d(NAME, "isPressed[" + str + "] = false");
                }
                pSMFocusManager.isPressed.remove(str);
                pSMFocusManager.handleButtonOnPressEvents(str, false);
            } else if (pSMFocusManager.loggingEnabled) {
                Log.d(NAME, "already pressed " + str);
            }
        } else if (z11) {
            if (pSMFocusManager.loggingEnabled) {
                Log.d(NAME, "isPressed[" + str + "] = true");
            }
            pSMFocusManager.isPressed.put(str, Boolean.TRUE);
            pSMFocusManager.handleButtonOnPressEvents(str, true);
        }
        return E.f45250a;
    }

    private final void registerPreconnectedControllers() {
        if (this.loggingEnabled) {
            Log.d(NAME, "registerPreconnectedControllers");
        }
        List<wa.a.c> listB = p350wa.a.INSTANCE.b();
        this.controllers = listB;
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            registerButtonPressEvents((wa.a.c) it.next());
        }
        updateFocusHighlightSettings();
    }

    private final void sendButtonPressEvent(String buttonId, boolean isPress) {
        if (this.loggingEnabled) {
            Log.d(NAME, "sendButtonPressEvent " + buttonId + " press " + isPress);
        }
        if (this.hasListeners) {
            sendEvent(buildButtonPressEvent(buttonId, isPress));
        }
    }

    private final void sendControllerConnectionStatusEvent() {
        if (this.loggingEnabled) {
            Log.d(NAME, "sendControllerConnectionStatusEvent");
        }
        if (this.hasListeners) {
            sendEvent(buildControllerConnectionStatusEvent(this.controllers));
        }
    }

    private final void sendEvent(Map<String, ? extends Object> params) {
        if (this.loggingEnabled) {
            Log.d(NAME, "sendEvent PSMControllerEvent, " + params);
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(psmControllerEvent, paramsToWriteableMap(params));
    }

    private final void startObservers() {
        if (this.loggingEnabled) {
            Log.d(NAME, "startObservers");
        }
        p350wa.a.INSTANCE.a(this);
    }

    private final void startObserving() {
        this.hasListeners = true;
        sendControllerConnectionStatusEvent();
    }

    private final void stopObserving() {
        this.hasListeners = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFocusHighlightSettings$lambda$22(PSMFocusManager pSMFocusManager) {
        d.f29561a.j(pSMFocusManager.getHasController() && pSMFocusManager.focusEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateHighlightStyle$lambda$23(Integer[] numArr) {
        d.f29561a.i(numArr);
    }

    @ReactMethod
    public final void addListener(String eventName) {
        l.g(eventName, "eventName");
        if (this.loggingEnabled) {
            Log.d(NAME, "addListener");
        }
        this.listenerCount++;
        startObserving();
    }

    @ReactMethod
    public final void autoRepeatRespectsParentBounds(boolean value) {
        if (this.loggingEnabled) {
            Log.d(NAME, "autoRepeatRespectsParentBounds " + value);
        }
        a.f29540a.d(value);
    }

    @ReactMethod
    public final void clearFocus() {
        e.f29567a.g();
    }

    @Override // wa.a.b
    public void didConnect(wa.a.c controller) {
        l.g(controller, "controller");
        observeConnectionEvents(controller);
    }

    @Override // wa.a.b
    public void didDisconnect(wa.a.c controller) {
        l.g(controller, "controller");
        observeDisconnectionEvents(controller);
    }

    @ReactMethod
    public final void disableFocus() {
        if (this.loggingEnabled) {
            Log.d(NAME, "disableFocus");
        }
        this.focusEnabled = false;
    }

    @ReactMethod
    public final void enableFocus() {
        if (this.loggingEnabled) {
            Log.d(NAME, "enableFocus");
        }
        this.focusEnabled = true;
        updateFocusHighlightSettings();
    }

    public final boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    public final boolean getFocusEnabled() {
        return this.focusEnabled;
    }

    public final boolean getHasController() {
        return !this.controllers.isEmpty();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public final void hideFocus() {
        if (this.loggingEnabled) {
            Log.d(NAME, "hideFocus");
        }
        this.focusEnabled = false;
        updateFocusHighlightSettings();
    }

    @ReactMethod
    public final void playSound(String key) {
        l.g(key, "key");
        j.f47867a.d(key);
    }

    @ReactMethod
    public final void recoverFocus(String string) {
        e.f29567a.C(string, (getHasController() && this.focusEnabled) ? false : true);
    }

    @ReactMethod
    public final void removeListeners(int count) {
        if (this.loggingEnabled) {
            Log.d(NAME, "removeListeners");
        }
        int i10 = this.listenerCount - count;
        this.listenerCount = i10;
        if (i10 <= 0) {
            stopObserving();
        }
    }

    @ReactMethod
    public final void requestFocus(String string, boolean fromTouch) {
        e.f29567a.D(string, (!fromTouch && getHasController() && this.focusEnabled) ? false : true);
    }

    public final void resetPressedState() {
        if (this.loggingEnabled) {
            Log.d(NAME, "resetPressedState");
        }
        a.f29540a.c();
        this.isPressed.clear();
    }

    public final void sendFocusEvent(String focusPath) {
        l.g(focusPath, "focusPath");
        if (this.loggingEnabled) {
            Log.d(NAME, "sendFocusEvent " + focusPath);
        }
        if (this.hasListeners) {
            sendEvent(buildFocusEvent(focusPath));
        }
    }

    public final void setAccessibilityEnabled(boolean z10) {
        this.accessibilityEnabled = z10;
    }

    public final void setFocusEnabled(boolean z10) {
        this.focusEnabled = z10;
    }

    @ReactMethod
    public final void supportedEvents(Promise promise) {
        l.g(promise, "promise");
        promise.resolve(C3181o.e(psmControllerEvent));
    }

    @ReactMethod
    public final void updateAccessibilityEnabled(boolean value) {
        this.accessibilityEnabled = value;
    }

    @ReactMethod
    public final void updateActiveContainer(String value) {
        l.g(value, "value");
        e.f29567a.H(value);
    }

    @ReactMethod
    public final void updateButtonEventAllowList(ReadableArray strings) {
        l.g(strings, "strings");
        this.buttonEventAllowList.clear();
        Iterator<T> it = strings.toArrayList().iterator();
        while (it.hasNext()) {
            this.buttonEventAllowList.put(String.valueOf(it.next()), Boolean.TRUE);
        }
    }

    @ReactMethod
    public final void updateFocusHighlightAnimated(boolean animated) {
        d.f29561a.h(animated);
    }

    public final void updateFocusHighlightSettings() {
        this.mainThreadHandler.post(new Runnable() { // from class: va.g
            @Override // java.lang.Runnable
            public final void run() {
                PSMFocusManager.updateFocusHighlightSettings$lambda$22(this.f47863q);
            }
        });
    }

    @ReactMethod
    public final void updateHighlightStyle(ReadableArray colors) {
        l.g(colors, "colors");
        int size = colors.size();
        final Integer[] numArr = new Integer[size];
        for (int i10 = 0; i10 < size; i10++) {
            numArr[i10] = Integer.valueOf(colors.getInt(i10));
        }
        this.mainThreadHandler.post(new Runnable() { // from class: va.h
            @Override // java.lang.Runnable
            public final void run() {
                PSMFocusManager.updateHighlightStyle$lambda$23(numArr);
            }
        });
    }

    @ReactMethod
    public final void updateRemoteEnabled(boolean value) {
        i.f48158a.q(value);
    }

    @ReactMethod
    public final void updateSoundConfig(boolean enabled, ReadableMap soundConfig, String focusMoved) {
        l.g(focusMoved, "focusMoved");
        j jVar = j.f47867a;
        jVar.e(enabled);
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        l.f(reactApplicationContext, "getReactApplicationContext(...)");
        jVar.b(reactApplicationContext, soundConfig);
        jVar.f(focusMoved);
    }
}
