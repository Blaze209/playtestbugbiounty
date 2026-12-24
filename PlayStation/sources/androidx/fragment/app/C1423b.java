package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.p018lifecycle.AbstractC1440j;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecordState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class C1423b implements Parcelable {
    public static final Parcelable.Creator<C1423b> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final int f16794A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final CharSequence f16795B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final int f16796C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final CharSequence f16797D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final ArrayList<String> f16798E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final ArrayList<String> f16799F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final boolean f16800G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int[] f16801q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final ArrayList<String> f16802u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int[] f16803v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int[] f16804w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f16805x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final String f16806y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final int f16807z;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: BackStackRecordState.java */
    class a implements Parcelable.Creator<C1423b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1423b createFromParcel(Parcel parcel) {
            return new C1423b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1423b[] newArray(int i10) {
            return new C1423b[i10];
        }
    }

    C1423b(C1422a c1422a) {
        int size = c1422a.f17075c.size();
        this.f16801q = new int[size * 6];
        if (!c1422a.f17081i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f16802u = new ArrayList<>(size);
        this.f16803v = new int[size];
        this.f16804w = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            x.a aVar = c1422a.f17075c.get(i11);
            int i12 = i10 + 1;
            this.f16801q[i10] = aVar.f17092a;
            ArrayList<String> arrayList = this.f16802u;
            i iVar = aVar.f17093b;
            arrayList.add(iVar != null ? iVar.f16912y : null);
            int[] iArr = this.f16801q;
            iArr[i12] = aVar.f17094c ? 1 : 0;
            iArr[i10 + 2] = aVar.f17095d;
            iArr[i10 + 3] = aVar.f17096e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f17097f;
            i10 += 6;
            iArr[i13] = aVar.f17098g;
            this.f16803v[i11] = aVar.f17099h.ordinal();
            this.f16804w[i11] = aVar.f17100i.ordinal();
        }
        this.f16805x = c1422a.f17080h;
        this.f16806y = c1422a.f17083k;
        this.f16807z = c1422a.f16792v;
        this.f16794A = c1422a.f17084l;
        this.f16795B = c1422a.f17085m;
        this.f16796C = c1422a.f17086n;
        this.f16797D = c1422a.f17087o;
        this.f16798E = c1422a.f17088p;
        this.f16799F = c1422a.f17089q;
        this.f16800G = c1422a.f17090r;
    }

    private void a(C1422a c1422a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f16801q.length) {
                c1422a.f17080h = this.f16805x;
                c1422a.f17083k = this.f16806y;
                c1422a.f17081i = true;
                c1422a.f17084l = this.f16794A;
                c1422a.f17085m = this.f16795B;
                c1422a.f17086n = this.f16796C;
                c1422a.f17087o = this.f16797D;
                c1422a.f17088p = this.f16798E;
                c1422a.f17089q = this.f16799F;
                c1422a.f17090r = this.f16800G;
                return;
            }
            x.a aVar = new x.a();
            int i12 = i10 + 1;
            aVar.f17092a = this.f16801q[i10];
            if (q.I0(2)) {
                Log.v("FragmentManager", "Instantiate " + c1422a + " op #" + i11 + " base fragment #" + this.f16801q[i12]);
            }
            aVar.f17099h = AbstractC1440j.b.values()[this.f16803v[i11]];
            aVar.f17100i = AbstractC1440j.b.values()[this.f16804w[i11]];
            int[] iArr = this.f16801q;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f17094c = z10;
            int i14 = iArr[i13];
            aVar.f17095d = i14;
            int i15 = iArr[i10 + 3];
            aVar.f17096e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar.f17097f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar.f17098g = i18;
            c1422a.f17076d = i14;
            c1422a.f17077e = i15;
            c1422a.f17078f = i17;
            c1422a.f17079g = i18;
            c1422a.f(aVar);
            i11++;
        }
    }

    public C1422a b(q qVar) {
        C1422a c1422a = new C1422a(qVar);
        a(c1422a);
        c1422a.f16792v = this.f16807z;
        for (int i10 = 0; i10 < this.f16802u.size(); i10++) {
            String str = this.f16802u.get(i10);
            if (str != null) {
                c1422a.f17075c.get(i10).f17093b = qVar.e0(str);
            }
        }
        c1422a.t(1);
        return c1422a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f16801q);
        parcel.writeStringList(this.f16802u);
        parcel.writeIntArray(this.f16803v);
        parcel.writeIntArray(this.f16804w);
        parcel.writeInt(this.f16805x);
        parcel.writeString(this.f16806y);
        parcel.writeInt(this.f16807z);
        parcel.writeInt(this.f16794A);
        TextUtils.writeToParcel(this.f16795B, parcel, 0);
        parcel.writeInt(this.f16796C);
        TextUtils.writeToParcel(this.f16797D, parcel, 0);
        parcel.writeStringList(this.f16798E);
        parcel.writeStringList(this.f16799F);
        parcel.writeInt(this.f16800G ? 1 : 0);
    }

    C1423b(Parcel parcel) {
        this.f16801q = parcel.createIntArray();
        this.f16802u = parcel.createStringArrayList();
        this.f16803v = parcel.createIntArray();
        this.f16804w = parcel.createIntArray();
        this.f16805x = parcel.readInt();
        this.f16806y = parcel.readString();
        this.f16807z = parcel.readInt();
        this.f16794A = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f16795B = (CharSequence) creator.createFromParcel(parcel);
        this.f16796C = parcel.readInt();
        this.f16797D = (CharSequence) creator.createFromParcel(parcel);
        this.f16798E = parcel.createStringArrayList();
        this.f16799F = parcel.createStringArrayList();
        this.f16800G = parcel.readInt() != 0;
    }
}
