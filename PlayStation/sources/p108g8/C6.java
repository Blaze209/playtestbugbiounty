package p108g8;

import M7.C0858h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A6 f34092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f34093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f34094c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f34095d = null;

    /* synthetic */ C6(C2634z6 c2634z6, B6 b10) {
        this.f34092a = c2634z6.f35302a;
        this.f34093b = c2634z6.f35303b;
    }

    @M0(zza = 1)
    public final A6 a() {
        return this.f34092a;
    }

    @M0(zza = 2)
    public final Integer b() {
        return this.f34093b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6)) {
            return false;
        }
        C6 c10 = (C6) obj;
        return C0858h.b(this.f34092a, c10.f34092a) && C0858h.b(this.f34093b, c10.f34093b) && C0858h.b(null, null) && C0858h.b(null, null);
    }

    public final int hashCode() {
        return C0858h.c(this.f34092a, this.f34093b, null, null);
    }
}
