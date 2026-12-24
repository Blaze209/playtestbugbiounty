package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: TimeModel.java */
/* JADX INFO: loaded from: classes2.dex */
class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b f28439q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f28440u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f28441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f28442w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f28443x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f28444y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f28445z;

    /* JADX INFO: compiled from: TimeModel.java */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e() {
        this(0);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, "%02d");
    }

    public static String b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int c(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f28442w == eVar.f28442w && this.f28443x == eVar.f28443x && this.f28441v == eVar.f28441v && this.f28444y == eVar.f28444y;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f28441v), Integer.valueOf(this.f28442w), Integer.valueOf(this.f28443x), Integer.valueOf(this.f28444y)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f28442w);
        parcel.writeInt(this.f28443x);
        parcel.writeInt(this.f28444y);
        parcel.writeInt(this.f28441v);
    }

    public e(int i10) {
        this(0, 0, 10, i10);
    }

    public e(int i10, int i11, int i12, int i13) {
        this.f28442w = i10;
        this.f28443x = i11;
        this.f28444y = i12;
        this.f28441v = i13;
        this.f28445z = c(i10);
        this.f28439q = new b(59);
        this.f28440u = new b(i13 == 1 ? 23 : 12);
    }

    protected e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
