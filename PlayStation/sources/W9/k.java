package W9;

import android.util.Size;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: ResolutionSelector+forSize.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroid/util/Size;", "left", "right", "", "i", "(Landroid/util/Size;Landroid/util/Size;)I", "", "d", "(Landroid/util/Size;Landroid/util/Size;)F", "LO/c$a;", "size", "e", "(LO/c$a;Landroid/util/Size;)LO/c$a;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {
    private static final float d(Size size, Size size2) {
        return Math.abs(l.a(size) - l.a(size2));
    }

    public static final O.c.a e(O.c.a aVar, final Size size) {
        kotlin.jvm.internal.l.g(aVar, "<this>");
        kotlin.jvm.internal.l.g(size, "size");
        O.c.a aVarE = aVar.e(new O.b() { // from class: W9.h
            @Override // O.b
            public final List a(List list, int i10) {
                return k.f(size, list, i10);
            }
        });
        kotlin.jvm.internal.l.f(aVarE, "setResolutionFilter(...)");
        return aVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(final Size size, List supportedSizes, int i10) {
        kotlin.jvm.internal.l.g(supportedSizes, "supportedSizes");
        return C3181o.J0(supportedSizes, p322uc.a.b(new Function1() { // from class: W9.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k.g(size, (Size) obj);
            }
        }, new Function1() { // from class: W9.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k.h(size, (Size) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable g(Size size, Size size2) {
        kotlin.jvm.internal.l.d(size2);
        return Float.valueOf(d(size2, size));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable h(Size size, Size size2) {
        kotlin.jvm.internal.l.d(size2);
        return Integer.valueOf(i(size2, size));
    }

    private static final int i(Size size, Size size2) {
        return Math.abs((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
    }
}
