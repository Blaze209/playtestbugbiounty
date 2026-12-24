package p060d8;

import G9.C0722c;
import G9.C0726g;
import G9.n;
import M7.C0856f;
import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;
import p213n8.AbstractC3022l;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class M {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AbstractC2116i f31028i = AbstractC2116i.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f31031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f31032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC3022l f31033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC3022l f31034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f31035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f31036h;

    public M(Context context, final n nVar, F f10, String str) {
        new HashMap();
        new HashMap();
        this.f31029a = context.getPackageName();
        this.f31030b = C0722c.a(context);
        this.f31032d = nVar;
        this.f31031c = f10;
        X.a();
        this.f31035g = str;
        this.f31033e = C0726g.a().b(new Callable() { // from class: d8.K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f31026a.a();
            }
        });
        C0726g c0726gA = C0726g.a();
        Objects.requireNonNull(nVar);
        this.f31034f = c0726gA.b(new Callable() { // from class: d8.L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        AbstractC2116i abstractC2116i = f31028i;
        this.f31036h = abstractC2116i.containsKey(str) ? DynamiteModule.b(context, (String) abstractC2116i.get(str)) : -1;
    }

    final /* synthetic */ String a() {
        return C0856f.a().b(this.f31035g);
    }
}
