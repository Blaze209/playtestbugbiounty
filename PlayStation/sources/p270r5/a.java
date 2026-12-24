package p270r5;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p180l5.d;

/* JADX INFO: compiled from: AnimatedDrawableBackendAnimationInformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, d2 = {"Lr5/a;", "Ll5/d;", "LC5/a;", "animatedDrawableBackend", "<init>", "(LC5/a;)V", "", "a", "()I", "frameNumber", "k", "(I)I", "b", "j", "m", "i", "LC5/a;", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C5.a animatedDrawableBackend;

    public a(C5.a animatedDrawableBackend) {
        l.g(animatedDrawableBackend, "animatedDrawableBackend");
        this.animatedDrawableBackend = animatedDrawableBackend;
    }

    @Override // p180l5.d
    public int a() {
        return this.animatedDrawableBackend.a();
    }

    @Override // p180l5.d
    public int b() {
        return this.animatedDrawableBackend.b();
    }

    @Override // p180l5.d
    public int i() {
        return this.animatedDrawableBackend.getHeight();
    }

    @Override // p180l5.d
    public int j() {
        return this.animatedDrawableBackend.d();
    }

    @Override // p180l5.d
    public int k(int frameNumber) {
        return this.animatedDrawableBackend.f(frameNumber);
    }

    @Override // p180l5.d
    public int m() {
        return this.animatedDrawableBackend.getWidth();
    }
}
