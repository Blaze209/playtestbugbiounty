package p206n1;

import p037c1.S;

/* JADX INFO: compiled from: ProgramInformation.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f40558e;

    public h(String str, String str2, String str3, String str4, String str5) {
        this.f40554a = str;
        this.f40555b = str2;
        this.f40556c = str3;
        this.f40557d = str4;
        this.f40558e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return S.f(this.f40554a, hVar.f40554a) && S.f(this.f40555b, hVar.f40555b) && S.f(this.f40556c, hVar.f40556c) && S.f(this.f40557d, hVar.f40557d) && S.f(this.f40558e, hVar.f40558e);
    }

    public int hashCode() {
        String str = this.f40554a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f40555b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f40556c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f40557d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f40558e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
