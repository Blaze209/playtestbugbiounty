package Ub;

import com.facebook.react.uimanager.EnumC1952f0;
import com.facebook.react.uimanager.InterfaceC1970o0;
import kotlin.Metadata;

/* JADX INFO: compiled from: DimmingViewPointerEvents.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005¨\u0006\u000e"}, d2 = {"LUb/g;", "Lcom/facebook/react/uimanager/o0;", "LUb/f;", "pointerEventsImpl", "<init>", "(LUb/f;)V", "Lcom/facebook/react/uimanager/f0;", "getPointerEvents", "()Lcom/facebook/react/uimanager/f0;", "q", "LUb/f;", "getPointerEventsImpl", "()LUb/f;", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g implements InterfaceC1970o0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private f pointerEventsImpl;

    public g(f fVar) {
        this.pointerEventsImpl = fVar;
    }

    public final void a(f fVar) {
        this.pointerEventsImpl = fVar;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1970o0
    public EnumC1952f0 getPointerEvents() {
        EnumC1952f0 pointerEvents;
        f fVar = this.pointerEventsImpl;
        return (fVar == null || (pointerEvents = fVar.getPointerEvents()) == null) ? EnumC1952f0.NONE : pointerEvents;
    }
}
