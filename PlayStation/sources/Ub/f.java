package Ub;

import com.facebook.react.uimanager.EnumC1952f0;
import com.facebook.react.uimanager.InterfaceC1970o0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DimmingViewPointerEvents.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LUb/f;", "Lcom/facebook/react/uimanager/o0;", "LUb/b;", "dimmingView", "<init>", "(LUb/b;)V", "Lcom/facebook/react/uimanager/f0;", "getPointerEvents", "()Lcom/facebook/react/uimanager/f0;", "q", "LUb/b;", "getDimmingView", "()LUb/b;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f implements InterfaceC1970o0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final b dimmingView;

    public f(b dimmingView) {
        l.g(dimmingView, "dimmingView");
        this.dimmingView = dimmingView;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1970o0
    public EnumC1952f0 getPointerEvents() {
        return this.dimmingView.getBlockGestures$react_native_screens_release() ? EnumC1952f0.AUTO : EnumC1952f0.NONE;
    }
}
