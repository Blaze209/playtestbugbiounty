package V9;

import W9.PhotoFileInfo;
import X9.TakePhotoOptions;
import android.location.Location;
import android.media.AudioManager;
import android.media.MediaActionSound;
import android.util.Log;
import android.util.Size;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import p017ae.C1321n;
import p354x.InterfaceC3239i;

/* JADX INFO: renamed from: V9.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSession+Photo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\"\u0018\u0010\n\u001a\u00020\u0007*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LV9/j;", "LX9/s;", "options", "LV9/k0;", "b", "(LV9/j;LX9/s;Lwc/d;)Ljava/lang/Object;", "Landroid/media/AudioManager;", "", "a", "(Landroid/media/AudioManager;)Z", "isSilent", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1156u {

    /* JADX INFO: renamed from: V9.u$a */
    /* JADX INFO: compiled from: CameraSession+Photo.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.core.CameraSession_PhotoKt", f = "CameraSession+Photo.kt", l = {48}, m = "takePhoto")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        boolean f10000A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        /* synthetic */ Object f10001B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        int f10002C;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10003q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10004u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f10005v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f10006w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f10007x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f10008y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f10009z;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f10001B = obj;
            this.f10002C |= Integer.MIN_VALUE;
            return C1156u.b(null, null, this);
        }
    }

    private static final boolean a(AudioManager audioManager) {
        return audioManager.getRingerMode() != 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public static final Object b(C1146j c1146j, TakePhotoOptions takePhotoOptions, p352wc.d<? super Photo> dVar) {
        a aVar;
        boolean z10;
        p354x.X x10;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f10002C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f10002C = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f10001B;
        Object objE = p367xc.b.e();
        int i11 = aVar.f10002C;
        if (i11 == 0) {
            p262qc.p.b(obj);
            InterfaceC3239i camera = c1146j.getCamera();
            if (camera == null) {
                throw new C1143g();
            }
            CameraConfiguration configuration = c1146j.getConfiguration();
            if (configuration == null) {
                throw new C1143g();
            }
            CameraConfiguration.g<CameraConfiguration.Photo> gVarM = configuration.m();
            CameraConfiguration.g.b bVar = gVarM instanceof CameraConfiguration.g.b ? (CameraConfiguration.g.b) gVarM : null;
            if (bVar == null) {
                throw new l0();
            }
            p354x.X photoOutput = c1146j.getPhotoOutput();
            if (photoOutput == null) {
                throw new l0();
            }
            if (takePhotoOptions.getFlash() != X9.f.OFF && !camera.d().r()) {
                throw new K();
            }
            photoOutput.G0(takePhotoOptions.getFlash().e());
            ?? r10 = (!takePhotoOptions.getEnableShutterSound() || a(c1146j.getAudioManager())) ? 0 : 1;
            boolean isMirrored = ((CameraConfiguration.Photo) bVar.a()).getIsMirrored();
            File file = takePhotoOptions.getFile().getFile();
            kotlin.jvm.internal.l.f(file, "<get-file>(...)");
            d0 metadataProvider = c1146j.getMetadataProvider();
            C1146j.b callback = c1146j.getCallback();
            ExecutorService executorServiceB = C1145i.INSTANCE.b();
            aVar.f10003q = photoOutput;
            aVar.f10004u = photoOutput;
            aVar.f10005v = file;
            aVar.f10006w = metadataProvider;
            aVar.f10007x = callback;
            aVar.f10008y = executorServiceB;
            aVar.f10009z = r10;
            aVar.f10000A = isMirrored;
            aVar.f10002C = 1;
            C1321n c1321n = new C1321n(p367xc.b.c(aVar), 1);
            c1321n.F();
            MediaActionSound mediaActionSound = r10 != 0 ? new MediaActionSound() : null;
            if (mediaActionSound != null) {
                mediaActionSound.load(0);
            }
            x.X.g.a aVar2 = new x.X.g.a(file);
            x.X.d dVar2 = new x.X.d();
            Location location = metadataProvider.getLocation();
            a aVar3 = aVar;
            if (location != null) {
                Log.i("ImageCapture", "Setting Photo Location to " + location.getLatitude() + ", " + location.getLongitude() + "...");
                dVar2.d(metadataProvider.getLocation());
            }
            dVar2.e(isMirrored);
            aVar2.b(dVar2);
            x.X.g gVarA = aVar2.a();
            kotlin.jvm.internal.l.f(gVarA, "build(...)");
            photoOutput.C0(gVarA, executorServiceB, new W9.e(r10, mediaActionSound, callback, c1321n, file, gVarA));
            Object objZ = c1321n.z();
            if (objZ == p367xc.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(aVar3);
            }
            if (objZ == objE) {
                return objE;
            }
            z10 = isMirrored;
            obj = objZ;
            x10 = photoOutput;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z11 = aVar.f10000A;
            x10 = (p354x.X) aVar.f10003q;
            p262qc.p.b(obj);
            z10 = z11;
        }
        PhotoFileInfo photoFileInfo = (PhotoFileInfo) obj;
        Y9.g.Companion companion = Y9.g.INSTANCE;
        String path = photoFileInfo.getUri().getPath();
        kotlin.jvm.internal.l.f(path, "getPath(...)");
        Size sizeB = companion.b(path);
        X9.i iVarB = X9.i.INSTANCE.b(x10.t0());
        String path2 = photoFileInfo.getUri().getPath();
        kotlin.jvm.internal.l.f(path2, "getPath(...)");
        return new Photo(path2, sizeB.getWidth(), sizeB.getHeight(), iVarB, z10);
    }
}
