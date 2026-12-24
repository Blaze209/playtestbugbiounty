package V9;

import U.C1111h0;
import U.C1128w;
import U.J0;
import X9.Video;
import android.annotation.SuppressLint;
import android.location.Location;
import android.util.Log;
import android.util.Size;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: V9.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSession+Video.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aK\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0011\u0010\u0011\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"LV9/j;", "", "enableAudio", "LX9/p;", "options", "Lkotlin/Function1;", "LX9/v;", "Lqc/E;", "callback", "LV9/c;", "onError", "e", "(LV9/j;ZLX9/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "g", "(LV9/j;)V", "b", "c", "d", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1158w {
    public static final void b(C1146j c1146j) {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        c1146j.R1(true);
        g(c1146j);
    }

    public static final void c(C1146j c1146j) {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        C1111h0 recording = c1146j.getRecording();
        if (recording == null) {
            throw new i0();
        }
        recording.A();
    }

    public static final void d(C1146j c1146j) {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        C1111h0 recording = c1146j.getRecording();
        if (recording == null) {
            throw new i0();
        }
        recording.D();
    }

    @SuppressLint({"MissingPermission", "RestrictedApi"})
    public static final void e(final C1146j c1146j, boolean z10, final X9.p options, final Function1<? super Video, p262qc.E> callback, final Function1<? super AbstractC1139c, p262qc.E> onError) {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        kotlin.jvm.internal.l.g(options, "options");
        kotlin.jvm.internal.l.g(callback, "callback");
        kotlin.jvm.internal.l.g(onError, "onError");
        if (c1146j.getCamera() == null) {
            throw new C1143g();
        }
        if (c1146j.getRecording() != null) {
            throw new q0();
        }
        final U.x0<U.U> x0VarU1 = c1146j.u1();
        if (x0VarU1 == null) {
            throw new w0();
        }
        U.r.a aVar = new U.r.a(options.getFile().getFile());
        Location location = c1146j.getMetadataProvider().getLocation();
        if (location != null) {
            Log.i("CameraSession", "Setting Video Location to " + location.getLatitude() + ", " + location.getLongitude() + "...");
            aVar.a(location);
        }
        U.r rVarB = aVar.b();
        kotlin.jvm.internal.l.f(rVarB, "build(...)");
        C1128w c1128wS0 = ((U.U) x0VarU1.F0()).s0(c1146j.getContext(), rVarB);
        kotlin.jvm.internal.l.f(c1128wS0, "prepareRecording(...)");
        if (z10) {
            c1146j.I();
            c1128wS0 = C1128w.l(c1128wS0, false, 1, null);
        }
        C1128w c1128wA = c1128wS0.a();
        c1146j.R1(false);
        c1146j.Q1(c1128wA.j(C1145i.INSTANCE.b(), new p340w0.a() { // from class: V9.v
            @Override // p340w0.a
            public final void accept(Object obj) throws v0 {
                C1158w.f(c1146j, onError, options, x0VarU1, callback, (J0) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C1146j c1146j, Function1 function1, X9.p pVar, U.x0 x0Var, Function1 function2, J0 event) throws v0 {
        kotlin.jvm.internal.l.g(event, "event");
        if (event instanceof J0.d) {
            Log.i("CameraSession", "Recording started!");
            return;
        }
        if (event instanceof J0.c) {
            Log.i("CameraSession", "Recording resumed!");
            return;
        }
        if (event instanceof J0.b) {
            Log.i("CameraSession", "Recording paused!");
            return;
        }
        if (event instanceof J0.e) {
            Log.i("CameraSession", "Status update! Recorded " + ((J0.e) event).d().b() + " bytes.");
            return;
        }
        if (event instanceof J0.a) {
            if (c1146j.getIsRecordingCanceled()) {
                Log.i("CameraSession", "Recording was canceled, deleting file..");
                function1.invoke(new p0());
                try {
                    pVar.getFile().getFile().delete();
                    return;
                } catch (Throwable th) {
                    c1146j.getCallback().onError(new I(th));
                    return;
                }
            }
            Log.i("CameraSession", "Recording stopped!");
            J0.a aVar = (J0.a) event;
            o0 o0VarA = W9.n.a(aVar);
            if (o0VarA != null) {
                if (!o0VarA.getWasVideoRecorded()) {
                    Log.e("CameraSession", "Video Recorder encountered a fatal error!", o0VarA);
                    function1.invoke(o0VarA);
                    return;
                }
                Log.e("CameraSession", "Video Recorder encountered an error, but the video was recorded anyways.", o0VarA);
            }
            long jC = aVar.d().c() / ((long) 1000000);
            Log.i("CameraSession", "Successfully completed video recording! Captured " + (jC / 1000.0d) + " seconds.");
            String path = aVar.l().a().getPath();
            if (path == null) {
                throw new v0(false, null);
            }
            Size sizeG = x0Var.g();
            if (sizeG == null) {
                sizeG = new Size(0, 0);
            }
            function2.invoke(new Video(path, jC, sizeG));
        }
    }

    public static final void g(C1146j c1146j) {
        kotlin.jvm.internal.l.g(c1146j, "<this>");
        C1111h0 recording = c1146j.getRecording();
        if (recording == null) {
            throw new i0();
        }
        recording.I();
        c1146j.Q1(null);
    }
}
