package Z2;

import V2.C;
import V2.D;
import V2.r;
import X2.EnumC1197f;
import X2.t;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import kotlin.Metadata;
import p133i3.Options;
import p238p3.C3058d;
import p238p3.F;
import p238p3.u;
import p262qc.C3142e;
import p277rc.C3181o;
import ze.w;

/* JADX INFO: compiled from: ResourceUriFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"LZ2/n;", "LZ2/j;", "LV2/C;", "data", "Li3/n;", "options", "<init>", "(LV2/C;Li3/n;)V", "", "b", "(LV2/C;)Ljava/lang/Void;", "LZ2/i;", "a", "(Lwc/d;)Ljava/lang/Object;", "LV2/C;", "Li3/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: ResourceUriFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LZ2/n$a;", "LZ2/j$a;", "LV2/C;", "<init>", "()V", "data", "", "c", "(LV2/C;)Z", "Li3/n;", "options", "LV2/r;", "imageLoader", "LZ2/j;", "b", "(LV2/C;Li3/n;LV2/r;)LZ2/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<C> {
        private final boolean c(C data) {
            return kotlin.jvm.internal.l.c(data.getScheme(), "android.resource");
        }

        @Override // Z2.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C data, Options options, r imageLoader) {
            if (c(data)) {
                return new n(data, options);
            }
            return null;
        }
    }

    public n(C c10, Options options) {
        this.data = c10;
        this.options = options;
    }

    private final Void b(C data) {
        throw new IllegalStateException("Invalid android.resource URI: " + data);
    }

    @Override // Z2.j
    public Object a(p352wc.d<? super i> dVar) {
        Integer numJ;
        String authority = this.data.getAuthority();
        if (authority != null) {
            if (Zd.l.b0(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) C3181o.t0(D.f(this.data));
                if (str == null || (numJ = Zd.l.j(str)) == null) {
                    b(this.data);
                    throw new C3142e();
                }
                int iIntValue = numJ.intValue();
                Context context = this.options.getContext();
                Resources resources = kotlin.jvm.internal.l.c(authority, context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                String strB = u.f42417a.b(typedValue.string.toString());
                if (!kotlin.jvm.internal.l.c(strB, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new SourceFetchResult(t.a(w.d(w.l(resources.openRawResource(iIntValue, typedValue2))), this.options.getFileSystem(), new X2.u(authority, iIntValue, typedValue2.density)), strB, EnumC1197f.DISK);
                }
                Drawable drawableC = kotlin.jvm.internal.l.c(authority, context.getPackageName()) ? C3058d.c(context, iIntValue) : C3058d.f(context, resources, iIntValue);
                boolean zJ = F.j(drawableC);
                if (zJ) {
                    drawableC = new BitmapDrawable(context.getResources(), p238p3.g.f42393a.a(drawableC, p133i3.h.h(this.options), this.options.getSize(), this.options.getScale(), this.options.getPrecision() == p148j3.c.INEXACT));
                }
                return new ImageFetchResult(V2.u.c(drawableC), zJ, EnumC1197f.DISK);
            }
        }
        b(this.data);
        throw new C3142e();
    }
}
