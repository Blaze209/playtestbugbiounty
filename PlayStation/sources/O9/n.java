package O9;

import M7.C0860j;
import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p108g8.AbstractC2407f0;
import p108g8.Ea;
import p108g8.J9;
import p108g8.U6;
import p108g8.oa;
import p108g8.qa;
import p108g8.ya;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class n implements l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AbstractC2407f0 f6654h = AbstractC2407f0.q("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f6658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final L9.b f6659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final J9 f6660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.gms.internal.mlkit_vision_barcode.c f6661g;

    n(Context context, L9.b bVar, J9 j10) {
        this.f6658d = context;
        this.f6659e = bVar;
        this.f6660f = j10;
    }

    static boolean b(Context context) {
        return DynamiteModule.a(context, "com.google.mlkit.dynamite.barcode") > 0;
    }

    @Override // O9.l
    public final List a(P9.a aVar) throws C9.a {
        if (this.f6661g == null) {
            l();
        }
        com.google.android.gms.internal.mlkit_vision_barcode.c cVar = (com.google.android.gms.internal.mlkit_vision_barcode.c) C0860j.l(this.f6661g);
        if (!this.f6655a) {
            try {
                cVar.e0();
                this.f6655a = true;
            } catch (RemoteException e10) {
                throw new C9.a("Failed to init barcode scanner.", 13, e10);
            }
        }
        int iJ = aVar.j();
        if (aVar.e() == 35) {
            iJ = ((Image.Plane[]) C0860j.l(aVar.h()))[0].getRowStride();
        }
        try {
            List listE4 = cVar.E4(Q9.d.b().a(aVar), new Ea(aVar.e(), iJ, aVar.f(), Q9.b.a(aVar.i()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listE4.iterator();
            while (it.hasNext()) {
                arrayList.add(new M9.a(new m((oa) it.next()), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new C9.a("Failed to run barcode scanner.", 13, e11);
        }
    }

    final com.google.android.gms.internal.mlkit_vision_barcode.c c(DynamiteModule.b bVar, String str, String str2) {
        boolean z10;
        ya yaVarZ = zzyn.Z(DynamiteModule.d(this.f6658d, bVar, str).c(str2));
        L9.b bVar2 = this.f6659e;
        IObjectWrapper iObjectWrapperE4 = ObjectWrapper.E4(this.f6658d);
        int iA = bVar2.a();
        if (bVar2.d()) {
            z10 = true;
        } else {
            this.f6659e.b();
            z10 = false;
        }
        return yaVarZ.l1(iObjectWrapperE4, new qa(iA, z10));
    }

    @Override // O9.l
    public final boolean l() throws C9.a {
        if (this.f6661g != null) {
            return this.f6656b;
        }
        if (b(this.f6658d)) {
            this.f6656b = true;
            try {
                this.f6661g = c(DynamiteModule.f26886c, "com.google.mlkit.dynamite.barcode", "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e10) {
                throw new C9.a("Failed to create thick barcode scanner.", 13, e10);
            } catch (DynamiteModule.a e11) {
                throw new C9.a("Failed to load the bundled barcode module.", 13, e11);
            }
        } else {
            this.f6656b = false;
            if (!G9.m.a(this.f6658d, f6654h)) {
                if (!this.f6657c) {
                    G9.m.d(this.f6658d, AbstractC2407f0.q("barcode", "tflite_dynamite"));
                    this.f6657c = true;
                }
                b.e(this.f6660f, U6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C9.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f6661g = c(DynamiteModule.f26885b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.a e12) {
                b.e(this.f6660f, U6.OPTIONAL_MODULE_INIT_ERROR);
                throw new C9.a("Failed to create thin barcode scanner.", 13, e12);
            }
        }
        b.e(this.f6660f, U6.NO_ERROR);
        return this.f6656b;
    }

    @Override // O9.l
    public final void zzb() {
        com.google.android.gms.internal.mlkit_vision_barcode.c cVar = this.f6661g;
        if (cVar != null) {
            try {
                cVar.F4();
            } catch (RemoteException e10) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e10);
            }
            this.f6661g = null;
            this.f6655a = false;
        }
    }
}
