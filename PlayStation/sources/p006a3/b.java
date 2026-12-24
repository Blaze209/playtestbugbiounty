package p006a3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.D;
import p133i3.Options;
import p133i3.h;
import p148j3.c;
import p208n3.Transformation;
import p238p3.C3056b;
import p238p3.F;
import p238p3.g;
import p238p3.s;
import p277rc.C3175i;

/* JADX INFO: compiled from: EngineInterceptor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a:\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"La3/a$b;", "result", "Li3/f;", "request", "Li3/n;", "options", "LV2/j;", "eventListener", "Lp3/s;", "logger", "b", "(La3/a$b;Li3/f;Li3/n;LV2/j;Lp3/s;Lwc/d;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "Ln3/a;", "transformations", "Landroid/graphics/Bitmap;", "a", "(Landroid/graphics/drawable/Drawable;Li3/n;Ljava/util/List;Lp3/s;)Landroid/graphics/Bitmap;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @f(c = "coil3.intercept.EngineInterceptorKt", f = "EngineInterceptor.kt", l = {52}, m = "transform")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        /* synthetic */ Object f13322A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        int f13323B;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f13324q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f13325u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f13326v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f13327w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f13328x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f13329y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f13330z;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f13322A = obj;
            this.f13323B |= Integer.MIN_VALUE;
            return b.b(null, null, null, null, null, this);
        }
    }

    private static final Bitmap a(Drawable drawable, Options options, List<? extends Transformation> list, s sVar) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Bitmap.Config configC = C3056b.c(bitmap);
            if (C3175i.y(F.f(), configC)) {
                return bitmap;
            }
            if (sVar != null) {
                s.a aVar = s.a.Info;
                if (sVar.a().compareTo(aVar) <= 0) {
                    sVar.b("EngineInterceptor", aVar, "Converting bitmap with config " + configC + " to apply transformations: " + list + '.', null);
                }
            }
        } else if (sVar != null) {
            s.a aVar2 = s.a.Info;
            if (sVar.a().compareTo(aVar2) <= 0) {
                sVar.b("EngineInterceptor", aVar2, "Converting drawable of type " + D.b(drawable.getClass()).q() + " to apply transformations: " + list + '.', null);
            }
        }
        return g.f42393a.a(drawable, h.h(options), options.getSize(), options.getScale(), options.getPrecision() == c.INEXACT);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00f3 -> B:32:0x00f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(p006a3.a.ExecuteResult r18, p133i3.ImageRequest r19, p133i3.Options r20, V2.j r21, p238p3.s r22, p352wc.d<? super p006a3.a.ExecuteResult> r23) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p006a3.b.b(a3.a$b, i3.f, i3.n, V2.j, p3.s, wc.d):java.lang.Object");
    }
}
