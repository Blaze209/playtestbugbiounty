package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.react.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyReactPackage.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(since = "This class is deprecated, please use BaseReactPackage instead.")
public abstract class AbstractC1930j implements N {

    /* JADX INFO: renamed from: com.facebook.react.j$a */
    /* JADX INFO: compiled from: LazyReactPackage.java */
    class a implements Iterator<ModuleHolder> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f24754q = 0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ List f24755u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Map f24756v;

        a(List list, Map map) {
            this.f24755u = list;
            this.f24756v = map;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ModuleHolder next() {
            List list = this.f24755u;
            int i10 = this.f24754q;
            this.f24754q = i10 + 1;
            ModuleSpec moduleSpec = (ModuleSpec) list.get(i10);
            String name = moduleSpec.getName();
            ReactModuleInfo reactModuleInfo = (ReactModuleInfo) this.f24756v.get(name);
            if (reactModuleInfo != null) {
                return new ModuleHolder(reactModuleInfo, moduleSpec.getProvider());
            }
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, name);
            try {
                return new ModuleHolder(moduleSpec.getProvider().get());
            } finally {
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f24754q < this.f24755u.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove native modules from the list");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterator f(List list, Map map) {
        return new a(list, map);
    }

    Iterable<ModuleHolder> b(ReactApplicationContext reactApplicationContext) {
        final Map<String, ReactModuleInfo> reactModuleInfos = d().getReactModuleInfos();
        final List<ModuleSpec> listC = c(reactApplicationContext);
        return new Iterable() { // from class: com.facebook.react.i
            @Override // java.lang.Iterable
            public final Iterator iterator() {
                return this.f24747q.f(listC, reactModuleInfos);
            }
        };
    }

    protected abstract List<ModuleSpec> c(ReactApplicationContext reactApplicationContext);

    @Override // com.facebook.react.N
    public final List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        for (ModuleSpec moduleSpec : c(reactApplicationContext)) {
            X6.b.a(0L, "createNativeModule").c();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, moduleSpec.getName());
            try {
                NativeModule nativeModule = moduleSpec.getProvider().get();
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
                X6.b.b(0L).c();
                arrayList.add(nativeModule);
            } catch (Throwable th) {
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
                X6.b.b(0L).c();
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.N
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        List<ModuleSpec> listE = e(reactApplicationContext);
        if (listE == null || listE.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ModuleSpec> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add((ViewManager) it.next().getProvider().get());
        }
        return arrayList;
    }

    public abstract p286s6.a d();

    public List<ModuleSpec> e(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}
