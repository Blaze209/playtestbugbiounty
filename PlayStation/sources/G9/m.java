package G9;

import M7.C0860j;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import p060d8.AbstractC2113f;
import p060d8.AbstractC2116i;
import p060d8.C2115h;
import p213n8.C3025o;
import p213n8.InterfaceC3017g;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final AbstractC2116i f3373A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final AbstractC2116i f3374B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.c[] f3375a = new com.google.android.gms.common.c[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3391q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3392r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3393s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3394t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3395u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3396v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3397w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3398x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3399y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.android.gms.common.c f3400z;

    static {
        com.google.android.gms.common.c cVar = new com.google.android.gms.common.c("vision.barcode", 1L);
        f3376b = cVar;
        com.google.android.gms.common.c cVar2 = new com.google.android.gms.common.c("vision.custom.ica", 1L);
        f3377c = cVar2;
        com.google.android.gms.common.c cVar3 = new com.google.android.gms.common.c("vision.face", 1L);
        f3378d = cVar3;
        com.google.android.gms.common.c cVar4 = new com.google.android.gms.common.c("vision.ica", 1L);
        f3379e = cVar4;
        com.google.android.gms.common.c cVar5 = new com.google.android.gms.common.c("vision.ocr", 1L);
        f3380f = cVar5;
        f3381g = new com.google.android.gms.common.c("mlkit.ocr.chinese", 1L);
        f3382h = new com.google.android.gms.common.c("mlkit.ocr.common", 1L);
        f3383i = new com.google.android.gms.common.c("mlkit.ocr.devanagari", 1L);
        f3384j = new com.google.android.gms.common.c("mlkit.ocr.japanese", 1L);
        f3385k = new com.google.android.gms.common.c("mlkit.ocr.korean", 1L);
        com.google.android.gms.common.c cVar6 = new com.google.android.gms.common.c("mlkit.langid", 1L);
        f3386l = cVar6;
        com.google.android.gms.common.c cVar7 = new com.google.android.gms.common.c("mlkit.nlclassifier", 1L);
        f3387m = cVar7;
        com.google.android.gms.common.c cVar8 = new com.google.android.gms.common.c("tflite_dynamite", 1L);
        f3388n = cVar8;
        com.google.android.gms.common.c cVar9 = new com.google.android.gms.common.c("mlkit.barcode.ui", 1L);
        f3389o = cVar9;
        com.google.android.gms.common.c cVar10 = new com.google.android.gms.common.c("mlkit.smartreply", 1L);
        f3390p = cVar10;
        f3391q = new com.google.android.gms.common.c("mlkit.image.caption", 1L);
        f3392r = new com.google.android.gms.common.c("mlkit.docscan.detect", 1L);
        f3393s = new com.google.android.gms.common.c("mlkit.docscan.crop", 1L);
        f3394t = new com.google.android.gms.common.c("mlkit.docscan.enhance", 1L);
        f3395u = new com.google.android.gms.common.c("mlkit.docscan.ui", 1L);
        f3396v = new com.google.android.gms.common.c("mlkit.docscan.stain", 1L);
        f3397w = new com.google.android.gms.common.c("mlkit.docscan.shadow", 1L);
        f3398x = new com.google.android.gms.common.c("mlkit.quality.aesthetic", 1L);
        f3399y = new com.google.android.gms.common.c("mlkit.quality.technical", 1L);
        f3400z = new com.google.android.gms.common.c("mlkit.segmentation.subject", 1L);
        C2115h c2115h = new C2115h();
        c2115h.a("barcode", cVar);
        c2115h.a("custom_ica", cVar2);
        c2115h.a("face", cVar3);
        c2115h.a("ica", cVar4);
        c2115h.a("ocr", cVar5);
        c2115h.a("langid", cVar6);
        c2115h.a("nlclassifier", cVar7);
        c2115h.a("tflite_dynamite", cVar8);
        c2115h.a("barcode_ui", cVar9);
        c2115h.a("smart_reply", cVar10);
        f3373A = c2115h.b();
        C2115h c2115h2 = new C2115h();
        c2115h2.a("com.google.android.gms.vision.barcode", cVar);
        c2115h2.a("com.google.android.gms.vision.custom.ica", cVar2);
        c2115h2.a("com.google.android.gms.vision.face", cVar3);
        c2115h2.a("com.google.android.gms.vision.ica", cVar4);
        c2115h2.a("com.google.android.gms.vision.ocr", cVar5);
        c2115h2.a("com.google.android.gms.mlkit.langid", cVar6);
        c2115h2.a("com.google.android.gms.mlkit.nlclassifier", cVar7);
        c2115h2.a("com.google.android.gms.tflite_dynamite", cVar8);
        c2115h2.a("com.google.android.gms.mlkit_smartreply", cVar10);
        f3374B = c2115h2.b();
    }

    @Deprecated
    public static boolean a(Context context, List<String> list) throws Throwable {
        if (com.google.android.gms.common.e.f().a(context) >= 221500000) {
            return b(context, f(f3374B, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.d(context, DynamiteModule.f26885b, it.next());
            }
            return true;
        } catch (DynamiteModule.a unused) {
            return false;
        }
    }

    public static boolean b(Context context, final com.google.android.gms.common.c[] cVarArr) {
        try {
            return ((P7.b) C3025o.a(P7.c.a(context).b(new L7.h() { // from class: G9.D
                @Override // L7.h
                public final com.google.android.gms.common.c[] c() {
                    com.google.android.gms.common.c[] cVarArr2 = m.f3375a;
                    return cVarArr;
                }
            }).e(new InterfaceC3017g() { // from class: G9.E
                @Override // p213n8.InterfaceC3017g
                public final void onFailure(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).i();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e10);
            return false;
        }
    }

    @Deprecated
    public static void c(Context context, String str) {
        d(context, AbstractC2113f.p(str));
    }

    @Deprecated
    public static void d(Context context, List<String> list) {
        if (com.google.android.gms.common.e.f().a(context) >= 221500000) {
            e(context, f(f3373A, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void e(Context context, final com.google.android.gms.common.c[] cVarArr) {
        P7.c.a(context).f(P7.f.d().a(new L7.h() { // from class: G9.B
            @Override // L7.h
            public final com.google.android.gms.common.c[] c() {
                com.google.android.gms.common.c[] cVarArr2 = m.f3375a;
                return cVarArr;
            }
        }).b()).e(new InterfaceC3017g() { // from class: G9.C
            @Override // p213n8.InterfaceC3017g
            public final void onFailure(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static com.google.android.gms.common.c[] f(Map map, List list) {
        com.google.android.gms.common.c[] cVarArr = new com.google.android.gms.common.c[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            cVarArr[i10] = (com.google.android.gms.common.c) C0860j.l((com.google.android.gms.common.c) map.get(list.get(i10)));
        }
        return cVarArr;
    }
}
