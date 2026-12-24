package p215na;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.playstation.party.NavigationModule;
import com.playstation.party.NotificationModule;
import com.playstation.party.PartyCoreModule;
import com.playstation.party.video.SurfaceManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: PartyCorePackage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lna/B;", "Lcom/facebook/react/N;", "", "loadsNativeLibrary", "<init>", "(Z)V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "Lcom/facebook/react/bridge/NativeModule;", "createNativeModules", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "Lcom/facebook/react/uimanager/ViewManager;", "createViewManagers", "a", "Z", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class B implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean loadsNativeLibrary;

    public B() {
        this(false, 1, null);
    }

    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        l.g(reactContext, "reactContext");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PartyCoreModule(reactContext));
        arrayList.add(new NotificationModule(reactContext, this.loadsNativeLibrary));
        arrayList.add(new NavigationModule(reactContext));
        return arrayList;
    }

    @Override // com.facebook.react.N
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactContext) {
        l.g(reactContext, "reactContext");
        return C3181o.g(new SurfaceManager());
    }

    public B(boolean z10) {
        this.loadsNativeLibrary = z10;
    }

    public /* synthetic */ B(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }
}
