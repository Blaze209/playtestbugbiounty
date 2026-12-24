package p290sa;

import android.view.SurfaceHolder;
import com.playstation.party.video.SurfaceManagerImpl;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p215na.C3028c;

/* JADX INFO: compiled from: SurfaceManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ/\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\bR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lsa/b;", "Landroid/view/SurfaceHolder$Callback;", "<init>", "()V", "Landroid/view/SurfaceHolder;", "holder", "Lqc/E;", "b", "(Landroid/view/SurfaceHolder;)V", "", "screenDisplayMode", "a", "(Ljava/lang/String;)V", "surfaceCreated", "", "format", Snapshot.WIDTH, Snapshot.HEIGHT, "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "q", "Landroid/view/SurfaceHolder;", "surfaceHolder", "u", "Ljava/lang/String;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private SurfaceHolder surfaceHolder;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private String screenDisplayMode = "";

    public final void a(String screenDisplayMode) {
        l.g(screenDisplayMode, "screenDisplayMode");
        this.screenDisplayMode = screenDisplayMode;
    }

    public final void b(SurfaceHolder holder) {
        SurfaceHolder surfaceHolder = this.surfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this);
        }
        if (holder != null) {
            holder.addCallback(this);
        }
        this.surfaceHolder = holder;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        l.g(holder, "holder");
        C3028c.f40820a.a("called.");
        SurfaceManagerImpl.f29503a.c(this.screenDisplayMode, holder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        l.g(holder, "holder");
        C3028c.f40820a.a("called.");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        l.g(holder, "holder");
        C3028c.f40820a.a("called.");
        SurfaceManagerImpl.f29503a.c(this.screenDisplayMode, null);
    }
}
