package A;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: A.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class C0607c extends U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f158b;

    C0607c(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f157a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f158b = handler;
    }

    @Override // A.U
    public Executor b() {
        return this.f157a;
    }

    @Override // A.U
    public Handler c() {
        return this.f158b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u10 = (U) obj;
        return this.f157a.equals(u10.b()) && this.f158b.equals(u10.c());
    }

    public int hashCode() {
        return ((this.f157a.hashCode() ^ 1000003) * 1000003) ^ this.f158b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f157a + ", schedulerHandler=" + this.f158b + "}";
    }
}
