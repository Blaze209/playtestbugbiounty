package p315u5;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p180l5.d;

/* JADX INFO: compiled from: DropFramesFrameScheduler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0019"}, d2 = {"Lu5/a;", "Lu5/b;", "Ll5/d;", "animationInformation", "<init>", "(Ll5/d;)V", "", "animationTimeMs", "lastFrameTimeMs", "", "b", "(JJ)I", "d", "()J", "a", "(J)J", "", "e", "()Z", "timeInCurrentLoopMs", "c", "(J)I", "Ll5/d;", "J", "_loopDurationMs", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d animationInformation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long _loopDurationMs;

    public a(d animationInformation) {
        l.g(animationInformation, "animationInformation");
        this.animationInformation = animationInformation;
        this._loopDurationMs = -1L;
    }

    @Override // p315u5.b
    public long a(long animationTimeMs) {
        long jD = d();
        long jK = 0;
        if (jD == 0) {
            return -1L;
        }
        if (!e() && animationTimeMs / jD >= this.animationInformation.b()) {
            return -1L;
        }
        long j10 = animationTimeMs % jD;
        int iA = this.animationInformation.a();
        for (int i10 = 0; i10 < iA && jK <= j10; i10++) {
            jK += (long) this.animationInformation.k(i10);
        }
        return animationTimeMs + (jK - j10);
    }

    @Override // p315u5.b
    public int b(long animationTimeMs, long lastFrameTimeMs) {
        long jD = d();
        if (jD == 0) {
            return c(0L);
        }
        if (e() || animationTimeMs / jD < this.animationInformation.b()) {
            return c(animationTimeMs % jD);
        }
        return -1;
    }

    public final int c(long timeInCurrentLoopMs) {
        int i10 = 0;
        long jK = 0;
        while (true) {
            jK += (long) this.animationInformation.k(i10);
            int i11 = i10 + 1;
            if (timeInCurrentLoopMs < jK) {
                return i10;
            }
            i10 = i11;
        }
    }

    public long d() {
        long j10 = this._loopDurationMs;
        if (j10 != -1) {
            return j10;
        }
        this._loopDurationMs = 0L;
        int iA = this.animationInformation.a();
        for (int i10 = 0; i10 < iA; i10++) {
            this._loopDurationMs += (long) this.animationInformation.k(i10);
        }
        return this._loopDurationMs;
    }

    public boolean e() {
        return this.animationInformation.b() == 0;
    }
}
