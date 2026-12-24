package p079eb;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: InsufficientRuntimePermissionException.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final HashSet<String> f32046q;

    public f(Set<String> set) {
        HashSet<String> hashSet = new HashSet<>();
        this.f32046q = hashSet;
        if (set != null) {
            hashSet.addAll(set);
        }
    }

    public String[] a() {
        return (String[]) this.f32046q.toArray(new String[0]);
    }
}
