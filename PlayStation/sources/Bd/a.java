package Bd;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DeprecationInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Comparable<a> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(a other) {
        l.g(other, "other");
        int iCompareTo = d().compareTo(other.d());
        if (iCompareTo == 0 && !e() && other.e()) {
            return 1;
        }
        return iCompareTo;
    }

    public abstract b d();

    public abstract boolean e();
}
