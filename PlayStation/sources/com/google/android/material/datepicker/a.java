package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: CalendarConstraints.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0330a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f27499q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final n f27500u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final c f27501v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private n f27502w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f27503x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f27504y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f27505z;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    class C0330a implements Parcelable.Creator<a> {
        C0330a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a((n) parcel.readParcelable(n.class.getClassLoader()), (n) parcel.readParcelable(n.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (n) parcel.readParcelable(n.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f27506f = u.a(n.p(1900, 0).f27621y);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f27507g = u.a(n.p(2100, 11).f27621y);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f27508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f27509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f27510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f27511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f27512e;

        b(a aVar) {
            this.f27508a = f27506f;
            this.f27509b = f27507g;
            this.f27512e = f.a(Long.MIN_VALUE);
            this.f27508a = aVar.f27499q.f27621y;
            this.f27509b = aVar.f27500u.f27621y;
            this.f27510c = Long.valueOf(aVar.f27502w.f27621y);
            this.f27511d = aVar.f27503x;
            this.f27512e = aVar.f27501v;
        }

        public a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f27512e);
            n nVarT = n.t(this.f27508a);
            n nVarT2 = n.t(this.f27509b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f27510c;
            return new a(nVarT, nVarT2, cVar, l10 == null ? null : n.t(l10.longValue()), this.f27511d, null);
        }

        public b b(long j10) {
            this.f27510c = Long.valueOf(j10);
            return this;
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public interface c extends Parcelable {
        boolean m(long j10);
    }

    /* synthetic */ a(n nVar, n nVar2, c cVar, n nVar3, int i10, C0330a c0330a) {
        this(nVar, nVar2, cVar, nVar3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27499q.equals(aVar.f27499q) && this.f27500u.equals(aVar.f27500u) && p340w0.b.a(this.f27502w, aVar.f27502w) && this.f27503x == aVar.f27503x && this.f27501v.equals(aVar.f27501v);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27499q, this.f27500u, this.f27502w, Integer.valueOf(this.f27503x), this.f27501v});
    }

    n p(n nVar) {
        if (nVar.compareTo(this.f27499q) < 0) {
            return this.f27499q;
        }
        return nVar.compareTo(this.f27500u) > 0 ? this.f27500u : nVar;
    }

    public c r() {
        return this.f27501v;
    }

    n s() {
        return this.f27500u;
    }

    int t() {
        return this.f27503x;
    }

    int w() {
        return this.f27505z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f27499q, 0);
        parcel.writeParcelable(this.f27500u, 0);
        parcel.writeParcelable(this.f27502w, 0);
        parcel.writeParcelable(this.f27501v, 0);
        parcel.writeInt(this.f27503x);
    }

    n x() {
        return this.f27502w;
    }

    n y() {
        return this.f27499q;
    }

    int z() {
        return this.f27504y;
    }

    private a(n nVar, n nVar2, c cVar, n nVar3, int i10) {
        Objects.requireNonNull(nVar, "start cannot be null");
        Objects.requireNonNull(nVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f27499q = nVar;
        this.f27500u = nVar2;
        this.f27502w = nVar3;
        this.f27503x = i10;
        this.f27501v = cVar;
        if (nVar3 != null && nVar.compareTo(nVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (nVar3 != null && nVar3.compareTo(nVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > u.i().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f27505z = nVar.D(nVar2) + 1;
        this.f27504y = (nVar2.f27618v - nVar.f27618v) + 1;
    }
}
