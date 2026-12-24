package F2;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: compiled from: JavaScriptReplyProxyImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends E2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsReplyProxyBoundaryInterface f2255a;

    public j(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.f2255a = jsReplyProxyBoundaryInterface;
    }

    public static j c(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) Ce.a.a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (j) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: F2.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.d(jsReplyProxyBoundaryInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object d(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        return new j(jsReplyProxyBoundaryInterface);
    }

    @Override // E2.a
    public void a(String str) {
        if (!q.f2284V.d()) {
            throw q.a();
        }
        this.f2255a.postMessage(str);
    }
}
