package com.facebook.react;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.core.TimingModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.Z0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.react.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoreModulesPackage.java */
/* JADX INFO: loaded from: classes2.dex */
class C1898c extends AbstractC1894a implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f24479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p331v6.a f24480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f24481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24482d;

    /* JADX INFO: renamed from: com.facebook.react.c$a */
    /* JADX INFO: compiled from: CoreModulesPackage.java */
    class a implements Z0 {
        a() {
        }

        @Override // com.facebook.react.uimanager.Z0
        public Collection<String> a() {
            return C1898c.this.f24479a.I();
        }

        @Override // com.facebook.react.uimanager.Z0
        public ViewManager b(String str) {
            return C1898c.this.f24479a.z(str);
        }
    }

    public C1898c(I i10, p331v6.a aVar, boolean z10, int i11) {
        this.f24479a = i10;
        this.f24480b = aVar;
        this.f24481c = z10;
        this.f24482d = i11;
    }

    private UIManagerModule createUIManager(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_START);
        X6.a.c(0L, "createUIManagerModule");
        try {
            return this.f24481c ? new UIManagerModule(reactApplicationContext, new a(), this.f24482d) : new UIManagerModule(reactApplicationContext, this.f24479a.H(reactApplicationContext), this.f24482d);
        } finally {
            X6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_END);
        }
    }

    private p286s6.a e() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceEventManagerModule.class, DeviceInfoModule.class, DevMenuModule.class, DevSettingsModule.class, ExceptionsManagerModule.class, LogBoxModule.class, HeadlessJsTaskSupportModule.class, SourceCodeModule.class, TimingModule.class, UIManagerModule.class};
        final HashMap map = new HashMap();
        for (int i10 = 0; i10 < 11; i10++) {
            Class cls = clsArr[i10];
            p271r6.a aVar = (p271r6.a) cls.getAnnotation(p271r6.a.class);
            map.put(aVar.name(), new ReactModuleInfo(aVar.name(), cls.getName(), aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.isCxxModule(), ReactModuleInfo.b(cls)));
        }
        return new p286s6.a() { // from class: com.facebook.react.b
            @Override // p286s6.a
            public final Map getReactModuleInfos() {
                return C1898c.f(map);
            }
        };
    }

    @Override // com.facebook.react.P
    public void a() {
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_START);
    }

    @Override // com.facebook.react.P
    public void b() {
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_END);
    }

    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.hashCode();
        switch (str) {
            case "LogBox":
                return new LogBoxModule(reactApplicationContext, this.f24479a.E());
            case "Timing":
                return new TimingModule(reactApplicationContext, this.f24479a.E());
            case "DevSettings":
                return new DevSettingsModule(reactApplicationContext, this.f24479a.E());
            case "DeviceInfo":
                return new DeviceInfoModule(reactApplicationContext);
            case "DevMenu":
                return new DevMenuModule(reactApplicationContext, this.f24479a.E());
            case "DeviceEventManager":
                return new DeviceEventManagerModule(reactApplicationContext, this.f24480b);
            case "PlatformConstants":
                return new AndroidInfoModule(reactApplicationContext);
            case "ExceptionsManager":
                return new ExceptionsManagerModule(this.f24479a.E());
            case "SourceCode":
                return new SourceCodeModule(reactApplicationContext);
            case "HeadlessJsTaskSupport":
                return new HeadlessJsTaskSupportModule(reactApplicationContext);
            case "UIManager":
                return createUIManager(reactApplicationContext);
            default:
                throw new IllegalArgumentException("In CoreModulesPackage, could not find Native module for " + str);
        }
    }

    @Override // com.facebook.react.AbstractC1894a
    public p286s6.a getReactModuleInfoProvider() {
        if (!p058d6.a.a()) {
            return e();
        }
        try {
            return (p286s6.a) p058d6.a.b("com.facebook.react.CoreModulesPackage$$ReactModuleInfoProvider").newInstance();
        } catch (ClassNotFoundException unused) {
            return e();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map f(Map map) {
        return map;
    }
}
