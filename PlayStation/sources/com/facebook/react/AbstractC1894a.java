package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Provider;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: renamed from: com.facebook.react.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseReactPackage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\tJ-\u0010\u0017\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\b\u0000\u0012\u00020\u0016\u0012\u0006\b\u0000\u0012\u00020\u00160\u00150\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/facebook/react/a;", "Lcom/facebook/react/N;", "<init>", "()V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "Lcom/facebook/react/bridge/NativeModule;", "createNativeModules", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "", "name", "getModule", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;", "", "Lcom/facebook/react/bridge/ModuleHolder;", "getNativeModuleIterator$ReactAndroid_release", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/lang/Iterable;", "getNativeModuleIterator", "Lcom/facebook/react/bridge/ModuleSpec;", "getViewManagers", "Lcom/facebook/react/uimanager/ViewManager;", "", "createViewManagers", "Ls6/a;", "getReactModuleInfoProvider", "()Ls6/a;", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC1894a implements N {

    /* JADX INFO: renamed from: com.facebook.react.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseReactPackage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/a$a;", "Ljavax/inject/Provider;", "Lcom/facebook/react/bridge/NativeModule;", "", "name", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/a;Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)V", "a", "()Lcom/facebook/react/bridge/NativeModule;", "Ljava/lang/String;", "b", "Lcom/facebook/react/bridge/ReactApplicationContext;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class C0306a implements Provider<NativeModule> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ReactApplicationContext reactContext;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC1894a f24233c;

        public C0306a(AbstractC1894a abstractC1894a, String name, ReactApplicationContext reactContext) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(reactContext, "reactContext");
            this.f24233c = abstractC1894a;
            this.name = name;
            this.reactContext = reactContext;
        }

        @Override // javax.inject.Provider
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NativeModule get() {
            return this.f24233c.getModule(this.name, this.reactContext);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.a$b */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/facebook/react/a$b", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements Iterable<ModuleHolder>, Gc.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Iterator f24234q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ AbstractC1894a f24235u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f24236v;

        public b(Iterator it, AbstractC1894a abstractC1894a, ReactApplicationContext reactApplicationContext) {
            this.f24234q = it;
            this.f24235u = abstractC1894a;
            this.f24236v = reactApplicationContext;
        }

        @Override // java.lang.Iterable
        public Iterator<ModuleHolder> iterator() {
            return new c(this.f24234q, this.f24235u, this.f24236v);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.a$c */
    /* JADX INFO: compiled from: BaseReactPackage.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"com/facebook/react/a$c", "", "Lcom/facebook/react/bridge/ModuleHolder;", "Lqc/E;", "c", "()V", "", "hasNext", "()Z", "d", "()Lcom/facebook/react/bridge/ModuleHolder;", "", "", "Lcom/facebook/react/module/model/ReactModuleInfo;", "q", "Ljava/util/Map$Entry;", "getNextEntry", "()Ljava/util/Map$Entry;", "setNextEntry", "(Ljava/util/Map$Entry;)V", "nextEntry", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements Iterator<ModuleHolder>, Gc.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private Map.Entry<String, ReactModuleInfo> nextEntry;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Iterator<Map.Entry<String, ReactModuleInfo>> f24238u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ AbstractC1894a f24239v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f24240w;

        /* JADX WARN: Multi-variable type inference failed */
        c(Iterator<? extends Map.Entry<String, ReactModuleInfo>> it, AbstractC1894a abstractC1894a, ReactApplicationContext reactApplicationContext) {
            this.f24238u = it;
            this.f24239v = abstractC1894a;
            this.f24240w = reactApplicationContext;
        }

        private final void c() {
            while (this.f24238u.hasNext()) {
                Map.Entry<String, ReactModuleInfo> next = this.f24238u.next();
                ReactModuleInfo value = next.getValue();
                if (!p211n6.b.u() || !value.getIsTurboModule()) {
                    this.nextEntry = next;
                    return;
                }
            }
            this.nextEntry = null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ModuleHolder next() {
            if (this.nextEntry == null) {
                c();
            }
            Map.Entry<String, ReactModuleInfo> entry = this.nextEntry;
            if (entry == null) {
                throw new NoSuchElementException("ModuleHolder not found");
            }
            c();
            return new ModuleHolder(entry.getValue(), new C0306a(this.f24239v, entry.getKey(), this.f24240w));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextEntry == null) {
                c();
            }
            return this.nextEntry != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        throw new UnsupportedOperationException("createNativeModules method is not supported. Use getModule() method instead.");
    }

    @Override // com.facebook.react.N
    public List<ViewManager> createViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        List<ModuleSpec> viewManagers = getViewManagers(reactContext);
        if (viewManagers == null || viewManagers.isEmpty()) {
            return C3181o.l();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ModuleSpec> it = viewManagers.iterator();
        while (it.hasNext()) {
            NativeModule nativeModule = it.next().getProvider().get();
            kotlin.jvm.internal.l.e(nativeModule, "null cannot be cast to non-null type com.facebook.react.uimanager.ViewManager<*, *>");
            arrayList.add((ViewManager) nativeModule);
        }
        return arrayList;
    }

    @Override // com.facebook.react.N
    public abstract NativeModule getModule(String name, ReactApplicationContext reactContext);

    public final Iterable<ModuleHolder> getNativeModuleIterator$ReactAndroid_release(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        return new b(getReactModuleInfoProvider().getReactModuleInfos().entrySet().iterator(), this, reactContext);
    }

    public abstract p286s6.a getReactModuleInfoProvider();

    protected List<ModuleSpec> getViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        return C3181o.l();
    }
}
