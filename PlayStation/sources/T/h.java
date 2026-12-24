package T;

import android.content.Context;
import androidx.p018lifecycle.InterfaceC1444n;
import app.notifee.core.event.NotificationEvent;
import com.google.common.util.concurrent.q;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p354x.C3252q;
import p354x.InterfaceC3239i;
import p354x.InterfaceC3250o;
import p354x.InterfaceC3251p;
import p354x.K0;

/* JADX INFO: compiled from: ProcessCameraProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f\"\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f\"\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"LT/h;", "", "LT/e;", "lifecycleCameraProvider", "<init>", "(LT/e;)V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/q;", "Ljava/lang/Void;", "e", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/q;", "", "Lx/K0;", "useCases", "Lqc/E;", "f", "([Lx/K0;)V", "Landroidx/lifecycle/n;", "lifecycleOwner", "Lx/q;", "cameraSelector", "Lx/i;", "c", "(Landroidx/lifecycle/n;Lx/q;[Lx/K0;)Lx/i;", "a", "LT/e;", "", "Lx/o;", "d", "()Ljava/util/List;", "availableCameraInfos", "b", "camera-lifecycle_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class h implements InterfaceC3251p {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f8477c = new h(new e());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e lifecycleCameraProvider;

    /* JADX INFO: renamed from: T.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LT/h$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/q;", "LT/h;", "b", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/q;", "sAppInstance", "LT/h;", "camera-lifecycle_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: T.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProcessCameraProvider.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/lang/Void;", "kotlin.jvm.PlatformType", "it", "LT/h;", "a", "(Ljava/lang/Void;)LT/h;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
        static final class C0120a extends n implements Function1<Void, h> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0120a f8479q = new C0120a();

            C0120a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final h invoke(Void r10) {
                return h.f8477c;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h c(Function1 tmp0, Object obj) {
            l.g(tmp0, "$tmp0");
            return (h) tmp0.invoke(obj);
        }

        public final q<h> b(Context context) {
            l.g(context, "context");
            p340w0.f.g(context);
            q qVarE = h.f8477c.e(context);
            final C0120a c0120a = C0120a.f8479q;
            q<h> qVarG = F.n.G(qVarE, new p189m.a() { // from class: T.g
                @Override // p189m.a
                public final Object apply(Object obj) {
                    return h.Companion.c(c0120a, obj);
                }
            }, E.c.b());
            l.f(qVarG, "transform(\n             …tExecutor()\n            )");
            return qVarG;
        }

        private Companion() {
        }
    }

    private h(e eVar) {
        this.lifecycleCameraProvider = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q<Void> e(Context context) {
        return this.lifecycleCameraProvider.v(context, null);
    }

    public InterfaceC3239i c(InterfaceC1444n lifecycleOwner, C3252q cameraSelector, K0... useCases) {
        l.g(lifecycleOwner, "lifecycleOwner");
        l.g(cameraSelector, "cameraSelector");
        l.g(useCases, "useCases");
        return this.lifecycleCameraProvider.p(lifecycleOwner, cameraSelector, (K0[]) Arrays.copyOf(useCases, useCases.length));
    }

    public List<InterfaceC3250o> d() {
        return this.lifecycleCameraProvider.r();
    }

    public void f(K0... useCases) {
        l.g(useCases, "useCases");
        this.lifecycleCameraProvider.A((K0[]) Arrays.copyOf(useCases, useCases.length));
    }
}
