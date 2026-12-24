package p206n1;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: AdaptationSet.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<j> f40506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<e> f40507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<e> f40508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<e> f40509f;

    public a(long j10, int i10, List<j> list, List<e> list2, List<e> list3, List<e> list4) {
        this.f40504a = j10;
        this.f40505b = i10;
        this.f40506c = Collections.unmodifiableList(list);
        this.f40507d = Collections.unmodifiableList(list2);
        this.f40508e = Collections.unmodifiableList(list3);
        this.f40509f = Collections.unmodifiableList(list4);
    }
}
