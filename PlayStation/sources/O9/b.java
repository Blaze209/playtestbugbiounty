package O9;

import G9.C0728i;
import android.annotation.SuppressLint;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p108g8.C2371c0;
import p108g8.C2482l7;
import p108g8.C2539q9;
import p108g8.C2560s9;
import p108g8.EnumC2426g7;
import p108g8.EnumC2438h7;
import p108g8.EnumC2528p9;
import p108g8.I9;
import p108g8.InterfaceC2626y9;
import p108g8.J9;
import p108g8.M9;
import p108g8.T6;
import p108g8.U6;
import p108g8.V6;
import p108g8.W6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray f6621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseArray f6622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final AtomicReference f6623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    private static final Map f6624d;

    static {
        SparseArray sparseArray = new SparseArray();
        f6621a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        f6622b = sparseArray2;
        f6623c = new AtomicReference();
        sparseArray.put(-1, EnumC2426g7.FORMAT_UNKNOWN);
        sparseArray.put(1, EnumC2426g7.FORMAT_CODE_128);
        sparseArray.put(2, EnumC2426g7.FORMAT_CODE_39);
        sparseArray.put(4, EnumC2426g7.FORMAT_CODE_93);
        sparseArray.put(8, EnumC2426g7.FORMAT_CODABAR);
        sparseArray.put(16, EnumC2426g7.FORMAT_DATA_MATRIX);
        sparseArray.put(32, EnumC2426g7.FORMAT_EAN_13);
        sparseArray.put(64, EnumC2426g7.FORMAT_EAN_8);
        sparseArray.put(128, EnumC2426g7.FORMAT_ITF);
        sparseArray.put(256, EnumC2426g7.FORMAT_QR_CODE);
        sparseArray.put(512, EnumC2426g7.FORMAT_UPC_A);
        sparseArray.put(1024, EnumC2426g7.FORMAT_UPC_E);
        sparseArray.put(2048, EnumC2426g7.FORMAT_PDF417);
        sparseArray.put(4096, EnumC2426g7.FORMAT_AZTEC);
        sparseArray2.put(0, EnumC2438h7.TYPE_UNKNOWN);
        sparseArray2.put(1, EnumC2438h7.TYPE_CONTACT_INFO);
        sparseArray2.put(2, EnumC2438h7.TYPE_EMAIL);
        sparseArray2.put(3, EnumC2438h7.TYPE_ISBN);
        sparseArray2.put(4, EnumC2438h7.TYPE_PHONE);
        sparseArray2.put(5, EnumC2438h7.TYPE_PRODUCT);
        sparseArray2.put(6, EnumC2438h7.TYPE_SMS);
        sparseArray2.put(7, EnumC2438h7.TYPE_TEXT);
        sparseArray2.put(8, EnumC2438h7.TYPE_URL);
        sparseArray2.put(9, EnumC2438h7.TYPE_WIFI);
        sparseArray2.put(10, EnumC2438h7.TYPE_GEO);
        sparseArray2.put(11, EnumC2438h7.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, EnumC2438h7.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        f6624d = map;
        map.put(1, EnumC2528p9.CODE_128);
        map.put(2, EnumC2528p9.CODE_39);
        map.put(4, EnumC2528p9.CODE_93);
        map.put(8, EnumC2528p9.CODABAR);
        map.put(16, EnumC2528p9.DATA_MATRIX);
        map.put(32, EnumC2528p9.EAN_13);
        map.put(64, EnumC2528p9.EAN_8);
        map.put(128, EnumC2528p9.ITF);
        map.put(256, EnumC2528p9.QR_CODE);
        map.put(512, EnumC2528p9.UPC_A);
        map.put(1024, EnumC2528p9.UPC_E);
        map.put(2048, EnumC2528p9.PDF417);
        map.put(4096, EnumC2528p9.AZTEC);
    }

    public static EnumC2426g7 a(int i10) {
        EnumC2426g7 enumC2426g7 = (EnumC2426g7) f6621a.get(i10);
        return enumC2426g7 == null ? EnumC2426g7.FORMAT_UNKNOWN : enumC2426g7;
    }

    public static EnumC2438h7 b(int i10) {
        EnumC2438h7 enumC2438h7 = (EnumC2438h7) f6622b.get(i10);
        return enumC2438h7 == null ? EnumC2438h7.TYPE_UNKNOWN : enumC2438h7;
    }

    public static C2560s9 c(L9.b bVar) {
        int iA = bVar.a();
        C2371c0 c2371c0 = new C2371c0();
        if (iA == 0) {
            c2371c0.f(f6624d.values());
        } else {
            for (Map.Entry entry : f6624d.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & iA) != 0) {
                    c2371c0.e((EnumC2528p9) entry.getValue());
                }
            }
        }
        C2539q9 c2539q9 = new C2539q9();
        c2539q9.b(c2371c0.g());
        return c2539q9.c();
    }

    public static String d() {
        return true != f() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
    }

    static void e(J9 j10, final U6 u10) {
        j10.f(new I9() { // from class: O9.a
            @Override // p108g8.I9
            public final InterfaceC2626y9 zza() {
                W6 w10 = new W6();
                T6 t10 = b.f() ? T6.TYPE_THICK : T6.TYPE_THIN;
                U6 u11 = u10;
                w10.e(t10);
                C2482l7 c2482l7 = new C2482l7();
                c2482l7.b(u11);
                w10.h(c2482l7.c());
                return M9.d(w10);
            }
        }, V6.ON_DEVICE_BARCODE_LOAD);
    }

    static boolean f() {
        AtomicReference atomicReference = f6623c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean zB = n.b(C0728i.c().b());
        atomicReference.set(Boolean.valueOf(zB));
        return zB;
    }
}
