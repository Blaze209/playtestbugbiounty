package L7;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    protected final Status f5609q;

    public b(Status status) {
        super(status.p() + ": " + (status.r() != null ? status.r() : ""));
        this.f5609q = status;
    }

    public Status a() {
        return this.f5609q;
    }

    public int b() {
        return this.f5609q.p();
    }
}
