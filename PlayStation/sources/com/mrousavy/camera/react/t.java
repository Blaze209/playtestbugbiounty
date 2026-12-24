package com.mrousavy.camera.react;

import V9.C1146j;
import V9.C1155t;
import V9.N;
import android.content.res.Resources;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import p017ae.C1321n;
import p017ae.InterfaceC1317l;
import p262qc.E;
import p354x.C3242j0;

/* JADX INFO: compiled from: CameraView+Focus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mrousavy/camera/react/o;", "Lcom/facebook/react/bridge/ReadableMap;", "pointMap", "Lqc/E;", "a", "(Lcom/mrousavy/camera/react/o;Lcom/facebook/react/bridge/ReadableMap;Lwc/d;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {

    /* JADX INFO: compiled from: runOnUiThread.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC1317l f29315q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p068e0.m f29316u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ double f29317v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ double f29318w;

        public a(InterfaceC1317l interfaceC1317l, p068e0.m mVar, double d10, double d11) {
            this.f29315q = interfaceC1317l;
            this.f29316u = mVar;
            this.f29317v = d10;
            this.f29318w = d11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29315q.isCancelled()) {
                throw new CancellationException();
            }
            float f10 = Resources.getSystem().getDisplayMetrics().density;
            this.f29315q.resumeWith(p262qc.o.b(this.f29316u.getMeteringPointFactory().b(((float) this.f29317v) * f10, ((float) this.f29318w) * f10)));
        }
    }

    /* JADX INFO: compiled from: CameraView+Focus.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraView_FocusKt", f = "CameraView+Focus.kt", l = {27, 18}, m = "focus")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f29319q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f29320u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        double f29321v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        double f29322w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f29323x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f29324y;

        b(p352wc.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f29323x = obj;
            this.f29324y |= Integer.MIN_VALUE;
            return t.a(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(o oVar, ReadableMap readableMap, p352wc.d<? super E> dVar) throws N {
        b bVar;
        Object objB;
        C1146j cameraSession;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f29324y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f29324y = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objZ = bVar.f29323x;
        Object objE = p367xc.b.e();
        int i11 = bVar.f29324y;
        if (i11 != 0) {
            if (i11 == 1) {
                oVar = (o) bVar.f29319q;
                p262qc.p.b(objZ);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p262qc.p.b(objZ);
            }
            return E.f45250a;
        }
        p262qc.p.b(objZ);
        double d10 = readableMap.getDouble("x");
        double d11 = readableMap.getDouble("y");
        p068e0.m previewView = oVar.getPreviewView();
        if (previewView == null) {
            throw new N();
        }
        if (UiThreadUtil.isOnUiThread()) {
            float f10 = Resources.getSystem().getDisplayMetrics().density;
            objB = previewView.getMeteringPointFactory().b(((float) d10) * f10, ((float) d11) * f10);
        } else {
            bVar.f29319q = oVar;
            bVar.f29320u = previewView;
            bVar.f29321v = d10;
            bVar.f29322w = d11;
            bVar.f29324y = 1;
            C1321n c1321n = new C1321n(p367xc.b.c(bVar), 1);
            c1321n.F();
            UiThreadUtil.runOnUiThread(new a(c1321n, previewView, d10, d11));
            objZ = c1321n.z();
            if (objZ == p367xc.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(bVar);
            }
            if (objZ == objE) {
                return objE;
            }
        }
        kotlin.jvm.internal.l.f(objB, "runOnUiThreadAndWait(...)");
        cameraSession = oVar.getCameraSession();
        bVar.f29319q = null;
        bVar.f29320u = null;
        bVar.f29324y = 2;
        if (C1155t.b(cameraSession, (C3242j0) objB, bVar) == objE) {
            return objE;
        }
        return E.f45250a;
        objB = objZ;
        kotlin.jvm.internal.l.f(objB, "runOnUiThreadAndWait(...)");
        cameraSession = oVar.getCameraSession();
        bVar.f29319q = null;
        bVar.f29320u = null;
        bVar.f29324y = 2;
        if (C1155t.b(cameraSession, (C3242j0) objB, bVar) == objE) {
            return objE;
        }
        return E.f45250a;
    }
}
