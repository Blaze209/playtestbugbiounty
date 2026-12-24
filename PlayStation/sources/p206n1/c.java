package p206n1;

import Z0.T;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p037c1.S;
import p311u1.a;

/* JADX INFO: compiled from: DashManifest.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements a<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f40516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f40517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f40518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f40519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f40520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f40521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f40522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f40523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f40524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f40525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<g> f40526m;

    public c(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, h hVar, o oVar, l lVar, Uri uri, List<g> list) {
        this.f40514a = j10;
        this.f40515b = j11;
        this.f40516c = j12;
        this.f40517d = z10;
        this.f40518e = j13;
        this.f40519f = j14;
        this.f40520g = j15;
        this.f40521h = j16;
        this.f40525l = hVar;
        this.f40522i = oVar;
        this.f40524k = uri;
        this.f40523j = lVar;
        this.f40526m = list == null ? Collections.emptyList() : list;
    }

    private static ArrayList<a> c(List<a> list, LinkedList<T> linkedList) {
        T tPoll = linkedList.poll();
        int i10 = tPoll.f11980q;
        ArrayList<a> arrayList = new ArrayList<>();
        do {
            int i11 = tPoll.f11981u;
            a aVar = list.get(i11);
            List<j> list2 = aVar.f40506c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(tPoll.f11982v));
                tPoll = linkedList.poll();
                if (tPoll.f11980q != i10) {
                    break;
                }
            } while (tPoll.f11981u == i11);
            arrayList.add(new a(aVar.f40504a, aVar.f40505b, arrayList2, aVar.f40507d, aVar.f40508e, aVar.f40509f));
        } while (tPoll.f11980q == i10);
        linkedList.addFirst(tPoll);
        return arrayList;
    }

    @Override // p311u1.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c a(List<T> list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new T(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= e()) {
                break;
            }
            if (((T) linkedList.peek()).f11980q != i10) {
                long jF = f(i10);
                if (jF != -9223372036854775807L) {
                    j10 += jF;
                }
            } else {
                g gVarD = d(i10);
                arrayList.add(new g(gVarD.f40549a, gVarD.f40550b - j10, c(gVarD.f40551c, linkedList), gVarD.f40552d));
            }
            i10++;
        }
        long j11 = this.f40515b;
        return new c(this.f40514a, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, this.f40516c, this.f40517d, this.f40518e, this.f40519f, this.f40520g, this.f40521h, this.f40525l, this.f40522i, this.f40523j, this.f40524k, arrayList);
    }

    public final g d(int i10) {
        return this.f40526m.get(i10);
    }

    public final int e() {
        return this.f40526m.size();
    }

    public final long f(int i10) {
        long j10;
        long j11;
        if (i10 == this.f40526m.size() - 1) {
            j10 = this.f40515b;
            if (j10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j11 = this.f40526m.get(i10).f40550b;
        } else {
            j10 = this.f40526m.get(i10 + 1).f40550b;
            j11 = this.f40526m.get(i10).f40550b;
        }
        return j10 - j11;
    }

    public final long g(int i10) {
        return S.c1(f(i10));
    }
}
