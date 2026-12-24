package V9;

import android.annotation.SuppressLint;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;
import p354x.C3242j0;
import p354x.InterfaceC3239i;
import p354x.InterfaceC3241j;

/* JADX INFO: renamed from: V9.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSession+Focus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LV9/j;", "Lx/j0;", "meteringPoint", "Lqc/E;", "b", "(LV9/j;Lx/j0;Lwc/d;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1155t {

    /* JADX INFO: renamed from: V9.t$a */
    /* JADX INFO: compiled from: CameraSession+Focus.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.core.CameraSession_FocusKt", f = "CameraSession+Focus.kt", l = {22}, m = "focus")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f9998q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f9999u;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9998q = obj;
            this.f9999u |= Integer.MIN_VALUE;
            return C1155t.b(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @SuppressLint({"RestrictedApi"})
    public static final Object b(C1146j c1146j, C3242j0 c3242j0, p352wc.d<? super p262qc.E> dVar) throws Throwable {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f9999u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9999u = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objA = aVar.f9998q;
        Object objE = p367xc.b.e();
        int i11 = aVar.f9999u;
        try {
            if (i11 == 0) {
                p262qc.p.b(objA);
                InterfaceC3239i camera = c1146j.getCamera();
                if (camera == null) {
                    throw new C1143g();
                }
                p354x.F fB = new x.F.a(c3242j0).b();
                kotlin.jvm.internal.l.f(fB, "build(...)");
                if (!camera.d().w(fB)) {
                    throw new M();
                }
                List<C3242j0> listC = fB.c();
                kotlin.jvm.internal.l.f(listC, "getMeteringPointsAf(...)");
                Log.i("CameraSession", "Focusing to " + C3181o.p0(listC, null, null, null, 0, null, new Function1() { // from class: V9.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C1155t.c((C3242j0) obj);
                    }
                }, 31, null) + "...");
                com.google.common.util.concurrent.q<p354x.G> qVarJ = camera.a().j(fB);
                kotlin.jvm.internal.l.f(qVarJ, "startFocusAndMetering(...)");
                ExecutorService executorServiceB = C1145i.INSTANCE.b();
                aVar.f9999u = 1;
                objA = W9.f.a(qVarJ, executorServiceB, aVar);
                if (objA == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(objA);
            }
            if (((p354x.G) objA).c()) {
                Log.i("CameraSession", "Focused successfully!");
            } else {
                Log.i("CameraSession", "Focus failed.");
            }
            return p262qc.E.f45250a;
        } catch (InterfaceC3241j.a unused) {
            throw new L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(C3242j0 c3242j0) {
        return "(" + c3242j0.c() + ", " + c3242j0.d() + ")";
    }
}
