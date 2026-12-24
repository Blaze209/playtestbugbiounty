package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scene.java */
/* JADX INFO: loaded from: classes.dex */
public class C1697j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f20949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f20950b;

    public static C1697j b(ViewGroup viewGroup) {
        return (C1697j) viewGroup.getTag(C1695h.f20946c);
    }

    static void c(ViewGroup viewGroup, C1697j c1697j) {
        viewGroup.setTag(C1695h.f20946c, c1697j);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f20949a) != this || (runnable = this.f20950b) == null) {
            return;
        }
        runnable.run();
    }
}
