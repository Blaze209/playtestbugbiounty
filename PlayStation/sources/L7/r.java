package L7;

import L7.m;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r<R extends m> extends BasePendingResult<R> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m f5628p;

    public r(g gVar, m mVar) {
        super(gVar);
        this.f5628p = mVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final R d(Status status) {
        return (R) this.f5628p;
    }
}
