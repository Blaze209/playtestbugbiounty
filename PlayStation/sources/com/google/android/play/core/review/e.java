package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class e extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final PendingIntent f28480q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f28481u;

    e(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f28480q = pendingIntent;
        this.f28481u = z10;
    }

    @Override // com.google.android.play.core.review.b
    final PendingIntent a() {
        return this.f28480q;
    }

    @Override // com.google.android.play.core.review.b
    final boolean b() {
        return this.f28481u;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f28480q.equals(bVar.a()) && this.f28481u == bVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f28480q.hashCode() ^ 1000003) * 1000003) ^ (true != this.f28481u ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f28480q.toString() + ", isNoOp=" + this.f28481u + "}";
    }
}
