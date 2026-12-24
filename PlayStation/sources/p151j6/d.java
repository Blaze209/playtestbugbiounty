package p151j6;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import kotlin.Metadata;
import p058d6.g;

/* JADX INFO: compiled from: DevSupportManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001:\u00018J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H&¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001aH&¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u001aH&¢\u0006\u0004\b&\u0010$J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u001aH&¢\u0006\u0004\b(\u0010$J\u000f\u0010)\u001a\u00020\u0006H&¢\u0006\u0004\b)\u0010\u0011J?\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0018\u00010*2\u001a\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0018\u00010*H&¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001012\b\u00100\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H&¢\u0006\u0004\b4\u0010\u0011J\u001f\u00108\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00022\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H&¢\u0006\u0004\b:\u0010\u0011R\u0016\u0010>\u001a\u0004\u0018\u00010;8&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0016\u0010B\u001a\u0004\u0018\u00010?8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0016\u0010E\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010G\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0016\u0010I\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010DR\u001c\u0010L\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0016\u0010P\u001a\u0004\u0018\u00010M8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010T\u001a\u0004\u0018\u00010Q8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0016\u0010W\u001a\u0004\u0018\u00010\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010Z\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bX\u0010\u001c\"\u0004\bY\u0010$ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006[À\u0006\u0001"}, d2 = {"Lj6/d;", "Lcom/facebook/react/bridge/JSExceptionHandler;", "", "optionName", "Lj6/c;", "optionHandler", "Lqc/E;", "p", "(Ljava/lang/String;Lj6/c;)V", "appKey", "Landroid/view/View;", "b", "(Ljava/lang/String;)Landroid/view/View;", "rootView", "e", "(Landroid/view/View;)V", "q", "()V", "D", "A", "n", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "r", "(Lcom/facebook/react/bridge/ReactContext;)V", "E", "", "B", "()Z", "s", "Lj6/g;", "callback", "x", "(Lj6/g;)V", "isHotModuleReplacementEnabled", "c", "(Z)V", "isRemoteJSDebugEnabled", "g", "isFpsDebugEnabled", "f", "i", "Landroid/util/Pair;", "", "Lj6/j;", "errorInfo", "t", "(Landroid/util/Pair;)Landroid/util/Pair;", "moduleName", "Ld6/g;", "d", "(Ljava/lang/String;)Ld6/g;", "F", "message", "Lj6/d$a;", "listener", "a", "(Ljava/lang/String;Lj6/d$a;)V", "h", "Lw6/a;", "y", "()Lw6/a;", "devSettings", "Lj6/i;", "z", "()Lj6/i;", "redBoxHandler", "w", "()Ljava/lang/String;", "sourceUrl", "l", "downloadedJSBundleFile", "m", "lastErrorTitle", "C", "()[Lj6/j;", "lastErrorStack", "Lj6/f;", "v", "()Lj6/f;", "lastErrorType", "Landroid/app/Activity;", "k", "()Landroid/app/Activity;", "currentActivity", "j", "()Lcom/facebook/react/bridge/ReactContext;", "currentReactContext", "o", "u", "devSupportEnabled", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d extends JSExceptionHandler {

    /* JADX INFO: compiled from: DevSupportManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lj6/d$a;", "", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
    }

    void A();

    boolean B();

    j[] C();

    void D();

    void E(ReactContext reactContext);

    void F();

    void a(String message, a listener);

    View b(String appKey);

    void c(boolean isHotModuleReplacementEnabled);

    g d(String moduleName);

    void e(View rootView);

    void f(boolean isFpsDebugEnabled);

    void g(boolean isRemoteJSDebugEnabled);

    void h();

    void i();

    ReactContext j();

    Activity k();

    String l();

    String m();

    void n();

    boolean o();

    void p(String optionName, c optionHandler);

    void q();

    void r(ReactContext reactContext);

    void s();

    Pair<String, j[]> t(Pair<String, j[]> errorInfo);

    void u(boolean z10);

    f v();

    String w();

    void x(g callback);

    p346w6.a y();

    i z();
}
