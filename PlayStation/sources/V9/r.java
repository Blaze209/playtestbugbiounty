package V9;

import X9.CameraDeviceFormat;
import android.annotation.SuppressLint;
import android.util.Log;
import android.util.Range;
import androidx.p018lifecycle.AbstractC1440j;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InterfaceC2923g;
import p262qc.InterfaceC3140c;
import p277rc.C3181o;
import p354x.C3252q;
import p354x.InterfaceC3239i;
import p354x.InterfaceC3250o;
import p354x.K0;
import p354x.M0;

/* JADX INFO: compiled from: CameraSession+Configuration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\t*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a$\u0010\u0013\u001a\u00020\t*\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0081@¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\t*\u00020\f2\u0006\u0010\u0015\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0016\u0010\u0010\u001a\u001b\u0010\u0017\u001a\u00020\t*\u00020\f2\u0006\u0010\u0015\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"", "propName", "LX9/b;", "format", "LV9/c;", "throwIfNotMet", "Lkotlin/Function1;", "", "requirement", "Lqc/E;", "h", "(Ljava/lang/String;LX9/b;LV9/c;Lkotlin/jvm/functions/Function1;)V", "LV9/j;", "LV9/a;", "configuration", "l", "(LV9/j;LV9/a;)V", "LT/h;", "provider", "i", "(LV9/j;LT/h;LV9/a;Lwc/d;)Ljava/lang/Object;", "config", "s", "k", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r {

    /* JADX INFO: compiled from: CameraSession+Configuration.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements androidx.p018lifecycle.x, InterfaceC2923g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f9997a;

        a(Function1 function) {
            kotlin.jvm.internal.l.g(function, "function");
            this.f9997a = function;
        }

        @Override // kotlin.jvm.internal.InterfaceC2923g
        public final InterfaceC3140c<?> a() {
            return this.f9997a;
        }

        @Override // androidx.p018lifecycle.x
        public final /* synthetic */ void b(Object obj) {
            this.f9997a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.p018lifecycle.x) && (obj instanceof InterfaceC2923g)) {
                return kotlin.jvm.internal.l.c(a(), ((InterfaceC2923g) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    private static final void h(String str, CameraDeviceFormat cameraDeviceFormat, AbstractC1139c abstractC1139c, Function1<? super CameraDeviceFormat, Boolean> function1) throws AbstractC1139c {
        if (cameraDeviceFormat == null) {
            throw new n0(str);
        }
        if (!function1.invoke(cameraDeviceFormat).booleanValue()) {
            throw abstractC1139c;
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static final Object i(final C1146j c1146j, T.h hVar, CameraConfiguration cameraConfiguration, p352wc.d<? super p262qc.E> dVar) throws f0, h0 {
        InterfaceC3250o interfaceC3250oD;
        Log.i("CameraSession", "Binding Camera #" + cameraConfiguration.getCameraId() + "...");
        c1146j.D();
        List<? extends K0> listQ = C3181o.q(c1146j.getPreviewOutput(), c1146j.getPhotoOutput(), c1146j.u1(), c1146j.getFrameProcessorOutput(), c1146j.getCodeScannerOutput());
        if (listQ.isEmpty()) {
            throw new h0();
        }
        String cameraId = cameraConfiguration.getCameraId();
        if (cameraId == null) {
            throw new f0();
        }
        C3252q c3252qB = W9.c.b(new C3252q.a(), cameraId).b();
        kotlin.jvm.internal.l.f(c3252qB, "build(...)");
        if (!c1146j.B0().isEmpty()) {
            int size = c1146j.B0().size();
            InterfaceC3239i interfaceC3239iI0 = c1146j.getCamera();
            Log.i("CameraSession", "Unbinding " + size + " use-cases for Camera #" + ((interfaceC3239iI0 == null || (interfaceC3250oD = interfaceC3239iI0.d()) == null) ? null : W9.a.a(interfaceC3250oD)) + "...");
            K0[] k0Arr = (K0[]) c1146j.B0().toArray(new K0[0]);
            hVar.f((K0[]) Arrays.copyOf(k0Arr, k0Arr.length));
        }
        Log.i("CameraSession", "Binding " + listQ.size() + " use-cases...");
        K0[] k0Arr2 = (K0[]) listQ.toArray(new K0[0]);
        c1146j.J1(hVar.c(c1146j, c3252qB, (K0[]) Arrays.copyOf(k0Arr2, k0Arr2.length)));
        c1146j.getCallback().a();
        c1146j.L1(listQ);
        final kotlin.jvm.internal.z zVar = new kotlin.jvm.internal.z();
        InterfaceC3239i interfaceC3239iI1 = c1146j.getCamera();
        kotlin.jvm.internal.l.d(interfaceC3239iI1);
        interfaceC3239iI1.d().c().i(c1146j, new a(new Function1() { // from class: V9.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return r.j(zVar, c1146j, (p354x.r) obj);
            }
        }));
        Log.i("CameraSession", "Successfully bound Camera #" + cameraConfiguration.getCameraId() + "!");
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E j(kotlin.jvm.internal.z zVar, C1146j c1146j, p354x.r rVar) {
        Log.i("CameraSession", "Camera State: " + rVar.d() + " (has error: " + (rVar.c() != null) + ")");
        boolean z10 = rVar.d() == x.r.b.OPEN;
        if (z10 != zVar.f38662q) {
            if (z10) {
                c1146j.getCallback().g();
            } else {
                c1146j.getCallback().d();
            }
            zVar.f38662q = z10;
        }
        x.r.a aVarC = rVar.c();
        if (aVarC != null) {
            c1146j.getCallback().onError(W9.m.a(aVarC));
        }
        return p262qc.E.f45250a;
    }

    public static final void k(C1146j c1146j, CameraConfiguration config) {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        kotlin.jvm.internal.l.g(config, "config");
        if (config.getIsActive()) {
            c1146j.getLifecycleRegistry().m(AbstractC1440j.b.STARTED);
            c1146j.getLifecycleRegistry().m(AbstractC1440j.b.RESUMED);
        } else {
            c1146j.getLifecycleRegistry().m(AbstractC1440j.b.STARTED);
            c1146j.getLifecycleRegistry().m(AbstractC1440j.b.CREATED);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static final void l(C1146j c1146j, final CameraConfiguration configuration) throws AbstractC1139c {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        kotlin.jvm.internal.l.g(configuration, "configuration");
        String cameraId = configuration.getCameraId();
        kotlin.jvm.internal.l.d(cameraId);
        Log.i("CameraSession", "Creating new Outputs for Camera #" + cameraId + "...");
        final Range<Integer> rangeO = configuration.o();
        CameraDeviceFormat format = configuration.getFormat();
        Log.i("CameraSession", "Using FPS Range: " + rangeO);
        CameraConfiguration.g<CameraConfiguration.Photo> gVarM = configuration.m();
        CameraConfiguration.g.b bVar = gVarM instanceof CameraConfiguration.g.b ? (CameraConfiguration.g.b) gVarM : null;
        CameraConfiguration.g<CameraConfiguration.Video> gVarQ = configuration.q();
        CameraConfiguration.g.b bVar2 = gVarQ instanceof CameraConfiguration.g.b ? (CameraConfiguration.g.b) gVarQ : null;
        CameraConfiguration.g<CameraConfiguration.Preview> gVarN = configuration.n();
        CameraConfiguration.g.b bVar3 = gVarN instanceof CameraConfiguration.g.b ? (CameraConfiguration.g.b) gVarN : null;
        if (bVar3 != null) {
            Log.i("CameraSession", "Creating Preview output...");
            x.r0.a aVar = new x.r0.a();
            if (configuration.getVideoStabilizationMode().f(X9.y.CINEMATIC)) {
                h("videoStabilizationMode", format, new a0(configuration.getVideoStabilizationMode()), new Function1() { // from class: V9.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(r.q(configuration, (CameraDeviceFormat) obj));
                    }
                });
                aVar.j(true);
            }
            if (rangeO != null) {
                Object upper = rangeO.getUpper();
                kotlin.jvm.internal.l.f(upper, "getUpper(...)");
                h("fps", format, new T(((Number) upper).intValue()), new Function1() { // from class: V9.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(r.r(rangeO, (CameraDeviceFormat) obj));
                    }
                });
                aVar.o(rangeO);
            }
            if (format != null) {
                O.c cVarA = W9.k.e(new O.c.a(), bVar2 != null ? format.g() : format.c()).c(0).a();
                kotlin.jvm.internal.l.f(cVarA, "build(...)");
                aVar.k(cVarA);
            }
            p354x.r0 r0VarE = aVar.e();
            kotlin.jvm.internal.l.f(r0VarE, "build(...)");
            r0VarE.p0(((CameraConfiguration.Preview) bVar3.a()).getSurfaceProvider());
            c1146j.O1(r0VarE);
        } else {
            c1146j.O1(null);
        }
        if (bVar != null) {
            Log.i("CameraSession", "Creating Photo output...");
            x.X.b bVar4 = new x.X.b();
            bVar4.h(((CameraConfiguration.Photo) bVar.a()).getPhotoQualityBalance().e());
            if (format != null) {
                Log.i("CameraSession", "Photo size: " + format.c());
                O.c cVarA2 = W9.k.e(new O.c.a(), format.c()).c(1).a();
                kotlin.jvm.internal.l.f(cVarA2, "build(...)");
                bVar4.l(cVarA2);
            }
            p354x.X xE = bVar4.e();
            kotlin.jvm.internal.l.f(xE, "build(...)");
            c1146j.N1(xE);
        } else {
            c1146j.N1(null);
        }
        if (bVar2 != null) {
            Log.i("CameraSession", "Creating Video output...");
            U.U uN1 = c1146j.getRecorderOutput();
            if (c1146j.getRecording() == null || uN1 == null) {
                Log.i("CameraSession", "Creating new Recorder...");
                U.U.i iVar = new U.U.i();
                if (format != null) {
                    iVar.f(format.f());
                }
                Double bitRateOverride = ((CameraConfiguration.Video) bVar2.a()).getBitRateOverride();
                if (bitRateOverride != null) {
                    iVar.g((int) (bitRateOverride.doubleValue() * ((double) 1000000)));
                }
                Double bitRateMultiplier = ((CameraConfiguration.Video) bVar2.a()).getBitRateMultiplier();
                if (bitRateMultiplier != null) {
                    double dDoubleValue = bitRateMultiplier.doubleValue();
                    if (format == null) {
                        throw new n0("videoBitRate");
                    }
                    Integer numC = Y9.f.INSTANCE.c(cameraId, format.g());
                    if (numC != null) {
                        iVar.g((int) (((double) numC.intValue()) * dDoubleValue));
                    }
                }
                uN1 = iVar.c();
                kotlin.jvm.internal.l.d(uN1);
            } else {
                Log.i("CameraSession", "Re-using active Recorder because we are currently recording...");
            }
            U.x0.d dVar = new U.x0.d(uN1);
            if (((CameraConfiguration.Video) bVar2.a()).getIsMirrored()) {
                dVar.k(1);
            } else {
                dVar.k(0);
            }
            if (configuration.getVideoStabilizationMode().f(X9.y.STANDARD)) {
                h("videoStabilizationMode", format, new a0(configuration.getVideoStabilizationMode()), new Function1() { // from class: V9.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(r.n(configuration, (CameraDeviceFormat) obj));
                    }
                });
                dVar.t(true);
            }
            if (rangeO != null) {
                Object upper2 = rangeO.getUpper();
                kotlin.jvm.internal.l.f(upper2, "getUpper(...)");
                h("fps", format, new T(((Number) upper2).intValue()), new Function1() { // from class: V9.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(r.o(rangeO, (CameraDeviceFormat) obj));
                    }
                });
                dVar.o(rangeO);
            }
            if (((CameraConfiguration.Video) bVar2.a()).getEnableHdr()) {
                h("videoHdr", format, new Z(), new Function1() { // from class: V9.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(r.m((CameraDeviceFormat) obj));
                    }
                });
                dVar.j(p354x.C.f48431e);
            }
            if (format != null) {
                Log.i("CameraSession", "Video size: " + format.g());
                O.c cVarA3 = W9.k.e(new O.c.a(), format.g()).c(0).a();
                kotlin.jvm.internal.l.f(cVarA3, "build(...)");
                dVar.l(cVarA3);
            }
            U.x0<U.U> x0VarE = dVar.e();
            kotlin.jvm.internal.l.f(x0VarE, "build(...)");
            c1146j.S1(x0VarE);
            c1146j.P1(uN1);
        } else {
            c1146j.S1(null);
            c1146j.P1(null);
        }
        CameraConfiguration.g<CameraConfiguration.FrameProcessor> gVarI = configuration.i();
        CameraConfiguration.g.b bVar5 = gVarI instanceof CameraConfiguration.g.b ? (CameraConfiguration.g.b) gVarI : null;
        if (bVar5 != null) {
            X9.l pixelFormat = ((CameraConfiguration.FrameProcessor) bVar5.a()).getPixelFormat();
            Log.i("CameraSession", "Creating " + pixelFormat + " Frame Processor output...");
            androidx.camera.core.f.c cVar = new androidx.camera.core.f.c();
            cVar.h(1);
            cVar.l(pixelFormat.e());
            if (rangeO != null) {
                Object upper3 = rangeO.getUpper();
                kotlin.jvm.internal.l.f(upper3, "getUpper(...)");
                h("fps", format, new T(((Number) upper3).intValue()), new Function1() { // from class: V9.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(r.p(rangeO, (CameraDeviceFormat) obj));
                    }
                });
                W9.d.a(cVar, rangeO);
            }
            if (format != null) {
                Log.i("CameraSession", "Frame Processor size: " + format.g());
                O.c cVarA4 = W9.k.e(new O.c.a(), format.g()).c(0).a();
                kotlin.jvm.internal.l.f(cVarA4, "build(...)");
                cVar.m(cVarA4);
            }
            androidx.camera.core.f fVarE = cVar.e();
            kotlin.jvm.internal.l.f(fVarE, "build(...)");
            fVarE.r0(C1145i.INSTANCE.c().getExecutor(), new P(c1146j.getCallback()));
            c1146j.M1(fVarE);
        } else {
            c1146j.M1(null);
        }
        CameraConfiguration.g<CameraConfiguration.CodeScanner> gVarD = configuration.d();
        CameraConfiguration.g.b bVar6 = gVarD instanceof CameraConfiguration.g.b ? (CameraConfiguration.g.b) gVarD : null;
        if (bVar6 != null) {
            Log.i("CameraSession", "Creating CodeScanner output...");
            androidx.camera.core.f fVarE2 = new androidx.camera.core.f.c().e();
            kotlin.jvm.internal.l.f(fVarE2, "build(...)");
            fVarE2.r0(C1145i.INSTANCE.a(), new C((CameraConfiguration.CodeScanner) bVar6.a(), c1146j.getCallback()));
            c1146j.K1(fVarE2);
        } else {
            c1146j.K1(null);
        }
        Log.i("CameraSession", "Successfully created new Outputs for Camera #" + configuration.getCameraId() + "!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(CameraDeviceFormat it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.getSupportsVideoHdr();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(CameraConfiguration cameraConfiguration, CameraDeviceFormat it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.h().contains(cameraConfiguration.getVideoStabilizationMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(Range range, CameraDeviceFormat it) {
        kotlin.jvm.internal.l.g(it, "it");
        return ((double) ((Number) range.getLower()).intValue()) >= it.getMinFps() && ((double) ((Number) range.getUpper()).intValue()) <= it.getMaxFps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(Range range, CameraDeviceFormat it) {
        kotlin.jvm.internal.l.g(it, "it");
        return ((double) ((Number) range.getLower()).intValue()) >= it.getMinFps() && ((double) ((Number) range.getUpper()).intValue()) <= it.getMaxFps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(CameraConfiguration cameraConfiguration, CameraDeviceFormat it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.h().contains(cameraConfiguration.getVideoStabilizationMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(Range range, CameraDeviceFormat it) {
        kotlin.jvm.internal.l.g(it, "it");
        return ((double) ((Number) range.getLower()).intValue()) >= it.getMinFps() && ((double) ((Number) range.getUpper()).intValue()) <= it.getMaxFps();
    }

    public static final void s(C1146j c1146j, CameraConfiguration config) throws K, C1143g {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        kotlin.jvm.internal.l.g(config, "config");
        InterfaceC3239i interfaceC3239iI0 = c1146j.getCamera();
        if (interfaceC3239iI0 == null) {
            throw new C1143g();
        }
        M0 m0F = interfaceC3239iI0.d().v().f();
        if (!kotlin.jvm.internal.l.b(m0F != null ? Float.valueOf(m0F.c()) : null, config.getZoom())) {
            interfaceC3239iI0.a().d(config.getZoom());
        }
        Integer numF = interfaceC3239iI0.d().f().f();
        boolean z10 = numF != null && numF.intValue() == 1;
        boolean z11 = config.getTorch() == X9.u.ON;
        if (z10 != z11) {
            if (z11 && !interfaceC3239iI0.d().r()) {
                throw new K();
            }
            interfaceC3239iI0.a().i(z11);
        }
        int iA = interfaceC3239iI0.d().j().a();
        Double exposure = config.getExposure();
        int iB = exposure != null ? Hc.a.b(exposure.doubleValue()) : 0;
        if (iA != iB) {
            interfaceC3239iI0.a().m(iB);
        }
    }
}
