package p108g8;

import M7.C0858h;

/* JADX INFO: renamed from: g8.s9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2560s9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2407f0 f35191a;

    /* synthetic */ C2560s9(C2539q9 c2539q9, C2549r9 c2549r9) {
        this.f35191a = c2539q9.f35172a;
    }

    @M0(zza = 1)
    public final AbstractC2407f0 a() {
        return this.f35191a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2560s9) {
            return C0858h.b(this.f35191a, ((C2560s9) obj).f35191a);
        }
        return false;
    }

    public final int hashCode() {
        return C0858h.c(this.f35191a);
    }
}
