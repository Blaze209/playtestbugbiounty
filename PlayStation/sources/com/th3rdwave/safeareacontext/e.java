package com.th3rdwave.safeareacontext;

import com.facebook.react.AbstractC1894a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: SafeAreaContextPackage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/th3rdwave/safeareacontext/e;", "Lcom/facebook/react/a;", "<init>", "()V", "", "name", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lcom/facebook/react/bridge/NativeModule;", "getModule", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;", "Ls6/a;", "getReactModuleInfoProvider", "()Ls6/a;", "", "Lcom/facebook/react/uimanager/ViewManager;", "createViewManagers", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "react-native-safe-area-context_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e extends AbstractC1894a {
    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        return C3181o.o(new SafeAreaProviderManager(), new SafeAreaViewManager());
    }

    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        if (kotlin.jvm.internal.l.c(name, SafeAreaContextModule.NAME)) {
            return new SafeAreaContextModule(reactContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC1894a
    public p286s6.a getReactModuleInfoProvider() {
        final HashMap map = new HashMap();
        Class cls = new Class[]{SafeAreaContextModule.class}[0];
        p271r6.a aVar = (p271r6.a) cls.getAnnotation(p271r6.a.class);
        if (aVar != null) {
            String strName = aVar.name();
            String strName2 = aVar.name();
            String name = cls.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            map.put(strName, new ReactModuleInfo(strName2, name, true, aVar.needsEagerInit(), aVar.isCxxModule(), false));
        }
        return new p286s6.a() { // from class: com.th3rdwave.safeareacontext.d
            @Override // p286s6.a
            public final Map getReactModuleInfos() {
                return e.d(map);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map d(Map map) {
        return map;
    }
}
