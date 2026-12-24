package X2;

import kotlin.Metadata;

/* JADX INFO: compiled from: ExifUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"LX2/j;", "", "b", "(LX2/j;)Z", "isSwapped", "a", "isRotated", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q {
    public static final boolean a(C1201j c1201j) {
        return c1201j.getRotationDegrees() > 0;
    }

    public static final boolean b(C1201j c1201j) {
        return c1201j.getRotationDegrees() == 90 || c1201j.getRotationDegrees() == 270;
    }
}
