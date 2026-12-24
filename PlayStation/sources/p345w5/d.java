package p345w5;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: ForwardingControllerListener2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0006\b\u0016\u0018\u0000 #*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\n\u0010\tJ+\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00018\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J+\u0010\u0018\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0001\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0001\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lw5/d;", "I", "Lw5/a;", "<init>", "()V", "Lw5/b;", "listener", "Lqc/E;", "S", "(Lw5/b;)V", "T", "", "id", "", "callerContext", "Lw5/b$a;", "extras", "p", "(Ljava/lang/String;Ljava/lang/Object;Lw5/b$a;)V", "imageInfo", "extraData", "D", "", "throwable", "A", "(Ljava/lang/String;Ljava/lang/Throwable;Lw5/b$a;)V", "(Ljava/lang/String;Lw5/b$a;)V", "b", "(Ljava/lang/String;Ljava/lang/Object;)V", "t", "(Ljava/lang/String;)V", "", "v", "Ljava/util/List;", "listeners", "w", "a", "ui-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class d<I> extends a<I> {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final List<b<I>> listeners = new ArrayList(2);

    @Override // p345w5.a, p345w5.b
    public void A(String id2, Throwable throwable, b.a extras) {
        l.g(id2, "id");
        int size = this.listeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    this.listeners.get(i10).A(id2, throwable, extras);
                    E e10 = E.f45250a;
                } catch (Exception e11) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFailure", e11);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p345w5.a, p345w5.b
    public void D(String id2, I imageInfo, b.a extraData) {
        l.g(id2, "id");
        int size = this.listeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    this.listeners.get(i10).D(id2, imageInfo, extraData);
                    E e10 = E.f45250a;
                } catch (Exception e11) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFinalImageSet", e11);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p345w5.a, p345w5.b
    public void I(String id2, b.a extras) {
        l.g(id2, "id");
        int size = this.listeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    this.listeners.get(i10).I(id2, extras);
                    E e10 = E.f45250a;
                } catch (Exception e11) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onRelease", e11);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    public final synchronized void S(b<I> listener) {
        l.g(listener, "listener");
        this.listeners.add(listener);
    }

    public final synchronized void T(b<I> listener) {
        l.g(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // p345w5.a, p345w5.b
    public void b(String id2, I imageInfo) {
        l.g(id2, "id");
        int size = this.listeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    this.listeners.get(i10).b(id2, imageInfo);
                    E e10 = E.f45250a;
                } catch (Exception e11) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageSet", e11);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p345w5.a, p345w5.b
    public void p(String id2, Object callerContext, b.a extras) {
        l.g(id2, "id");
        int size = this.listeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    this.listeners.get(i10).p(id2, callerContext, extras);
                    E e10 = E.f45250a;
                } catch (Exception e11) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onSubmit", e11);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p345w5.a, p345w5.b
    public void t(String id2) {
        l.g(id2, "id");
        int size = this.listeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    this.listeners.get(i10).t(id2);
                    E e10 = E.f45250a;
                } catch (Exception e11) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageFailed", e11);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }
}
