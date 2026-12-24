package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import com.google.android.material.internal.k;

/* JADX INFO: compiled from: NavigationBarPresenter.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f27988q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f27989u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f27990v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27991w;

    /* JADX INFO: compiled from: NavigationBarPresenter.java */
    static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0335a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f27992q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        k f27993u;

        /* JADX INFO: renamed from: com.google.android.material.navigation.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NavigationBarPresenter.java */
        class C0335a implements Parcelable.Creator<a> {
            C0335a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        a() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f27992q);
            parcel.writeParcelable(this.f27993u, 0);
        }

        a(Parcel parcel) {
            this.f27992q = parcel.readInt();
            this.f27993u = (k) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    public void a(int i10) {
        this.f27991w = i10;
    }

    public void b(c cVar) {
        this.f27989u = cVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(boolean z10) {
        if (this.f27990v) {
            return;
        }
        if (z10) {
            this.f27989u.d();
        } else {
            this.f27989u.p();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(androidx.appcompat.view.menu.e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(androidx.appcompat.view.menu.e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.f27991w;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, androidx.appcompat.view.menu.e eVar) {
        this.f27988q = eVar;
        this.f27989u.b(eVar);
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(Parcelable parcelable) {
        if (parcelable instanceof a) {
            a aVar = (a) parcelable;
            this.f27989u.o(aVar.f27992q);
            this.f27989u.n(p273r8.c.b(this.f27989u.getContext(), aVar.f27993u));
        }
    }

    public void k(boolean z10) {
        this.f27990v = z10;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable m() {
        a aVar = new a();
        aVar.f27992q = this.f27989u.getSelectedItemId();
        aVar.f27993u = p273r8.c.c(this.f27989u.getBadgeDrawables());
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
    }
}
