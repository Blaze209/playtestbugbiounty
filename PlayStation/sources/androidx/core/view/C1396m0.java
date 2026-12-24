package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.view.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroid/view/View;", "LYd/i;", "a", "(Landroid/view/View;)LYd/i;", "allViews", "core-ktx_release"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C1396m0 {

    /* JADX INFO: renamed from: androidx.core.view.m0$a */
    /* JADX INFO: compiled from: View.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {409, 411}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LYd/k;", "Landroid/view/View;", "Lqc/E;", "<anonymous>", "(LYd/k;)V"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class a extends kotlin.coroutines.jvm.internal.k implements Fc.o<Yd.k<? super View>, p352wc.d<? super p262qc.E>, Object> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16430u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f16431v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ View f16432w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, p352wc.d<? super a> dVar) {
            super(2, dVar);
            this.f16432w = view;
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Yd.k<? super View> kVar, p352wc.d<? super p262qc.E> dVar) {
            return ((a) create(kVar, dVar)).invokeSuspend(p262qc.E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<p262qc.E> create(Object obj, p352wc.d<?> dVar) {
            a aVar = new a(this.f16432w, dVar);
            aVar.f16431v = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Yd.k kVar;
            Object objE = p367xc.b.e();
            int i10 = this.f16430u;
            if (i10 != 0) {
                if (i10 == 1) {
                    kVar = (Yd.k) this.f16431v;
                    p262qc.p.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p262qc.p.b(obj);
                }
                return p262qc.E.f45250a;
            }
            p262qc.p.b(obj);
            kVar = (Yd.k) this.f16431v;
            View view = this.f16432w;
            this.f16431v = kVar;
            this.f16430u = 1;
            if (kVar.g(view, this) == objE) {
                return objE;
            }
            View view2 = this.f16432w;
            if (view2 instanceof ViewGroup) {
                Yd.i<View> iVarB = C1394l0.b((ViewGroup) view2);
                this.f16431v = null;
                this.f16430u = 2;
                if (kVar.l(iVarB, this) == objE) {
                    return objE;
                }
            }
            return p262qc.E.f45250a;
        }
    }

    public static final Yd.i<View> a(View view) {
        return Yd.l.b(new a(view, null));
    }
}
