package V9;

import U.C1111h0;
import android.content.Context;
import android.media.AudioManager;
import android.util.Log;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.C1445o;
import androidx.p018lifecycle.InterfaceC1442l;
import androidx.p018lifecycle.InterfaceC1444n;
import com.facebook.react.bridge.UiThreadUtil;
import com.mrousavy.camera.frameprocessors.Frame;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;
import p354x.InterfaceC3239i;
import p354x.K0;

/* JADX INFO: renamed from: V9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSession.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ª\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u001a\u0017B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ$\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eH\u0087@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u00100\u001a\b\u0012\u0004\u0012\u00020+0*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R$\u00108\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010@\u001a\u0004\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010H\u001a\u0004\u0018\u00010A8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010Q\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010I8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010Y\u001a\u0004\u0018\u00010R8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010]\u001a\u0004\u0018\u00010R8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010T\u001a\u0004\b[\u0010V\"\u0004\b\\\u0010XR(\u0010e\u001a\b\u0012\u0004\u0012\u00020_0^8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001a\u0010k\u001a\u00020f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010q\u001a\u00020l8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR$\u0010x\u001a\u0004\u0018\u00010J8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u001a\u0010~\u001a\u00020y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R(\u0010\u0085\u0001\u001a\u00020\u007f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u0014\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u008b\u0001\u001a\u00030\u0086\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R,\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R)\u0010\u0097\u0001\u001a\u00020\u007f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0080\u0001\u001a\u0006\b\u0095\u0001\u0010\u0082\u0001\"\u0006\b\u0096\u0001\u0010\u0084\u0001R \u0010\u009d\u0001\u001a\u00030\u0098\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R \u0010£\u0001\u001a\u00030\u009e\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0013\u0010\u0016\u001a\u00020\u00158F¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010©\u0001\u001a\u00030¦\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001¨\u0006«\u0001"}, d2 = {"LV9/j;", "Ljava/io/Closeable;", "Landroidx/lifecycle/n;", "LV9/j0$a;", "Landroid/content/Context;", "context", "LV9/j$b;", "callback", "<init>", "(Landroid/content/Context;LV9/j$b;)V", "Lqc/E;", "T", "()V", "close", "Lkotlin/Function1;", "LV9/a;", "lambda", "S", "(Lkotlin/jvm/functions/Function1;Lwc/d;)Ljava/lang/Object;", "D", "I", "LX9/i;", "outputOrientation", "b", "(LX9/i;)V", "previewOrientation", "c", "q", "Landroid/content/Context;", "v0", "()Landroid/content/Context;", "u", "LV9/j$b;", "e0", "()LV9/j$b;", "v", "LV9/a;", "m0", "()LV9/a;", "setConfiguration$react_native_vision_camera_release", "(LV9/a;)V", "configuration", "Lcom/google/common/util/concurrent/q;", "LT/h;", "w", "Lcom/google/common/util/concurrent/q;", "getCameraProvider$react_native_vision_camera_release", "()Lcom/google/common/util/concurrent/q;", "cameraProvider", "Lx/i;", "x", "Lx/i;", "i0", "()Lx/i;", "J1", "(Lx/i;)V", "camera", "Lx/r0;", "y", "Lx/r0;", "d1", "()Lx/r0;", "O1", "(Lx/r0;)V", "previewOutput", "Lx/X;", "z", "Lx/X;", "b1", "()Lx/X;", "N1", "(Lx/X;)V", "photoOutput", "LU/x0;", "LU/U;", "A", "LU/x0;", "u1", "()LU/x0;", "S1", "(LU/x0;)V", "videoOutput", "Landroidx/camera/core/f;", "B", "Landroidx/camera/core/f;", "L0", "()Landroidx/camera/core/f;", "M1", "(Landroidx/camera/core/f;)V", "frameProcessorOutput", "C", "j0", "K1", "codeScannerOutput", "", "Lx/K0;", "Ljava/util/List;", "B0", "()Ljava/util/List;", "L1", "(Ljava/util/List;)V", "currentUseCases", "LV9/d0;", "E", "LV9/d0;", "V0", "()LV9/d0;", "metadataProvider", "LV9/j0;", "F", "LV9/j0;", "getOrientationManager$react_native_vision_camera_release", "()LV9/j0;", "orientationManager", "G", "LU/U;", "n1", "()LU/U;", "P1", "(LU/U;)V", "recorderOutput", "Lie/a;", "H", "Lie/a;", "getMutex$react_native_vision_camera_release", "()Lie/a;", "mutex", "", "Z", "isDestroyed$react_native_vision_camera_release", "()Z", "setDestroyed$react_native_vision_camera_release", "(Z)V", "isDestroyed", "Landroidx/lifecycle/o;", "J", "Landroidx/lifecycle/o;", "T0", "()Landroidx/lifecycle/o;", "lifecycleRegistry", "LU/h0;", "K", "LU/h0;", "t1", "()LU/h0;", "Q1", "(LU/h0;)V", "recording", "L", "w1", "R1", "isRecordingCanceled", "Landroid/media/AudioManager;", "M", "Landroid/media/AudioManager;", "b0", "()Landroid/media/AudioManager;", "audioManager", "Ljava/util/concurrent/Executor;", "N", "Ljava/util/concurrent/Executor;", "getMainExecutor$react_native_vision_camera_release", "()Ljava/util/concurrent/Executor;", "mainExecutor", "Y0", "()LX9/i;", "Landroidx/lifecycle/j;", "p", "()Landroidx/lifecycle/j;", "lifecycle", "O", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1146j implements Closeable, InterfaceC1444n, j0.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private U.x0<U.U> videoOutput;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private androidx.camera.core.f frameProcessorOutput;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private androidx.camera.core.f codeScannerOutput;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private List<? extends K0> currentUseCases;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final d0 metadataProvider;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final j0 orientationManager;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private U.U recorderOutput;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final ie.a mutex;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean isDestroyed;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final C1445o lifecycleRegistry;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private C1111h0 recording;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private boolean isRecordingCanceled;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final AudioManager audioManager;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private final Executor mainExecutor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final b callback;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private CameraConfiguration configuration;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final com.google.common.util.concurrent.q<T.h> cameraProvider;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3239i camera;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private p354x.r0 previewOutput;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private p354x.X photoOutput;

    /* JADX INFO: renamed from: V9.j$a */
    /* JADX INFO: compiled from: CameraSession.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"V9/j$a", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "Lqc/E;", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements InterfaceC1442l {
        a() {
        }

        @Override // androidx.p018lifecycle.InterfaceC1442l
        public void p(InterfaceC1444n source, AbstractC1440j.a event) {
            kotlin.jvm.internal.l.g(source, "source");
            kotlin.jvm.internal.l.g(event, "event");
            Log.i("CameraSession", "Camera Lifecycle changed to " + event.d() + "!");
        }
    }

    /* JADX INFO: renamed from: V9.j$b */
    /* JADX INFO: compiled from: CameraSession.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0013H&¢\u0006\u0004\b\u0018\u0010\u0016J%\u0010\u001e\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"LV9/j$b;", "", "", "error", "Lqc/E;", "onError", "(Ljava/lang/Throwable;)V", "Lcom/mrousavy/camera/frameprocessors/Frame;", "frame", "h", "(Lcom/mrousavy/camera/frameprocessors/Frame;)V", "a", "()V", "g", "d", "LX9/r;", "type", "i", "(LX9/r;)V", "LX9/i;", "outputOrientation", "b", "(LX9/i;)V", "previewOrientation", "c", "", "LM9/a;", "codes", "LV9/x;", "scannerFrame", "f", "(Ljava/util/List;LV9/x;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        void a();

        void b(X9.i outputOrientation);

        void c(X9.i previewOrientation);

        void d();

        void f(List<? extends M9.a> codes, CodeScannerFrame scannerFrame);

        void g();

        void h(Frame frame);

        void i(X9.r type);

        void onError(Throwable error);
    }

    /* JADX INFO: renamed from: V9.j$d */
    /* JADX INFO: compiled from: runOnUiThread.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1146j.this.getLifecycleRegistry().m(AbstractC1440j.b.DESTROYED);
        }
    }

    /* JADX INFO: renamed from: V9.j$e */
    /* JADX INFO: compiled from: CameraSession.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.core.CameraSession", f = "CameraSession.kt", l = {108, 232, 149}, m = "configure")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f9963q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f9964u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f9965v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f9966w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f9967x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f9969z;

        e(p352wc.d<? super e> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9967x = obj;
            this.f9969z |= Integer.MIN_VALUE;
            return C1146j.this.S(null, this);
        }
    }

    public C1146j(Context context, b callback) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(callback, "callback");
        this.context = context;
        this.callback = callback;
        this.cameraProvider = T.h.INSTANCE.b(context);
        this.currentUseCases = C3181o.l();
        this.metadataProvider = new d0(context);
        this.orientationManager = new j0(context, this);
        this.mutex = ie.g.b(false, 1, null);
        C1445o c1445o = new C1445o(this);
        this.lifecycleRegistry = c1445o;
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        Executor executorH = androidx.core.content.b.h(context);
        kotlin.jvm.internal.l.f(executorH, "getMainExecutor(...)");
        this.mainExecutor = executorH;
        c1445o.m(AbstractC1440j.b.CREATED);
        p().a(new a());
    }

    private final void T() {
        int iF = this.orientationManager.h().f();
        p354x.r0 r0Var = this.previewOutput;
        if (r0Var != null) {
            r0Var.q0(iF);
        }
        androidx.camera.core.f fVar = this.codeScannerOutput;
        if (fVar != null) {
            fVar.s0(iF);
        }
        int iF2 = this.orientationManager.g().f();
        p354x.X x10 = this.photoOutput;
        if (x10 != null) {
            x10.J0(iF2);
        }
        U.x0<U.U> x0Var = this.videoOutput;
        if (x0Var != null) {
            x0Var.X0(iF2);
        }
    }

    public final List<K0> B0() {
        return this.currentUseCases;
    }

    public final void D() {
        if (androidx.core.content.b.a(this.context, "android.permission.CAMERA") != 0) {
            throw new C1144h();
        }
    }

    public final void I() throws e0 {
        if (androidx.core.content.b.a(this.context, "android.permission.RECORD_AUDIO") != 0) {
            throw new e0();
        }
    }

    public final void J1(InterfaceC3239i interfaceC3239i) {
        this.camera = interfaceC3239i;
    }

    public final void K1(androidx.camera.core.f fVar) {
        this.codeScannerOutput = fVar;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final androidx.camera.core.f getFrameProcessorOutput() {
        return this.frameProcessorOutput;
    }

    public final void L1(List<? extends K0> list) {
        kotlin.jvm.internal.l.g(list, "<set-?>");
        this.currentUseCases = list;
    }

    public final void M1(androidx.camera.core.f fVar) {
        this.frameProcessorOutput = fVar;
    }

    public final void N1(p354x.X x10) {
        this.photoOutput = x10;
    }

    public final void O1(p354x.r0 r0Var) {
        this.previewOutput = r0Var;
    }

    public final void P1(U.U u10) {
        this.recorderOutput = u10;
    }

    public final void Q1(C1111h0 c1111h0) {
        this.recording = c1111h0;
    }

    public final void R1(boolean z10) {
        this.isRecordingCanceled = z10;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c3 A[Catch: all -> 0x00ca, TryCatch #5 {all -> 0x00ca, blocks: (B:78:0x0198, B:38:0x00aa, B:39:0x00b2, B:40:0x00b5, B:42:0x00c3, B:45:0x00cd, B:47:0x00d1, B:48:0x00d8, B:83:0x01a3), top: B:104:0x00aa, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd A[Catch: all -> 0x00ca, TryCatch #5 {all -> 0x00ca, blocks: (B:78:0x0198, B:38:0x00aa, B:39:0x00b2, B:40:0x00b5, B:42:0x00c3, B:45:0x00cd, B:47:0x00d1, B:48:0x00d8, B:83:0x01a3), top: B:104:0x00aa, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[Catch: all -> 0x00ca, TryCatch #5 {all -> 0x00ca, blocks: (B:78:0x0198, B:38:0x00aa, B:39:0x00b2, B:40:0x00b5, B:42:0x00c3, B:45:0x00cd, B:47:0x00d1, B:48:0x00d8, B:83:0x01a3), top: B:104:0x00aa, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #5 {all -> 0x00ca, blocks: (B:78:0x0198, B:38:0x00aa, B:39:0x00b2, B:40:0x00b5, B:42:0x00c3, B:45:0x00cd, B:47:0x00d1, B:48:0x00d8, B:83:0x01a3), top: B:104:0x00aa, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2 A[Catch: all -> 0x00f9, TryCatch #4 {all -> 0x00f9, blocks: (B:49:0x00ec, B:51:0x00f2, B:54:0x00ff, B:56:0x0105), top: B:102:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0105 A[Catch: all -> 0x00f9, TRY_LEAVE, TryCatch #4 {all -> 0x00f9, blocks: (B:49:0x00ec, B:51:0x00f2, B:54:0x00ff, B:56:0x0105), top: B:102:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0125 A[Catch: all -> 0x0043, TryCatch #3 {all -> 0x0043, blocks: (B:14:0x003e, B:62:0x011f, B:64:0x0125, B:65:0x0128, B:67:0x012e, B:68:0x0131, B:70:0x0137, B:71:0x0140, B:73:0x0146, B:74:0x014f), top: B:100:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x012e A[Catch: all -> 0x0043, TryCatch #3 {all -> 0x0043, blocks: (B:14:0x003e, B:62:0x011f, B:64:0x0125, B:65:0x0128, B:67:0x012e, B:68:0x0131, B:70:0x0137, B:71:0x0140, B:73:0x0146, B:74:0x014f), top: B:100:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0137 A[Catch: all -> 0x0043, TryCatch #3 {all -> 0x0043, blocks: (B:14:0x003e, B:62:0x011f, B:64:0x0125, B:65:0x0128, B:67:0x012e, B:68:0x0131, B:70:0x0137, B:71:0x0140, B:73:0x0146, B:74:0x014f), top: B:100:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0146 A[Catch: all -> 0x0043, TryCatch #3 {all -> 0x0043, blocks: (B:14:0x003e, B:62:0x011f, B:64:0x0125, B:65:0x0128, B:67:0x012e, B:68:0x0131, B:70:0x0137, B:71:0x0140, B:73:0x0146, B:74:0x014f), top: B:100:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00d8, please report this as an issue */
    public final Object S(Function1<? super CameraConfiguration, p262qc.E> function1, p352wc.d<? super p262qc.E> dVar) throws Throwable {
        e eVar;
        C1146j c1146j;
        T.h hVar;
        Function1<? super CameraConfiguration, p262qc.E> function2;
        ie.a aVar;
        CameraConfiguration cameraConfigurationA;
        CameraConfiguration.Difference differenceB;
        C1146j c1146j2;
        ie.a aVar2;
        CameraConfiguration.Difference difference;
        CameraConfiguration cameraConfiguration;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i10 = eVar.f9969z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f9969z = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        Object objA = eVar.f9967x;
        Object objE = p367xc.b.e();
        int i11 = eVar.f9969z;
        if (i11 == 0) {
            p262qc.p.b(objA);
            if (!UiThreadUtil.isOnUiThread()) {
                throw new Error("configure { ... } must be called from the Main UI Thread!");
            }
            Log.i("CameraSession", "configure { ... }: Waiting for lock...");
            try {
                com.google.common.util.concurrent.q<T.h> qVar = this.cameraProvider;
                Executor executor = this.mainExecutor;
                eVar.f9963q = this;
                eVar.f9964u = function1;
                eVar.f9969z = 1;
                objA = W9.f.a(qVar, executor, eVar);
                if (objA == objE) {
                    return objE;
                }
                c1146j = this;
            } catch (Throwable th) {
                th = th;
                c1146j = this;
                Log.e("CameraSession", "Failed to get CameraProvider! Error: " + th.getMessage(), th);
                c1146j.callback.onError(th);
                return p262qc.E.f45250a;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    difference = (CameraConfiguration.Difference) eVar.f9966w;
                    cameraConfiguration = (CameraConfiguration) eVar.f9965v;
                    aVar2 = (ie.a) eVar.f9964u;
                    c1146j2 = (C1146j) eVar.f9963q;
                    try {
                        p262qc.p.b(objA);
                        cameraConfigurationA = cameraConfiguration;
                        if (difference.getSidePropsChanged()) {
                            r.s(c1146j2, cameraConfigurationA);
                        }
                        if (difference.getIsActiveChanged()) {
                            r.k(c1146j2, cameraConfigurationA);
                        }
                        if (difference.getOrientationChanged()) {
                            c1146j2.orientationManager.j(cameraConfigurationA.getOutputOrientation());
                        }
                        if (difference.getLocationChanged()) {
                            c1146j2.metadataProvider.a(cameraConfigurationA.getEnableLocation());
                        }
                        Log.i("CameraSession", "configure { ... }: Completed CameraSession Configuration! (State: " + c1146j2.p().getState() + ")");
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            Log.e("CameraSession", "Failed to configure CameraSession! Error: " + th.getMessage() + ", Config-Diff: " + difference, th);
                            c1146j2.callback.onError(th);
                        } catch (Throwable th3) {
                            th = th3;
                            aVar = aVar2;
                            aVar.c(null);
                            throw th;
                        }
                    }
                    aVar = aVar2;
                    p262qc.E e10 = p262qc.E.f45250a;
                    aVar.c(null);
                    return p262qc.E.f45250a;
                }
                aVar = (ie.a) eVar.f9966w;
                T.h hVar2 = (T.h) eVar.f9965v;
                function2 = (Function1) eVar.f9964u;
                C1146j c1146j3 = (C1146j) eVar.f9963q;
                p262qc.p.b(objA);
                hVar = hVar2;
                c1146j = c1146j3;
                try {
                    CameraConfiguration.Companion companion = CameraConfiguration.INSTANCE;
                    cameraConfigurationA = companion.a(c1146j.configuration);
                    try {
                        function2.invoke(cameraConfigurationA);
                        differenceB = companion.b(c1146j.configuration, cameraConfigurationA);
                        c1146j.configuration = cameraConfigurationA;
                        if (!differenceB.b()) {
                            Log.i("CameraSession", "Nothing changed, aborting configure { ... }");
                        } else if (c1146j.isDestroyed) {
                            Log.i("CameraSession", "CameraSession is already destroyed. Skipping configure { ... }");
                        } else {
                            Log.i("CameraSession", "configure { ... }: Updating CameraSession Configuration... " + differenceB);
                            try {
                                if (differenceB.getOutputsChanged()) {
                                    r.l(c1146j, cameraConfigurationA);
                                    c1146j.T();
                                }
                                if (differenceB.getDeviceChanged()) {
                                    eVar.f9963q = c1146j;
                                    eVar.f9964u = aVar;
                                    eVar.f9965v = cameraConfigurationA;
                                    eVar.f9966w = differenceB;
                                    eVar.f9969z = 3;
                                    if (r.i(c1146j, hVar, cameraConfigurationA, eVar) == objE) {
                                        return objE;
                                    }
                                    c1146j2 = c1146j;
                                    cameraConfiguration = cameraConfigurationA;
                                    aVar2 = aVar;
                                    difference = differenceB;
                                    cameraConfigurationA = cameraConfiguration;
                                } else {
                                    c1146j2 = c1146j;
                                    aVar2 = aVar;
                                    difference = differenceB;
                                }
                                if (difference.getSidePropsChanged()) {
                                    r.s(c1146j2, cameraConfigurationA);
                                }
                                if (difference.getIsActiveChanged()) {
                                    r.k(c1146j2, cameraConfigurationA);
                                }
                                if (difference.getOrientationChanged()) {
                                    c1146j2.orientationManager.j(cameraConfigurationA.getOutputOrientation());
                                }
                                if (difference.getLocationChanged()) {
                                    c1146j2.metadataProvider.a(cameraConfigurationA.getEnableLocation());
                                }
                                Log.i("CameraSession", "configure { ... }: Completed CameraSession Configuration! (State: " + c1146j2.p().getState() + ")");
                            } catch (Throwable th4) {
                                th = th4;
                                c1146j2 = c1146j;
                                aVar2 = aVar;
                                difference = differenceB;
                                Log.e("CameraSession", "Failed to configure CameraSession! Error: " + th.getMessage() + ", Config-Diff: " + difference, th);
                                c1146j2.callback.onError(th);
                            }
                            aVar = aVar2;
                        }
                        p262qc.E e11 = p262qc.E.f45250a;
                        aVar.c(null);
                        return p262qc.E.f45250a;
                    } catch (CameraConfiguration.C0141a unused) {
                        p262qc.E e12 = p262qc.E.f45250a;
                        aVar.c(null);
                        return e12;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    aVar.c(null);
                    throw th;
                }
            }
            function1 = (Function1) eVar.f9964u;
            c1146j = (C1146j) eVar.f9963q;
            try {
                p262qc.p.b(objA);
            } catch (Throwable th6) {
                th = th6;
                Log.e("CameraSession", "Failed to get CameraProvider! Error: " + th.getMessage(), th);
                c1146j.callback.onError(th);
                return p262qc.E.f45250a;
            }
        }
        hVar = (T.h) objA;
        ie.a aVar3 = c1146j.mutex;
        eVar.f9963q = c1146j;
        eVar.f9964u = function1;
        eVar.f9965v = hVar;
        eVar.f9966w = aVar3;
        eVar.f9969z = 2;
        if (aVar3.b(null, eVar) == objE) {
            return objE;
        }
        function2 = function1;
        aVar = aVar3;
        CameraConfiguration.Companion companion2 = CameraConfiguration.INSTANCE;
        cameraConfigurationA = companion2.a(c1146j.configuration);
        function2.invoke(cameraConfigurationA);
        differenceB = companion2.b(c1146j.configuration, cameraConfigurationA);
        c1146j.configuration = cameraConfigurationA;
        if (!differenceB.b()) {
            Log.i("CameraSession", "Nothing changed, aborting configure { ... }");
        } else if (c1146j.isDestroyed) {
            Log.i("CameraSession", "CameraSession is already destroyed. Skipping configure { ... }");
        } else {
            Log.i("CameraSession", "configure { ... }: Updating CameraSession Configuration... " + differenceB);
            if (differenceB.getOutputsChanged()) {
                r.l(c1146j, cameraConfigurationA);
                c1146j.T();
            }
            if (differenceB.getDeviceChanged()) {
                eVar.f9963q = c1146j;
                eVar.f9964u = aVar;
                eVar.f9965v = cameraConfigurationA;
                eVar.f9966w = differenceB;
                eVar.f9969z = 3;
                if (r.i(c1146j, hVar, cameraConfigurationA, eVar) == objE) {
                    return objE;
                }
                c1146j2 = c1146j;
                cameraConfiguration = cameraConfigurationA;
                aVar2 = aVar;
                difference = differenceB;
                cameraConfigurationA = cameraConfiguration;
            } else {
                c1146j2 = c1146j;
                aVar2 = aVar;
                difference = differenceB;
            }
            if (difference.getSidePropsChanged()) {
                r.s(c1146j2, cameraConfigurationA);
            }
            if (difference.getIsActiveChanged()) {
                r.k(c1146j2, cameraConfigurationA);
            }
            if (difference.getOrientationChanged()) {
                c1146j2.orientationManager.j(cameraConfigurationA.getOutputOrientation());
            }
            if (difference.getLocationChanged()) {
                c1146j2.metadataProvider.a(cameraConfigurationA.getEnableLocation());
            }
            Log.i("CameraSession", "configure { ... }: Completed CameraSession Configuration! (State: " + c1146j2.p().getState() + ")");
            aVar = aVar2;
        }
        p262qc.E e13 = p262qc.E.f45250a;
        aVar.c(null);
        return p262qc.E.f45250a;
    }

    public final void S1(U.x0<U.U> x0Var) {
        this.videoOutput = x0Var;
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final C1445o getLifecycleRegistry() {
        return this.lifecycleRegistry;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final d0 getMetadataProvider() {
        return this.metadataProvider;
    }

    public final X9.i Y0() {
        return this.orientationManager.g();
    }

    @Override // V9.j0.a
    public void b(X9.i outputOrientation) {
        kotlin.jvm.internal.l.g(outputOrientation, "outputOrientation");
        Log.i("CameraSession", "Output orientation changed! " + outputOrientation);
        T();
        this.callback.b(outputOrientation);
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final AudioManager getAudioManager() {
        return this.audioManager;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final p354x.X getPhotoOutput() {
        return this.photoOutput;
    }

    @Override // V9.j0.a
    public void c(X9.i previewOrientation) {
        kotlin.jvm.internal.l.g(previewOrientation, "previewOrientation");
        Log.i("CameraSession", "Preview orientation changed! " + previewOrientation);
        T();
        this.callback.c(previewOrientation);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Log.i("CameraSession", "Closing CameraSession...");
        this.isDestroyed = true;
        this.orientationManager.k();
        if (UiThreadUtil.isOnUiThread()) {
            getLifecycleRegistry().m(AbstractC1440j.b.DESTROYED);
        } else {
            UiThreadUtil.runOnUiThread(new d());
        }
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final p354x.r0 getPreviewOutput() {
        return this.previewOutput;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final b getCallback() {
        return this.callback;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final InterfaceC3239i getCamera() {
        return this.camera;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final androidx.camera.core.f getCodeScannerOutput() {
        return this.codeScannerOutput;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final CameraConfiguration getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: n1, reason: from getter */
    public final U.U getRecorderOutput() {
        return this.recorderOutput;
    }

    @Override // androidx.p018lifecycle.InterfaceC1444n
    public AbstractC1440j p() {
        return this.lifecycleRegistry;
    }

    /* JADX INFO: renamed from: t1, reason: from getter */
    public final C1111h0 getRecording() {
        return this.recording;
    }

    public final U.x0<U.U> u1() {
        return this.videoOutput;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: w1, reason: from getter */
    public final boolean getIsRecordingCanceled() {
        return this.isRecordingCanceled;
    }
}
