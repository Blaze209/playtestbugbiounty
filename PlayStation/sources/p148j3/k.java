package p148j3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import p017ae.C1321n;
import p017ae.InterfaceC1317l;
import p262qc.E;
import p262qc.o;
import p352wc.d;

/* JADX INFO: compiled from: ViewSizeResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ)\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, d2 = {"Lj3/k;", "Landroid/view/View;", "T", "Lj3/i;", "Lj3/g;", "a", "()Lj3/g;", "Lj3/a;", "getWidth", "()Lj3/a;", "getHeight", "", "paramSize", "viewSize", "paddingSize", "d", "(III)Lj3/a;", "Landroid/view/ViewTreeObserver;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "victim", "Lqc/E;", "e", "(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "c", "(Lwc/d;)Ljava/lang/Object;", "b", "()Landroid/view/View;", "view", "", "f", "()Z", "subtractPadding", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface k<T extends View> extends i {

    /* JADX INFO: compiled from: ViewSizeResolver.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<Throwable, E> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<T> f37617q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver f37618u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ b f37619v;

        a(k<T> kVar, ViewTreeObserver viewTreeObserver, b bVar) {
            this.f37617q = kVar;
            this.f37618u = viewTreeObserver;
            this.f37619v = bVar;
        }

        public final void a(Throwable th) {
            this.f37617q.e(this.f37618u, this.f37619v);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(Throwable th) {
            a(th);
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: ViewSizeResolver.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"j3/k$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "q", "Z", "isResumed", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private boolean isResumed;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ k<T> f37621u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver f37622v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ InterfaceC1317l<Size> f37623w;

        /* JADX WARN: Multi-variable type inference failed */
        b(k<T> kVar, ViewTreeObserver viewTreeObserver, InterfaceC1317l<? super Size> interfaceC1317l) {
            this.f37621u = kVar;
            this.f37622v = viewTreeObserver;
            this.f37623w = interfaceC1317l;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            Size sizeA = this.f37621u.a();
            if (sizeA != null) {
                this.f37621u.e(this.f37622v, this);
                if (!this.isResumed) {
                    this.isResumed = true;
                    this.f37623w.resumeWith(o.b(sizeA));
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    default Size a() {
        p148j3.a height;
        p148j3.a width = getWidth();
        if (width == null || (height = getHeight()) == null) {
            return null;
        }
        return new Size(width, height);
    }

    private default p148j3.a d(int paramSize, int viewSize, int paddingSize) {
        if (paramSize == -2) {
            return j3.a.b.f37598a;
        }
        int i10 = paramSize - paddingSize;
        if (i10 > 0) {
            return p148j3.a.C0423a.a(p148j3.b.a(i10));
        }
        int i11 = viewSize - paddingSize;
        if (i11 > 0) {
            return p148j3.a.C0423a.a(p148j3.b.a(i11));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    default void e(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            b().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    private default p148j3.a getHeight() {
        ViewGroup.LayoutParams layoutParams = b().getLayoutParams();
        return d(layoutParams != null ? layoutParams.height : -1, b().getHeight(), f() ? b().getPaddingTop() + b().getPaddingBottom() : 0);
    }

    private default p148j3.a getWidth() {
        ViewGroup.LayoutParams layoutParams = b().getLayoutParams();
        return d(layoutParams != null ? layoutParams.width : -1, b().getWidth(), f() ? b().getPaddingLeft() + b().getPaddingRight() : 0);
    }

    static /* synthetic */ <T extends View> Object i(k<T> kVar, d<? super Size> dVar) {
        Size sizeA = kVar.a();
        if (sizeA != null) {
            return sizeA;
        }
        C1321n c1321n = new C1321n(p367xc.b.c(dVar), 1);
        c1321n.F();
        ViewTreeObserver viewTreeObserver = kVar.b().getViewTreeObserver();
        b bVar = new b(kVar, viewTreeObserver, c1321n);
        viewTreeObserver.addOnPreDrawListener(bVar);
        c1321n.m(new a(kVar, viewTreeObserver, bVar));
        Object objZ = c1321n.z();
        if (objZ == p367xc.b.e()) {
            h.c(dVar);
        }
        return objZ;
    }

    T b();

    @Override // p148j3.i
    default Object c(d<? super Size> dVar) {
        return i(this, dVar);
    }

    default boolean f() {
        return true;
    }
}
