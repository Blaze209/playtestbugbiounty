package p277rc;

import app.notifee.core.event.BlockStateEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.C;
import p262qc.v;
import p262qc.x;
import p262qc.z;
import p307tc.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: rc.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Arrays.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a5\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "", "other", "", "c", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/ArraysKt")
public class C3177k extends C3176j {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> boolean c(T[] tArr, T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (tArr == 0 || tArr2 == 0 || tArr.length != tArr2.length) {
            return false;
        }
        int length = tArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Object[] objArr = tArr[i10];
            Object[] objArr2 = tArr2[i10];
            if (objArr != objArr2) {
                if (objArr == 0 || objArr2 == 0) {
                    return false;
                }
                if ((objArr instanceof Object[]) && (objArr2 instanceof Object[])) {
                    if (!C3175i.c(objArr, objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof byte[]) && (objArr2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) objArr, (byte[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof short[]) && (objArr2 instanceof short[])) {
                    if (!Arrays.equals((short[]) objArr, (short[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof int[]) && (objArr2 instanceof int[])) {
                    if (!Arrays.equals((int[]) objArr, (int[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof long[]) && (objArr2 instanceof long[])) {
                    if (!Arrays.equals((long[]) objArr, (long[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof float[]) && (objArr2 instanceof float[])) {
                    if (!Arrays.equals((float[]) objArr, (float[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof double[]) && (objArr2 instanceof double[])) {
                    if (!Arrays.equals((double[]) objArr, (double[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof char[]) && (objArr2 instanceof char[])) {
                    if (!Arrays.equals((char[]) objArr, (char[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof boolean[]) && (objArr2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) objArr, (boolean[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof v) && (objArr2 instanceof v)) {
                    if (!a.c(((v) objArr).getStorage(), ((v) objArr2).getStorage())) {
                        return false;
                    }
                } else if ((objArr instanceof C) && (objArr2 instanceof C)) {
                    if (!a.a(((C) objArr).getStorage(), ((C) objArr2).getStorage())) {
                        return false;
                    }
                } else if ((objArr instanceof x) && (objArr2 instanceof x)) {
                    if (!a.b(((x) objArr).getStorage(), ((x) objArr2).getStorage())) {
                        return false;
                    }
                } else if ((objArr instanceof z) && (objArr2 instanceof z)) {
                    if (!a.d(((z) objArr).getStorage(), ((z) objArr2).getStorage())) {
                        return false;
                    }
                } else if (!l.c(objArr, objArr2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
