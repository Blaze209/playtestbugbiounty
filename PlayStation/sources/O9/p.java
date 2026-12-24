package O9;

import M7.C0860j;
import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzal;
import java.util.ArrayList;
import java.util.List;
import p108g8.C2441i;
import p108g8.C2474l;
import p108g8.C2592v8;
import p108g8.J9;
import p108g8.U6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2441i f6665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final J9 f6666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.gms.internal.mlkit_vision_barcode.a f6667e;

    p(Context context, L9.b bVar, J9 j10) {
        C2441i c2441i = new C2441i();
        this.f6665c = c2441i;
        this.f6664b = context;
        c2441i.f35036q = bVar.a();
        this.f6666d = j10;
    }

    @Override // O9.l
    public final List a(P9.a aVar) throws C9.a {
        C2592v8[] c2592v8ArrG4;
        if (this.f6667e == null) {
            l();
        }
        com.google.android.gms.internal.mlkit_vision_barcode.a aVar2 = this.f6667e;
        if (aVar2 == null) {
            throw new C9.a("Error initializing the legacy barcode scanner.", 14);
        }
        com.google.android.gms.internal.mlkit_vision_barcode.a aVar3 = (com.google.android.gms.internal.mlkit_vision_barcode.a) C0860j.l(aVar2);
        C2474l c2474l = new C2474l(aVar.j(), aVar.f(), 0, 0L, Q9.b.a(aVar.i()));
        try {
            int iE = aVar.e();
            if (iE == -1) {
                c2592v8ArrG4 = aVar3.G4(ObjectWrapper.E4(aVar.b()), c2474l);
            } else if (iE == 17) {
                c2592v8ArrG4 = aVar3.F4(ObjectWrapper.E4(aVar.c()), c2474l);
            } else if (iE == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) C0860j.l(aVar.h());
                c2474l.f35073q = planeArr[0].getRowStride();
                c2592v8ArrG4 = aVar3.F4(ObjectWrapper.E4(planeArr[0].getBuffer()), c2474l);
            } else {
                if (iE != 842094169) {
                    throw new C9.a("Unsupported image format: " + aVar.e(), 3);
                }
                c2592v8ArrG4 = aVar3.F4(ObjectWrapper.E4(Q9.c.d().c(aVar, false)), c2474l);
            }
            ArrayList arrayList = new ArrayList();
            for (C2592v8 c2592v8 : c2592v8ArrG4) {
                arrayList.add(new M9.a(new o(c2592v8), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e10) {
            throw new C9.a("Failed to detect with legacy barcode detector", 13, e10);
        }
    }

    @Override // O9.l
    public final boolean l() throws C9.a {
        if (this.f6667e != null) {
            return false;
        }
        try {
            com.google.android.gms.internal.mlkit_vision_barcode.a aVarA3 = zzal.Z(DynamiteModule.d(this.f6664b, DynamiteModule.f26885b, "com.google.android.gms.vision.dynamite").c("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).A3(ObjectWrapper.E4(this.f6664b), this.f6665c);
            this.f6667e = aVarA3;
            if (aVarA3 == null && !this.f6663a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                G9.m.c(this.f6664b, "barcode");
                this.f6663a = true;
                b.e(this.f6666d, U6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C9.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.f6666d, U6.NO_ERROR);
            return false;
        } catch (RemoteException e10) {
            throw new C9.a("Failed to create legacy barcode detector.", 13, e10);
        } catch (DynamiteModule.a e11) {
            throw new C9.a("Failed to load deprecated vision dynamite module.", 13, e11);
        }
    }

    @Override // O9.l
    public final void zzb() {
        com.google.android.gms.internal.mlkit_vision_barcode.a aVar = this.f6667e;
        if (aVar != null) {
            try {
                aVar.E4();
            } catch (RemoteException e10) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e10);
            }
            this.f6667e = null;
        }
    }
}
