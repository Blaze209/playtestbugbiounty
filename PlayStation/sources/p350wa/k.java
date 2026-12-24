package p350wa;

import Fc.p;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: GCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lwa/k;", "Lwa/c;", "<init>", "()V", "", "v", "", "e", "(F)Z", "value", "b", "F", "()F", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float value;

    @Override // p350wa.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public float getValue() {
        return this.value;
    }

    public final boolean e(float v10) {
        float fMax = Math.max(0.0f, Math.min(1.0f, v10));
        float value = getValue();
        this.value = fMax;
        if (fMax == value) {
            return false;
        }
        p<c, Float, Boolean, E> pVarC = c();
        if (pVarC != null) {
            pVarC.j(this, Float.valueOf(fMax), Boolean.valueOf(a()));
        }
        return true;
    }
}
