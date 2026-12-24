package V2;

import X2.C1194c;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import kotlin.Metadata;
import p017ae.U;
import p133i3.ImageRequest;

/* JADX INFO: compiled from: RealImageLoader.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u00020\b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Li3/f;", "request", "Lae/U;", "Li3/i;", "job", "Li3/d;", "c", "(Li3/f;Lae/U;)Li3/d;", "LV2/h$a;", "LV2/v$a;", "options", "a", "(LV2/h$a;LV2/v$a;)LV2/h$a;", "", "b", "(LV2/v$a;)Z", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class z {
    public static final h.a a(h.a aVar, v.Options options) {
        aVar.k(new p039c3.a(), kotlin.jvm.internal.D.b(Uri.class));
        aVar.k(new p039c3.e(), kotlin.jvm.internal.D.b(Integer.class));
        aVar.j(new p023b3.a(), kotlin.jvm.internal.D.b(C.class));
        aVar.h(new Z2.a.C0170a(), kotlin.jvm.internal.D.b(C.class));
        aVar.h(new Z2.g.a(), kotlin.jvm.internal.D.b(C.class));
        aVar.h(new Z2.n.a(), kotlin.jvm.internal.D.b(C.class));
        aVar.h(new Z2.h.a(), kotlin.jvm.internal.D.b(Drawable.class));
        aVar.h(new Z2.b.a(), kotlin.jvm.internal.D.b(Bitmap.class));
        ie.h hVarB = ie.l.b(t.b(options), 0, 2, null);
        if (b(options)) {
            aVar.g(new X2.E.a(hVarB));
        }
        aVar.g(new C1194c.C0155c(hVarB, t.a(options)));
        return aVar;
    }

    private static final boolean b(v.Options options) {
        if (Build.VERSION.SDK_INT >= 29) {
            X2.o oVarA = t.a(options);
            if (kotlin.jvm.internal.l.c(oVarA, X2.o.f10645c) || kotlin.jvm.internal.l.c(oVarA, X2.o.f10646d)) {
                return true;
            }
        }
        return false;
    }

    public static final p133i3.d c(ImageRequest imageRequest, U<? extends p133i3.i> u10) {
        return imageRequest.getTarget() instanceof p193m3.b ? p133i3.v.a(((p193m3.b) imageRequest.getTarget()).b()).b(u10) : new p133i3.m(u10);
    }
}
