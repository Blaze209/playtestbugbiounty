package com.facebook.react.devsupport;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReleaseDevSupportManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0016H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J?\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,\u0018\u00010+2\u001a\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,\u0018\u00010+H\u0016¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u00020\b2\n\u0010\u0010\u001a\u000601j\u0002`2H\u0016¢\u0006\u0004\b3\u00104J\u001b\u00107\u001a\u0004\u0018\u0001062\b\u00105\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\bH\u0016¢\u0006\u0004\b9\u0010\u0003J\u001f\u0010=\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0003R\u0014\u0010B\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010AR$\u0010F\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u00168V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bD\u0010%\"\u0004\bE\u0010\u0019R\u0016\u0010J\u001a\u0004\u0018\u00010G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0016\u0010N\u001a\u0004\u0018\u00010K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0016\u0010Q\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0016\u0010S\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0016\u0010U\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010PR\u001c\u0010X\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0016\u0010\\\u001a\u0004\u0018\u00010Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0016\u0010`\u001a\u0004\u0018\u00010]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0016\u0010c\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lcom/facebook/react/devsupport/W;", "Lj6/d;", "<init>", "()V", "", "optionName", "Lj6/c;", "optionHandler", "Lqc/E;", "p", "(Ljava/lang/String;Lj6/c;)V", "appKey", "Landroid/view/View;", "b", "(Ljava/lang/String;)Landroid/view/View;", "rootView", "e", "(Landroid/view/View;)V", "q", "D", "A", "n", "", "isHotModuleReplacementEnabled", "c", "(Z)V", "isRemoteJSDebugEnabled", "g", "isFpsDebugEnabled", "f", "i", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "r", "(Lcom/facebook/react/bridge/ReactContext;)V", "E", "B", "()Z", "s", "Lj6/g;", "callback", "x", "(Lj6/g;)V", "Landroid/util/Pair;", "", "Lj6/j;", "errorInfo", "t", "(Landroid/util/Pair;)Landroid/util/Pair;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "handleException", "(Ljava/lang/Exception;)V", "moduleName", "Ld6/g;", "d", "(Ljava/lang/String;)Ld6/g;", "F", "message", "Lj6/d$a;", "listener", "a", "(Ljava/lang/String;Lj6/d$a;)V", "h", "Lcom/facebook/react/bridge/DefaultJSExceptionHandler;", "Lcom/facebook/react/bridge/DefaultJSExceptionHandler;", "defaultJSExceptionHandler", "isDevSupportEnabled", "o", "u", "devSupportEnabled", "Lw6/a;", "y", "()Lw6/a;", "devSettings", "Lj6/i;", "z", "()Lj6/i;", "redBoxHandler", "w", "()Ljava/lang/String;", "sourceUrl", "l", "downloadedJSBundleFile", "m", "lastErrorTitle", "C", "()[Lj6/j;", "lastErrorStack", "Lj6/f;", "v", "()Lj6/f;", "lastErrorType", "Landroid/app/Activity;", "k", "()Landroid/app/Activity;", "currentActivity", "j", "()Lcom/facebook/react/bridge/ReactContext;", "currentReactContext", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class W implements p151j6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DefaultJSExceptionHandler defaultJSExceptionHandler = new DefaultJSExceptionHandler();

    @Override // p151j6.d
    public boolean B() {
        return false;
    }

    @Override // p151j6.d
    public p151j6.j[] C() {
        return null;
    }

    @Override // p151j6.d
    public void E(ReactContext reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
    }

    @Override // p151j6.d
    public void a(String message, j6.d.a listener) {
        kotlin.jvm.internal.l.g(message, "message");
        kotlin.jvm.internal.l.g(listener, "listener");
    }

    @Override // p151j6.d
    public View b(String appKey) {
        return null;
    }

    @Override // p151j6.d
    public p058d6.g d(String moduleName) {
        return null;
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        this.defaultJSExceptionHandler.handleException(e10);
    }

    @Override // p151j6.d
    public ReactContext j() {
        return null;
    }

    @Override // p151j6.d
    public Activity k() {
        return null;
    }

    @Override // p151j6.d
    public String l() {
        return null;
    }

    @Override // p151j6.d
    public String m() {
        return null;
    }

    @Override // p151j6.d
    public boolean o() {
        return false;
    }

    @Override // p151j6.d
    public void r(ReactContext reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
    }

    @Override // p151j6.d
    public p151j6.f v() {
        return null;
    }

    @Override // p151j6.d
    public String w() {
        return null;
    }

    @Override // p151j6.d
    public void x(p151j6.g callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
        callback.a(false);
    }

    @Override // p151j6.d
    public p346w6.a y() {
        return null;
    }

    @Override // p151j6.d
    public p151j6.i z() {
        return null;
    }

    @Override // p151j6.d
    public void A() {
    }

    @Override // p151j6.d
    public void D() {
    }

    @Override // p151j6.d
    public void F() {
    }

    @Override // p151j6.d
    public void h() {
    }

    @Override // p151j6.d
    public void i() {
    }

    @Override // p151j6.d
    public void n() {
    }

    @Override // p151j6.d
    public void q() {
    }

    @Override // p151j6.d
    public void s() {
    }

    @Override // p151j6.d
    public void c(boolean isHotModuleReplacementEnabled) {
    }

    @Override // p151j6.d
    public void e(View rootView) {
    }

    @Override // p151j6.d
    public void f(boolean isFpsDebugEnabled) {
    }

    @Override // p151j6.d
    public void g(boolean isRemoteJSDebugEnabled) {
    }

    @Override // p151j6.d
    public Pair<String, p151j6.j[]> t(Pair<String, p151j6.j[]> errorInfo) {
        return errorInfo;
    }

    @Override // p151j6.d
    public void u(boolean z10) {
    }

    @Override // p151j6.d
    public void p(String optionName, p151j6.c optionHandler) {
    }
}
