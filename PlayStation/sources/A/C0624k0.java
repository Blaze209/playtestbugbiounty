package A;

import app.notifee.core.event.NotificationEvent;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: renamed from: A.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRanges.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"LA/k0;", "", "<init>", "()V", "Lx/C;", "dynamicRangeToTest", "", "fullySpecifiedDynamicRanges", "", "c", "(Lx/C;Ljava/util/Set;)Z", "underSpecifiedDynamicRange", "fullySpecifiedDynamicRange", "d", "(Lx/C;Lx/C;)Z", "a", "b", "camera-core_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C0624k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0624k0 f271a = new C0624k0();

    private C0624k0() {
    }

    private final boolean a(p354x.C dynamicRangeToTest, p354x.C fullySpecifiedDynamicRange) {
        p340w0.f.j(fullySpecifiedDynamicRange.e(), "Fully specified range is not actually fully specified.");
        return dynamicRangeToTest.a() == 0 || dynamicRangeToTest.a() == fullySpecifiedDynamicRange.a();
    }

    private final boolean b(p354x.C dynamicRangeToTest, p354x.C fullySpecifiedDynamicRange) {
        p340w0.f.j(fullySpecifiedDynamicRange.e(), "Fully specified range is not actually fully specified.");
        int iB = dynamicRangeToTest.b();
        if (iB == 0) {
            return true;
        }
        int iB2 = fullySpecifiedDynamicRange.b();
        return (iB == 2 && iB2 != 1) || iB == iB2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0034 A[ORIG_RETURN, RETURN] */
    public static final boolean c(p354x.C dynamicRangeToTest, Set<p354x.C> fullySpecifiedDynamicRanges) {
        kotlin.jvm.internal.l.g(dynamicRangeToTest, "dynamicRangeToTest");
        kotlin.jvm.internal.l.g(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangeToTest.e()) {
            return fullySpecifiedDynamicRanges.contains(dynamicRangeToTest);
        }
        for (Object obj : fullySpecifiedDynamicRanges) {
            if (f271a.d(dynamicRangeToTest, (p354x.C) obj)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    private final boolean d(p354x.C underSpecifiedDynamicRange, p354x.C fullySpecifiedDynamicRange) {
        return a(underSpecifiedDynamicRange, fullySpecifiedDynamicRange) && b(underSpecifiedDynamicRange, fullySpecifiedDynamicRange);
    }
}
