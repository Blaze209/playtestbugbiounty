package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p262qc.E;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: BugsnagReactNativePlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J3\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\b2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0003J\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b&\u0010\u001fJ\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\u0003J\u001f\u0010*\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b*\u0010%J-\u0010,\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00052\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004¢\u0006\u0004\b,\u0010-J+\u0010/\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b/\u00100J%\u00103\u001a\u00020\b2\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u000101¢\u0006\u0004\b3\u0010\nJ#\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\r\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\u000fR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R0\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010\u0017¨\u0006c"}, d2 = {"Lcom/bugsnag/android/BugsnagReactNativePlugin;", "Lcom/bugsnag/android/Plugin;", "<init>", "()V", "", "", "", "env", "Lqc/E;", "updateNotifierInfo", "(Ljava/util/Map;)V", "ignoreJavaScriptExceptions", "Lcom/bugsnag/android/Client;", "client", "load", "(Lcom/bugsnag/android/Client;)V", "unload", "configure", "(Ljava/util/Map;)Ljava/util/Map;", "Lkotlin/Function1;", "Lcom/bugsnag/android/MessageEvent;", "cb", "registerForMessageEvents", "(Lkotlin/jvm/functions/Function1;)V", "map", "leaveBreadcrumb", "startSession", "pauseSession", "resumeSession", "context", "updateContext", "(Ljava/lang/String;)V", "id", "updateCodeBundleId", "name", "variant", "addFeatureFlag", "(Ljava/lang/String;Ljava/lang/String;)V", "clearFeatureFlag", "clearFeatureFlags", "section", "key", "clearMetadata", "data", "addMetadata", "(Ljava/lang/String;Ljava/util/Map;)V", "email", "updateUser", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "payload", "dispatch", "", "unhandled", "getPayloadInfo", "(Z)Ljava/util/Map;", "Lcom/bugsnag/android/ConfigSerializer;", "configSerializer", "Lcom/bugsnag/android/ConfigSerializer;", "Lcom/bugsnag/android/AppSerializer;", "appSerializer", "Lcom/bugsnag/android/AppSerializer;", "Lcom/bugsnag/android/DeviceSerializer;", "deviceSerializer", "Lcom/bugsnag/android/DeviceSerializer;", "Lcom/bugsnag/android/BreadcrumbSerializer;", "breadcrumbSerializer", "Lcom/bugsnag/android/BreadcrumbSerializer;", "Lcom/bugsnag/android/ThreadSerializer;", "threadSerializer", "Lcom/bugsnag/android/ThreadSerializer;", "ignoreJsExceptionCallbackAdded", "Z", "Lcom/bugsnag/android/InternalHooks;", "internalHooks", "Lcom/bugsnag/android/InternalHooks;", "getInternalHooks$bugsnag_plugin_react_native_release", "()Lcom/bugsnag/android/InternalHooks;", "setInternalHooks$bugsnag_plugin_react_native_release", "(Lcom/bugsnag/android/InternalHooks;)V", "Lcom/bugsnag/android/Client;", "getClient$bugsnag_plugin_react_native_release", "()Lcom/bugsnag/android/Client;", "setClient$bugsnag_plugin_react_native_release", "Lcom/bugsnag/android/Logger;", "logger", "Lcom/bugsnag/android/Logger;", "getLogger", "()Lcom/bugsnag/android/Logger;", "setLogger", "(Lcom/bugsnag/android/Logger;)V", "Lcom/bugsnag/android/BugsnagReactNativeBridge;", "observerBridge", "Lcom/bugsnag/android/BugsnagReactNativeBridge;", "jsCallback", "Lkotlin/jvm/functions/Function1;", "getJsCallback", "()Lkotlin/jvm/functions/Function1;", "setJsCallback", "bugsnag-plugin-react-native_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class BugsnagReactNativePlugin implements Plugin {
    public Client client;
    private boolean ignoreJsExceptionCallbackAdded;
    public InternalHooks internalHooks;
    private Function1<? super MessageEvent, E> jsCallback;
    public Logger logger;
    private BugsnagReactNativeBridge observerBridge;
    private final ConfigSerializer configSerializer = new ConfigSerializer();
    private final AppSerializer appSerializer = new AppSerializer();
    private final DeviceSerializer deviceSerializer = new DeviceSerializer();
    private final BreadcrumbSerializer breadcrumbSerializer = new BreadcrumbSerializer();
    private final ThreadSerializer threadSerializer = new ThreadSerializer();

    /* JADX INFO: renamed from: com.bugsnag.android.BugsnagReactNativePlugin$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: BugsnagReactNativePlugin.kt */
    @kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/bugsnag/android/MessageEvent;", "it", "Lqc/E;", "<anonymous>", "(Lcom/bugsnag/android/MessageEvent;)V"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1})
    static final class AnonymousClass1 extends kotlin.jvm.internal.n implements Function1<MessageEvent, E> {
        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(MessageEvent messageEvent) {
            invoke2(messageEvent);
            return E.f45250a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(MessageEvent messageEvent) {
            Function1<MessageEvent, E> jsCallback = BugsnagReactNativePlugin.this.getJsCallback();
            if (jsCallback == null) {
                return;
            }
            jsCallback.invoke(messageEvent);
        }
    }

    private final void ignoreJavaScriptExceptions() {
        this.ignoreJsExceptionCallbackAdded = true;
        getClient$bugsnag_plugin_react_native_release().addOnError(new OnErrorCallback() { // from class: com.bugsnag.android.h
            @Override // com.bugsnag.android.OnErrorCallback
            public final boolean onError(Event event) {
                return BugsnagReactNativePlugin.m15ignoreJavaScriptExceptions$lambda2(event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ignoreJavaScriptExceptions$lambda-2, reason: not valid java name */
    public static final boolean m15ignoreJavaScriptExceptions$lambda2(Event event) {
        return !kotlin.jvm.internal.l.c(event.getErrors().get(0).getErrorClass(), "com.facebook.react.common.JavascriptException");
    }

    private final void updateNotifierInfo(Map<String, ? extends Object> env) {
        String str = (String) env.get("reactNativeVersion");
        if (str != null) {
            getClient$bugsnag_plugin_react_native_release().addRuntimeVersionInfo("reactNative", str);
        }
        String str2 = (String) env.get("engine");
        if (str2 != null) {
            getClient$bugsnag_plugin_react_native_release().addRuntimeVersionInfo("reactNativeJsEngine", str2);
        }
        Object obj = env.get("notifierVersion");
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Notifier notifier = getClient$bugsnag_plugin_react_native_release().notifier;
        notifier.setName("Bugsnag React Native");
        notifier.setUrl("https://github.com/bugsnag/bugsnag-js");
        notifier.setVersion((String) obj);
        notifier.setDependencies(C3181o.e(new Notifier(null, null, null, 7, null)));
    }

    public final void addFeatureFlag(String name, String variant) {
        getClient$bugsnag_plugin_react_native_release().addFeatureFlag(name, variant);
    }

    public final void addMetadata(String section, Map<String, ? extends Object> data) {
        if (data == null) {
            getClient$bugsnag_plugin_react_native_release().clearMetadata(section);
        } else {
            getClient$bugsnag_plugin_react_native_release().addMetadata(section, data);
        }
    }

    public final void clearFeatureFlag(String name) {
        getClient$bugsnag_plugin_react_native_release().clearFeatureFlag(name);
    }

    public final void clearFeatureFlags() {
        getClient$bugsnag_plugin_react_native_release().clearFeatureFlags();
    }

    public final void clearMetadata(String section, String key) {
        if (key == null) {
            getClient$bugsnag_plugin_react_native_release().clearMetadata(section);
        } else {
            getClient$bugsnag_plugin_react_native_release().clearMetadata(section, key);
        }
    }

    public final Map<String, Object> configure(Map<String, ? extends Object> env) {
        if (env == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        updateNotifierInfo(env);
        if (!this.ignoreJsExceptionCallbackAdded) {
            ignoreJavaScriptExceptions();
        }
        HashMap map = new HashMap();
        this.configSerializer.serialize2((Map<String, Object>) map, getClient$bugsnag_plugin_react_native_release().getConfig());
        return map;
    }

    public final void dispatch(Map<String, Object> payload) {
        if (payload == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Event eventDeserialize = new EventDeserializer(getClient$bugsnag_plugin_react_native_release(), getInternalHooks$bugsnag_plugin_react_native_release().getProjectPackages(getClient$bugsnag_plugin_react_native_release().getConfig())).deserialize(payload);
        if (eventDeserialize.getErrors().isEmpty()) {
            return;
        }
        if (getClient$bugsnag_plugin_react_native_release().immutableConfig.shouldDiscardError(eventDeserialize.getErrors().get(0).getErrorClass())) {
            return;
        }
        getClient$bugsnag_plugin_react_native_release().notifyInternal(eventDeserialize, null);
    }

    public final Client getClient$bugsnag_plugin_react_native_release() {
        Client client = this.client;
        if (client != null) {
            return client;
        }
        kotlin.jvm.internal.l.u("client");
        throw null;
    }

    public final InternalHooks getInternalHooks$bugsnag_plugin_react_native_release() {
        InternalHooks internalHooks = this.internalHooks;
        if (internalHooks != null) {
            return internalHooks;
        }
        kotlin.jvm.internal.l.u("internalHooks");
        throw null;
    }

    public final Function1<MessageEvent, E> getJsCallback() {
        return this.jsCallback;
    }

    public final Logger getLogger() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        kotlin.jvm.internal.l.u("logger");
        throw null;
    }

    public final Map<String, Object> getPayloadInfo(boolean unhandled) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.appSerializer.serialize2((Map<String, Object>) linkedHashMap2, getInternalHooks$bugsnag_plugin_react_native_release().getAppWithState());
        linkedHashMap.put("app", linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        this.deviceSerializer.serialize2((Map<String, Object>) linkedHashMap3, getInternalHooks$bugsnag_plugin_react_native_release().getDeviceWithState());
        linkedHashMap.put("device", linkedHashMap3);
        List<Breadcrumb> breadcrumbs = getClient$bugsnag_plugin_react_native_release().getBreadcrumbs();
        ArrayList arrayList = new ArrayList(C3181o.w(breadcrumbs, 10));
        for (Breadcrumb breadcrumb : breadcrumbs) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            this.breadcrumbSerializer.serialize2((Map<String, Object>) linkedHashMap4, breadcrumb);
            arrayList.add(linkedHashMap4);
        }
        linkedHashMap.put("breadcrumbs", arrayList);
        List<Thread> threads = getInternalHooks$bugsnag_plugin_react_native_release().getThreads(unhandled);
        ArrayList arrayList2 = new ArrayList(C3181o.w(threads, 10));
        for (Thread thread : threads) {
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            this.threadSerializer.serialize2((Map<String, Object>) linkedHashMap5, thread);
            arrayList2.add(linkedHashMap5);
        }
        linkedHashMap.put("threads", arrayList2);
        linkedHashMap.put("appMetadata", getInternalHooks$bugsnag_plugin_react_native_release().getAppMetadata());
        linkedHashMap.put("deviceMetadata", getInternalHooks$bugsnag_plugin_react_native_release().getDeviceMetadata());
        return linkedHashMap;
    }

    public final void leaveBreadcrumb(Map<String, ? extends Object> map) {
        if (map == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Object obj = map.get("message");
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String str = (String) obj;
        Object obj2 = map.get("type");
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String upperCase = ((String) obj2).toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(upperCase, "(this as java.lang.Strin….toUpperCase(Locale.ROOT)");
        BreadcrumbType breadcrumbTypeValueOf = BreadcrumbType.valueOf(upperCase);
        Object objH = map.get("metadata");
        if (objH == null) {
            objH = I.h();
        }
        getClient$bugsnag_plugin_react_native_release().leaveBreadcrumb(str, (Map) objH, breadcrumbTypeValueOf);
    }

    @Override // com.bugsnag.android.Plugin
    public void load(Client client) {
        setClient$bugsnag_plugin_react_native_release(client);
        setLogger(client.logger);
        setInternalHooks$bugsnag_plugin_react_native_release(new InternalHooks(client));
        BugsnagReactNativeBridge bugsnagReactNativeBridge = new BugsnagReactNativeBridge(client, new AnonymousClass1());
        this.observerBridge = bugsnagReactNativeBridge;
        client.addObserver(bugsnagReactNativeBridge);
        client.logger.i("Initialized React Native Plugin");
    }

    public final void pauseSession() {
        getClient$bugsnag_plugin_react_native_release().pauseSession();
    }

    public final void registerForMessageEvents(Function1<? super MessageEvent, E> cb2) {
        this.jsCallback = cb2;
        getClient$bugsnag_plugin_react_native_release().syncInitialState();
    }

    public final void resumeSession() {
        getClient$bugsnag_plugin_react_native_release().resumeSession();
    }

    public final void setClient$bugsnag_plugin_react_native_release(Client client) {
        this.client = client;
    }

    public final void setInternalHooks$bugsnag_plugin_react_native_release(InternalHooks internalHooks) {
        this.internalHooks = internalHooks;
    }

    public final void setJsCallback(Function1<? super MessageEvent, E> function1) {
        this.jsCallback = function1;
    }

    public final void setLogger(Logger logger) {
        this.logger = logger;
    }

    public final void startSession() {
        getClient$bugsnag_plugin_react_native_release().startSession();
    }

    public final void updateCodeBundleId(String id2) {
        getClient$bugsnag_plugin_react_native_release().setCodeBundleId(id2);
    }

    public final void updateContext(String context) {
        getClient$bugsnag_plugin_react_native_release().setContext(context);
    }

    public final void updateUser(String id2, String email, String name) {
        getClient$bugsnag_plugin_react_native_release().setUser(id2, email, name);
    }

    @Override // com.bugsnag.android.Plugin
    public void unload() {
    }
}
