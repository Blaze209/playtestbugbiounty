package p258q8;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: MotionTiming.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f45189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f45191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45193e;

    public i(long j10, long j11) {
        this.f45191c = null;
        this.f45192d = 0;
        this.f45193e = 1;
        this.f45189a = j10;
        this.f45190b = j11;
    }

    static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), f(valueAnimator));
        iVar.f45192d = valueAnimator.getRepeatCount();
        iVar.f45193e = valueAnimator.getRepeatMode();
        return iVar;
    }

    private static TimeInterpolator f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return a.f45175b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return a.f45176c;
        }
        return interpolator instanceof DecelerateInterpolator ? a.f45177d : interpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(g());
            valueAnimator.setRepeatMode(h());
        }
    }

    public long c() {
        return this.f45189a;
    }

    public long d() {
        return this.f45190b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f45191c;
        return timeInterpolator != null ? timeInterpolator : a.f45175b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (c() == iVar.c() && d() == iVar.d() && g() == iVar.g() && h() == iVar.h()) {
            return e().getClass().equals(iVar.e().getClass());
        }
        return false;
    }

    public int g() {
        return this.f45192d;
    }

    public int h() {
        return this.f45193e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + g()) * 31) + h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + g() + " repeatMode: " + h() + "}\n";
    }

    public i(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f45192d = 0;
        this.f45193e = 1;
        this.f45189a = j10;
        this.f45190b = j11;
        this.f45191c = timeInterpolator;
    }
}
