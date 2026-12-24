package p350wa;

import Fc.p;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: GCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R<\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0012¨\u0006\u0014"}, d2 = {"Lwa/c;", "", "<init>", "()V", "Lkotlin/Function3;", "", "", "Lqc/E;", "a", "LFc/p;", "c", "()LFc/p;", "d", "(LFc/p;)V", "valueChangedHandler", "b", "()F", "value", "()Z", "pressed", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p<? super c, ? super Float, ? super Boolean, E> valueChangedHandler;

    public boolean a() {
        return b() > 0.5f;
    }

    public abstract float b();

    public final p<c, Float, Boolean, E> c() {
        return this.valueChangedHandler;
    }

    public final void d(p<? super c, ? super Float, ? super Boolean, E> pVar) {
        this.valueChangedHandler = pVar;
    }
}
