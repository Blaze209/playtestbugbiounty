package p054d2;

import T8.AbstractC1093y;
import java.util.List;
import p021b1.a;

/* JADX INFO: compiled from: CuesWithTiming.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1093y<a> f30776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30779d;

    public d(List<a> list, long j10, long j11) {
        this.f30776a = AbstractC1093y.v(list);
        this.f30777b = j10;
        this.f30778c = j11;
        long j12 = -9223372036854775807L;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            j12 = j10 + j11;
        }
        this.f30779d = j12;
    }
}
