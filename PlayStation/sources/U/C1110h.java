package U;

import android.net.Uri;

/* JADX INFO: renamed from: U.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputResults.java */
/* JADX INFO: loaded from: classes.dex */
final class C1110h extends AbstractC1127v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f9233a;

    C1110h(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null outputUri");
        }
        this.f9233a = uri;
    }

    @Override // U.AbstractC1127v
    public Uri a() {
        return this.f9233a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1127v) {
            return this.f9233a.equals(((AbstractC1127v) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f9233a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "OutputResults{outputUri=" + this.f9233a + "}";
    }
}
