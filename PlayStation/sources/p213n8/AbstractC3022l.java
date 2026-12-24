package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: n8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3022l<TResult> {
    public AbstractC3022l<TResult> a(Executor executor, InterfaceC3015e interfaceC3015e) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    public AbstractC3022l<TResult> b(Executor executor, InterfaceC3016f<TResult> interfaceC3016f) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public AbstractC3022l<TResult> c(InterfaceC3016f<TResult> interfaceC3016f) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract AbstractC3022l<TResult> d(Executor executor, InterfaceC3017g interfaceC3017g);

    public abstract AbstractC3022l<TResult> e(InterfaceC3017g interfaceC3017g);

    public abstract AbstractC3022l<TResult> f(Executor executor, InterfaceC3018h<? super TResult> interfaceC3018h);

    public abstract AbstractC3022l<TResult> g(InterfaceC3018h<? super TResult> interfaceC3018h);

    public <TContinuationResult> AbstractC3022l<TContinuationResult> h(Executor executor, InterfaceC3013c<TResult, TContinuationResult> interfaceC3013c) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> AbstractC3022l<TContinuationResult> i(Executor executor, InterfaceC3013c<TResult, AbstractC3022l<TContinuationResult>> interfaceC3013c) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Exception j();

    public abstract TResult k();

    public abstract <X extends Throwable> TResult l(Class<X> cls);

    public abstract boolean m();

    public abstract boolean n();

    public abstract boolean o();

    public <TContinuationResult> AbstractC3022l<TContinuationResult> p(Executor executor, InterfaceC3021k<TResult, TContinuationResult> interfaceC3021k) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public <TContinuationResult> AbstractC3022l<TContinuationResult> q(InterfaceC3021k<TResult, TContinuationResult> interfaceC3021k) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
