package Ub;

import kotlin.Metadata;

/* JADX INFO: compiled from: SheetUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"LUb/i;", "", "<init>", "()V", "", "state", "", "b", "(I)Z", "index", "detentCount", "c", "(II)I", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f9566a = new i();

    private i() {
    }

    public final int a(int state, int detentCount) {
        if (detentCount != 1) {
            if (detentCount == 2) {
                if (state != 3) {
                    if (state == 4) {
                        return 0;
                    }
                    if (state != 5) {
                        throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
                    }
                }
                return 1;
            }
            if (detentCount != 3) {
                throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
            }
            if (state == 3) {
                return 2;
            }
            if (state == 4) {
                return 0;
            }
            if (state != 5) {
                if (state != 6) {
                    throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
                }
                return 1;
            }
        } else {
            if (state == 3) {
                return 0;
            }
            if (state != 5) {
                throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
            }
        }
        return -1;
    }

    public final boolean b(int state) {
        return state == 3 || state == 4 || state == 5 || state == 6;
    }

    public final int c(int index, int detentCount) {
        if (detentCount != 1) {
            if (detentCount == 2) {
                if (index == -1) {
                    return 5;
                }
                if (index != 0) {
                    if (index != 1) {
                        throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
                    }
                }
                return 4;
            }
            if (detentCount != 3) {
                throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
            }
            if (index == -1) {
                return 5;
            }
            if (index != 0) {
                if (index == 1) {
                    return 6;
                }
                if (index != 2) {
                    throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
                }
            }
            return 4;
        }
        if (index == -1) {
            return 5;
        }
        if (index != 0) {
            throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
        }
        return 3;
    }
}
