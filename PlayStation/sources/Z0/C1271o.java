package Z0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p037c1.C1774a;

/* JADX INFO: renamed from: Z0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DrmInitData.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1271o implements Comparator<b>, Parcelable {
    public static final Parcelable.Creator<C1271o> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b[] f12266q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f12267u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f12268v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f12269w;

    /* JADX INFO: renamed from: Z0.o$a */
    /* JADX INFO: compiled from: DrmInitData.java */
    class a implements Parcelable.Creator<C1271o> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1271o createFromParcel(Parcel parcel) {
            return new C1271o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1271o[] newArray(int i10) {
            return new C1271o[i10];
        }
    }

    /* JADX INFO: renamed from: Z0.o$b */
    /* JADX INFO: compiled from: DrmInitData.java */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f12270q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final UUID f12271u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final String f12272v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final String f12273w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final byte[] f12274x;

        /* JADX INFO: renamed from: Z0.o$b$a */
        /* JADX INFO: compiled from: DrmInitData.java */
        class a implements Parcelable.Creator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean a(b bVar) {
            return c() && !bVar.c() && g(bVar.f12271u);
        }

        public b b(byte[] bArr) {
            return new b(this.f12271u, this.f12272v, this.f12273w, bArr);
        }

        public boolean c() {
            return this.f12274x != null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return p037c1.S.f(this.f12272v, bVar.f12272v) && p037c1.S.f(this.f12273w, bVar.f12273w) && p037c1.S.f(this.f12271u, bVar.f12271u) && Arrays.equals(this.f12274x, bVar.f12274x);
        }

        public boolean g(UUID uuid) {
            return C1265i.f12216a.equals(this.f12271u) || uuid.equals(this.f12271u);
        }

        public int hashCode() {
            if (this.f12270q == 0) {
                int iHashCode = this.f12271u.hashCode() * 31;
                String str = this.f12272v;
                this.f12270q = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f12273w.hashCode()) * 31) + Arrays.hashCode(this.f12274x);
            }
            return this.f12270q;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f12271u.getMostSignificantBits());
            parcel.writeLong(this.f12271u.getLeastSignificantBits());
            parcel.writeString(this.f12272v);
            parcel.writeString(this.f12273w);
            parcel.writeByteArray(this.f12274x);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f12271u = (UUID) C1774a.f(uuid);
            this.f12272v = str;
            this.f12273w = I.t((String) C1774a.f(str2));
            this.f12274x = bArr;
        }

        b(Parcel parcel) {
            this.f12271u = new UUID(parcel.readLong(), parcel.readLong());
            this.f12272v = parcel.readString();
            this.f12273w = (String) p037c1.S.l(parcel.readString());
            this.f12274x = parcel.createByteArray();
        }
    }

    public C1271o(List<b> list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    private static boolean b(ArrayList<b> arrayList, int i10, UUID uuid) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (arrayList.get(i11).f12271u.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static C1271o g(C1271o c1271o, C1271o c1271o2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (c1271o != null) {
            str = c1271o.f12268v;
            for (b bVar : c1271o.f12266q) {
                if (bVar.c()) {
                    arrayList.add(bVar);
                }
            }
        } else {
            str = null;
        }
        if (c1271o2 != null) {
            if (str == null) {
                str = c1271o2.f12268v;
            }
            int size = arrayList.size();
            for (b bVar2 : c1271o2.f12266q) {
                if (bVar2.c() && !b(arrayList, size, bVar2.f12271u)) {
                    arrayList.add(bVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1271o(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = C1265i.f12216a;
        if (uuid.equals(bVar.f12271u)) {
            return uuid.equals(bVar2.f12271u) ? 0 : 1;
        }
        return bVar.f12271u.compareTo(bVar2.f12271u);
    }

    public C1271o c(String str) {
        return p037c1.S.f(this.f12268v, str) ? this : new C1271o(str, false, this.f12266q);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1271o.class != obj.getClass()) {
            return false;
        }
        C1271o c1271o = (C1271o) obj;
        return p037c1.S.f(this.f12268v, c1271o.f12268v) && Arrays.equals(this.f12266q, c1271o.f12266q);
    }

    public int hashCode() {
        if (this.f12267u == 0) {
            String str = this.f12268v;
            this.f12267u = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f12266q);
        }
        return this.f12267u;
    }

    public b i(int i10) {
        return this.f12266q[i10];
    }

    public C1271o p(C1271o c1271o) {
        String str;
        String str2 = this.f12268v;
        C1774a.h(str2 == null || (str = c1271o.f12268v) == null || TextUtils.equals(str2, str));
        String str3 = this.f12268v;
        if (str3 == null) {
            str3 = c1271o.f12268v;
        }
        return new C1271o(str3, (b[]) p037c1.S.g1(this.f12266q, c1271o.f12266q));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f12268v);
        parcel.writeTypedArray(this.f12266q, 0);
    }

    public C1271o(String str, List<b> list) {
        this(str, false, (b[]) list.toArray(new b[0]));
    }

    public C1271o(b... bVarArr) {
        this((String) null, bVarArr);
    }

    public C1271o(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    private C1271o(String str, boolean z10, b... bVarArr) {
        this.f12268v = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f12266q = bVarArr;
        this.f12269w = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    C1271o(Parcel parcel) {
        this.f12268v = parcel.readString();
        b[] bVarArr = (b[]) p037c1.S.l((b[]) parcel.createTypedArray(b.CREATOR));
        this.f12266q = bVarArr;
        this.f12269w = bVarArr.length;
    }
}
