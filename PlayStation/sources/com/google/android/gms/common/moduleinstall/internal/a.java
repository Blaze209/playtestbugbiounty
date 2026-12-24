package com.google.android.gms.common.moduleinstall.internal;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends N7.a {
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Comparator f26837x = new Comparator() { // from class: com.google.android.gms.common.moduleinstall.internal.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            com.google.android.gms.common.c cVar = (com.google.android.gms.common.c) obj;
            com.google.android.gms.common.c cVar2 = (com.google.android.gms.common.c) obj2;
            Parcelable.Creator<a> creator = a.CREATOR;
            return !cVar.i().equals(cVar2.i()) ? cVar.i().compareTo(cVar2.i()) : (cVar.p() > cVar2.p() ? 1 : (cVar.p() == cVar2.p() ? 0 : -1));
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f26838q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f26839u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f26840v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f26841w;

    public a(List list, boolean z10, String str, String str2) {
        C0860j.l(list);
        this.f26838q = list;
        this.f26839u = z10;
        this.f26840v = str;
        this.f26841w = str2;
    }

    public static a i(P7.f fVar) {
        return r(fVar.a(), true);
    }

    static a r(List list, boolean z10) {
        TreeSet treeSet = new TreeSet(f26837x);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((L7.h) it.next()).c());
        }
        return new a(new ArrayList(treeSet), z10, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f26839u == aVar.f26839u && C0858h.b(this.f26838q, aVar.f26838q) && C0858h.b(this.f26840v, aVar.f26840v) && C0858h.b(this.f26841w, aVar.f26841w);
    }

    public final int hashCode() {
        return C0858h.c(Boolean.valueOf(this.f26839u), this.f26838q, this.f26840v, this.f26841w);
    }

    public List<com.google.android.gms.common.c> p() {
        return this.f26838q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.w(parcel, 1, p(), false);
        N7.c.c(parcel, 2, this.f26839u);
        N7.c.s(parcel, 3, this.f26840v, false);
        N7.c.s(parcel, 4, this.f26841w, false);
        N7.c.b(parcel, iA);
    }
}
