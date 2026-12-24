package p272r7;

import java.util.Arrays;
import p242p7.c;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f45679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f45680b;

    public h(c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f45679a = cVar;
        this.f45680b = bArr;
    }

    public byte[] a() {
        return this.f45680b;
    }

    public c b() {
        return this.f45679a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f45679a.equals(hVar.f45679a)) {
            return Arrays.equals(this.f45680b, hVar.f45680b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f45679a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f45680b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f45679a + ", bytes=[...]}";
    }
}
