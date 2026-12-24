package p350wa;

import Fc.p;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: GCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lwa/e;", "Lwa/c;", "Lwa/b;", "axis", "", "scale", "<init>", "(Lwa/b;F)V", "oldValue", "Lqc/E;", "e", "(F)V", "b", "Lwa/b;", "c", "F", "()F", "value", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b axis;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float scale;

    public e(b axis, float f10) {
        l.g(axis, "axis");
        this.axis = axis;
        this.scale = f10;
    }

    @Override // p350wa.c
    /* JADX INFO: renamed from: b */
    public float getValue() {
        return Math.max(0.0f, this.axis.getValue() * this.scale);
    }

    public final void e(float oldValue) {
        p<c, Float, Boolean, E> pVarC;
        if (oldValue == getValue() || (pVarC = c()) == null) {
            return;
        }
        pVarC.j(this, Float.valueOf(getValue()), Boolean.valueOf(a()));
    }
}
