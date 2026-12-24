package p032bc;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChildDrawingOrderStrategyImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, d2 = {"Lbc/b;", "Lbc/a;", "", "enabled", "<init>", "(Z)V", "Lqc/E;", "enable", "()V", "disable", "b", "()Z", "a", "Z", "getEnabled", "setEnabled", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    public b(boolean z10) {
        this.enabled = z10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // p032bc.a
    public void disable() {
        this.enabled = false;
    }

    @Override // p032bc.a
    public void enable() {
        this.enabled = true;
    }

    public /* synthetic */ b(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
