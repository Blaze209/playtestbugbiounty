package p021b1;

import S8.f;
import T8.AbstractC1093y;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1777d;
import p037c1.S;

/* JADX INFO: compiled from: CueGroup.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f21780c = new d(AbstractC1093y.z(), 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f21781d = S.L0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f21782e = S.L0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1093y<a> f21783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21784b;

    public d(List<a> list, long j10) {
        this.f21783a = AbstractC1093y.v(list);
        this.f21784b = j10;
    }

    private static AbstractC1093y<a> a(List<a> list) {
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).f21749d == null) {
                aVarS.a(list.get(i10));
            }
        }
        return aVarS.k();
    }

    public static d b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f21781d);
        return new d(parcelableArrayList == null ? AbstractC1093y.z() : C1777d.d(new b(), parcelableArrayList), bundle.getLong(f21782e));
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f21781d, C1777d.h(a(this.f21783a), new f() { // from class: b1.c
            @Override // S8.f
            public final Object apply(Object obj) {
                return ((a) obj).c();
            }
        }));
        bundle.putLong(f21782e, this.f21784b);
        return bundle;
    }
}
