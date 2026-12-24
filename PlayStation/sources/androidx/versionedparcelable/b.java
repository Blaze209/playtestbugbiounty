package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: VersionedParcelParcel.java */
/* JADX INFO: loaded from: classes.dex */
class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f21133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f21134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f21135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f21136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f21137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f21139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21140k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p145j0.a(), new p145j0.a(), new p145j0.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f21134e.writeInt(-1);
        } else {
            this.f21134e.writeInt(bArr.length);
            this.f21134e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f21134e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i10) {
        this.f21134e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f21134e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f21134e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i10 = this.f21138i;
        if (i10 >= 0) {
            int i11 = this.f21133d.get(i10);
            int iDataPosition = this.f21134e.dataPosition();
            this.f21134e.setDataPosition(i11);
            this.f21134e.writeInt(iDataPosition - i11);
            this.f21134e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f21134e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f21139j;
        if (i10 == this.f21135f) {
            i10 = this.f21136g;
        }
        return new b(parcel, iDataPosition, i10, this.f21137h + "  ", this.f21130a, this.f21131b, this.f21132c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f21134e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int i10 = this.f21134e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f21134e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f21134e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i10) {
        while (this.f21139j < this.f21136g) {
            int i11 = this.f21140k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f21134e.setDataPosition(this.f21139j);
            int i12 = this.f21134e.readInt();
            this.f21140k = this.f21134e.readInt();
            this.f21139j += i12;
        }
        return this.f21140k == i10;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f21134e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public <T extends Parcelable> T q() {
        return (T) this.f21134e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f21134e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i10) {
        a();
        this.f21138i = i10;
        this.f21133d.put(i10, this.f21134e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z10) {
        this.f21134e.writeInt(z10 ? 1 : 0);
    }

    private b(Parcel parcel, int i10, int i11, String str, p145j0.a<String, Method> aVar, p145j0.a<String, Method> aVar2, p145j0.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f21133d = new SparseIntArray();
        this.f21138i = -1;
        this.f21140k = -1;
        this.f21134e = parcel;
        this.f21135f = i10;
        this.f21136g = i11;
        this.f21139j = i10;
        this.f21137h = str;
    }
}
