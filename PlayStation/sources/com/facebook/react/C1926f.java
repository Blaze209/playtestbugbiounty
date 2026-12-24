package com.facebook.react;

import com.facebook.fbreact.specs.NativeJSCHeapCaptureSpec;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.JSCHeapCapture;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.facebook.react.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DebugCorePackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1926f extends AbstractC1894a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, ModuleSpec> f24729a;

    private static void d(Map<String, ModuleSpec> map, String str, Provider<? extends NativeModule> provider) {
        map.put(str, ModuleSpec.viewManagerSpec(provider));
    }

    private p286s6.a e() {
        final HashMap map = new HashMap();
        Class cls = new Class[]{JSCHeapCapture.class}[0];
        p271r6.a aVar = (p271r6.a) cls.getAnnotation(p271r6.a.class);
        map.put(aVar.name(), new ReactModuleInfo(aVar.name(), cls.getName(), aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.isCxxModule(), ReactModuleInfo.b(cls)));
        return new p286s6.a() { // from class: com.facebook.react.d
            @Override // p286s6.a
            public final Map getReactModuleInfos() {
                return C1926f.g(map);
            }
        };
    }

    private Map<String, ModuleSpec> f() {
        if (this.f24729a == null) {
            HashMap map = new HashMap();
            d(map, DebuggingOverlayManager.REACT_CLASS, new Provider() { // from class: com.facebook.react.e
                @Override // javax.inject.Provider
                public final Object get() {
                    return new DebuggingOverlayManager();
                }
            });
            this.f24729a = map;
        }
        return this.f24729a;
    }

    @Override // com.facebook.react.b0
    public ViewManager createViewManager(ReactApplicationContext reactApplicationContext, String str) {
        ModuleSpec moduleSpec = f().get(str);
        if (moduleSpec != null) {
            return (ViewManager) moduleSpec.getProvider().get();
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.hashCode();
        if (str.equals(NativeJSCHeapCaptureSpec.NAME)) {
            return new JSCHeapCapture(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC1894a
    public p286s6.a getReactModuleInfoProvider() {
        if (!p058d6.a.a()) {
            return e();
        }
        try {
            return (p286s6.a) p058d6.a.b("com.facebook.react.DebugCorePackage$$ReactModuleInfoProvider").newInstance();
        } catch (ClassNotFoundException unused) {
            return e();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("No ReactModuleInfoProvider for DebugCorePackage$$ReactModuleInfoProvider", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("No ReactModuleInfoProvider for DebugCorePackage$$ReactModuleInfoProvider", e11);
        }
    }

    @Override // com.facebook.react.b0
    public Collection<String> getViewManagerNames(ReactApplicationContext reactApplicationContext) {
        return f().keySet();
    }

    @Override // com.facebook.react.AbstractC1894a
    public List<ModuleSpec> getViewManagers(ReactApplicationContext reactApplicationContext) {
        return new ArrayList(f().values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map g(Map map) {
        return map;
    }
}
