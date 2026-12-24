package Fd;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p277rc.C3181o;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final Set<p323ud.f> a(Iterable<? extends k> iterable) {
        kotlin.jvm.internal.l.g(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator<? extends k> it = iterable.iterator();
        while (it.hasNext()) {
            Set<p323ud.f> setF = it.next().f();
            if (setF == null) {
                return null;
            }
            C3181o.C(hashSet, setF);
        }
        return hashSet;
    }
}
