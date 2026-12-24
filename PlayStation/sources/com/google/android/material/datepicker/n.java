package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: Month.java */
/* JADX INFO: loaded from: classes2.dex */
final class n implements Comparable<n>, Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Calendar f27616q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f27617u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f27618v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f27619w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f27620x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final long f27621y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f27622z;

    /* JADX INFO: compiled from: Month.java */
    class a implements Parcelable.Creator<n> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createFromParcel(Parcel parcel) {
            return n.p(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n[] newArray(int i10) {
            return new n[i10];
        }
    }

    private n(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = u.c(calendar);
        this.f27616q = calendarC;
        this.f27617u = calendarC.get(2);
        this.f27618v = calendarC.get(1);
        this.f27619w = calendarC.getMaximum(7);
        this.f27620x = calendarC.getActualMaximum(5);
        this.f27621y = calendarC.getTimeInMillis();
    }

    static n p(int i10, int i11) {
        Calendar calendarI = u.i();
        calendarI.set(1, i10);
        calendarI.set(2, i11);
        return new n(calendarI);
    }

    static n t(long j10) {
        Calendar calendarI = u.i();
        calendarI.setTimeInMillis(j10);
        return new n(calendarI);
    }

    static n w() {
        return new n(u.g());
    }

    String A() {
        if (this.f27622z == null) {
            this.f27622z = e.f(this.f27616q.getTimeInMillis());
        }
        return this.f27622z;
    }

    long B() {
        return this.f27616q.getTimeInMillis();
    }

    n C(int i10) {
        Calendar calendarC = u.c(this.f27616q);
        calendarC.add(2, i10);
        return new n(calendarC);
    }

    int D(n nVar) {
        if (this.f27616q instanceof GregorianCalendar) {
            return ((nVar.f27618v - this.f27618v) * 12) + (nVar.f27617u - this.f27617u);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(n nVar) {
        return this.f27616q.compareTo(nVar.f27616q);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f27617u == nVar.f27617u && this.f27618v == nVar.f27618v;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f27617u), Integer.valueOf(this.f27618v)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f27618v);
        parcel.writeInt(this.f27617u);
    }

    int x(int i10) {
        int i11 = this.f27616q.get(7);
        if (i10 <= 0) {
            i10 = this.f27616q.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f27619w : i12;
    }

    long y(int i10) {
        Calendar calendarC = u.c(this.f27616q);
        calendarC.set(5, i10);
        return calendarC.getTimeInMillis();
    }

    int z(long j10) {
        Calendar calendarC = u.c(this.f27616q);
        calendarC.setTimeInMillis(j10);
        return calendarC.get(5);
    }
}
