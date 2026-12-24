package Y0;

import android.text.TextUtils;

/* JADX INFO: compiled from: MediaSessionManagerImplBase.java */
/* JADX INFO: loaded from: classes.dex */
class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f10928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10930c;

    e(String str, int i10, int i11) {
        this.f10928a = str;
        this.f10929b = i10;
        this.f10930c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f10929b < 0 || eVar.f10929b < 0) {
            return TextUtils.equals(this.f10928a, eVar.f10928a) && this.f10930c == eVar.f10930c;
        }
        return TextUtils.equals(this.f10928a, eVar.f10928a) && this.f10929b == eVar.f10929b && this.f10930c == eVar.f10930c;
    }

    public int hashCode() {
        return p340w0.b.b(this.f10928a, Integer.valueOf(this.f10930c));
    }
}
