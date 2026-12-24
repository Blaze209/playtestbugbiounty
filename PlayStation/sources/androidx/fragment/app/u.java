package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.p018lifecycle.AbstractC1440j;

/* JADX INFO: compiled from: FragmentState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final boolean f17047A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final boolean f17048B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final boolean f17049C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final int f17050D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final String f17051E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final int f17052F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final boolean f17053G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final String f17054q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final String f17055u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final boolean f17056v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f17057w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f17058x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final String f17059y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final boolean f17060z;

    /* JADX INFO: compiled from: FragmentState.java */
    class a implements Parcelable.Creator<u> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u createFromParcel(Parcel parcel) {
            return new u(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u[] newArray(int i10) {
            return new u[i10];
        }
    }

    u(i iVar) {
        this.f17054q = iVar.getClass().getName();
        this.f17055u = iVar.f16912y;
        this.f17056v = iVar.f16867H;
        this.f17057w = iVar.f16876Q;
        this.f17058x = iVar.f16877R;
        this.f17059y = iVar.f16878S;
        this.f17060z = iVar.f16881V;
        this.f17047A = iVar.f16865F;
        this.f17048B = iVar.f16880U;
        this.f17049C = iVar.f16879T;
        this.f17050D = iVar.f16897l0.ordinal();
        this.f17051E = iVar.f16861B;
        this.f17052F = iVar.f16862C;
        this.f17053G = iVar.f16889d0;
    }

    i a(m mVar, ClassLoader classLoader) {
        i iVarA = mVar.a(classLoader, this.f17054q);
        iVarA.f16912y = this.f17055u;
        iVarA.f16867H = this.f17056v;
        iVarA.f16869J = true;
        iVarA.f16876Q = this.f17057w;
        iVarA.f16877R = this.f17058x;
        iVarA.f16878S = this.f17059y;
        iVarA.f16881V = this.f17060z;
        iVarA.f16865F = this.f17047A;
        iVarA.f16880U = this.f17048B;
        iVarA.f16879T = this.f17049C;
        iVarA.f16897l0 = AbstractC1440j.b.values()[this.f17050D];
        iVarA.f16861B = this.f17051E;
        iVarA.f16862C = this.f17052F;
        iVarA.f16889d0 = this.f17053G;
        return iVarA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f17054q);
        sb2.append(" (");
        sb2.append(this.f17055u);
        sb2.append(")}:");
        if (this.f17056v) {
            sb2.append(" fromLayout");
        }
        if (this.f17058x != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f17058x));
        }
        String str = this.f17059y;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f17059y);
        }
        if (this.f17060z) {
            sb2.append(" retainInstance");
        }
        if (this.f17047A) {
            sb2.append(" removing");
        }
        if (this.f17048B) {
            sb2.append(" detached");
        }
        if (this.f17049C) {
            sb2.append(" hidden");
        }
        if (this.f17051E != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f17051E);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f17052F);
        }
        if (this.f17053G) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17054q);
        parcel.writeString(this.f17055u);
        parcel.writeInt(this.f17056v ? 1 : 0);
        parcel.writeInt(this.f17057w);
        parcel.writeInt(this.f17058x);
        parcel.writeString(this.f17059y);
        parcel.writeInt(this.f17060z ? 1 : 0);
        parcel.writeInt(this.f17047A ? 1 : 0);
        parcel.writeInt(this.f17048B ? 1 : 0);
        parcel.writeInt(this.f17049C ? 1 : 0);
        parcel.writeInt(this.f17050D);
        parcel.writeString(this.f17051E);
        parcel.writeInt(this.f17052F);
        parcel.writeInt(this.f17053G ? 1 : 0);
    }

    u(Parcel parcel) {
        this.f17054q = parcel.readString();
        this.f17055u = parcel.readString();
        this.f17056v = parcel.readInt() != 0;
        this.f17057w = parcel.readInt();
        this.f17058x = parcel.readInt();
        this.f17059y = parcel.readString();
        this.f17060z = parcel.readInt() != 0;
        this.f17047A = parcel.readInt() != 0;
        this.f17048B = parcel.readInt() != 0;
        this.f17049C = parcel.readInt() != 0;
        this.f17050D = parcel.readInt();
        this.f17051E = parcel.readString();
        this.f17052F = parcel.readInt();
        this.f17053G = parcel.readInt() != 0;
    }
}
