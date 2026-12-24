package Tb;

import Sb.StylusData;
import Sb.m;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C1950e0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: HoverGestureHandlerEventDataBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"LTb/c;", "LTb/b;", "LSb/m;", "handler", "<init>", "(LSb/m;)V", "Lcom/facebook/react/bridge/WritableMap;", "eventData", "Lqc/E;", "a", "(Lcom/facebook/react/bridge/WritableMap;)V", "", "e", "F", "x", "f", "y", "g", "absoluteX", "h", "absoluteY", "LSb/z;", "i", "LSb/z;", "stylusData", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends b<m> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float x;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float y;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float absoluteX;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final float absoluteY;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final StylusData stylusData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m handler) {
        super(handler);
        l.g(handler, "handler");
        this.x = handler.getLastAbsolutePositionX();
        this.y = handler.getLastAbsolutePositionY();
        this.absoluteX = handler.H();
        this.absoluteY = handler.I();
        this.stylusData = handler.getStylusData();
    }

    @Override // Tb.b
    public void a(WritableMap eventData) {
        l.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", C1950e0.f(this.x));
        eventData.putDouble("y", C1950e0.f(this.y));
        eventData.putDouble("absoluteX", C1950e0.f(this.absoluteX));
        eventData.putDouble("absoluteY", C1950e0.f(this.absoluteY));
        if (this.stylusData.getPressure() == -1.0d) {
            return;
        }
        eventData.putMap("stylusData", this.stylusData.b());
    }
}
