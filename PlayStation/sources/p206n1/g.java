package p206n1;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Period.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<a> f40551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<f> f40552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f40553e;

    public g(String str, long j10, List<a> list, List<f> list2) {
        this(str, j10, list, list2, null);
    }

    public int a(int i10) {
        int size = this.f40551c.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f40551c.get(i11).f40505b == i10) {
                return i11;
            }
        }
        return -1;
    }

    public g(String str, long j10, List<a> list, List<f> list2, e eVar) {
        this.f40549a = str;
        this.f40550b = j10;
        this.f40551c = Collections.unmodifiableList(list);
        this.f40552d = Collections.unmodifiableList(list2);
        this.f40553e = eVar;
    }
}
