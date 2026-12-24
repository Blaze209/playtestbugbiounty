package Ta;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.sony.sie.metropolis.image.ThumbnailImageCreator;
import com.sony.sie.metropolis.push.NotificationFinder;
import com.sony.sie.metropolis.push.NotificationPermission;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: PushNotificationReactPackage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"LTa/a;", "Lcom/facebook/react/N;", "<init>", "()V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "Lcom/facebook/react/uimanager/ViewManager;", "createViewManagers", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "Lcom/facebook/react/bridge/NativeModule;", "createNativeModules", "app_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements N {
    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        l.g(reactContext, "reactContext");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NotificationFinder(reactContext));
        arrayList.add(new NotificationPermission(reactContext));
        arrayList.add(new ThumbnailImageCreator(reactContext));
        return arrayList;
    }

    @Override // com.facebook.react.N
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactContext) {
        l.g(reactContext, "reactContext");
        return C3181o.l();
    }
}
