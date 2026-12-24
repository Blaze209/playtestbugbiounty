package p335va;

import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: va.d, reason: from toString */
/* JADX INFO: compiled from: PSMFocusHighlight.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u001d\u0010#¨\u0006$"}, d2 = {"Lva/d;", "", "", "topInset", "bottomInset", "leftInset", "rightInset", Snapshot.BORDER_RADIUS, "", "hidden", "<init>", "(FFFFLjava/lang/Float;Z)V", "Lcom/facebook/react/bridge/ReadableMap;", "map", "(Lcom/facebook/react/bridge/ReadableMap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "f", "()F", "b", "c", "d", "e", "Ljava/lang/Float;", "()Ljava/lang/Float;", "Z", "()Z", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PSMFocusHighlightStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final float topInset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final float bottomInset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final float leftInset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final float rightInset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Float borderRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hidden;

    public PSMFocusHighlightStyle(float f10, float f11, float f12, float f13, Float f14, boolean z10) {
        this.topInset = f10;
        this.bottomInset = f11;
        this.leftInset = f12;
        this.rightInset = f13;
        this.borderRadius = f14;
        this.hidden = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Float getBorderRadius() {
        return this.borderRadius;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getBottomInset() {
        return this.bottomInset;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getHidden() {
        return this.hidden;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getLeftInset() {
        return this.leftInset;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getRightInset() {
        return this.rightInset;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PSMFocusHighlightStyle)) {
            return false;
        }
        PSMFocusHighlightStyle pSMFocusHighlightStyle = (PSMFocusHighlightStyle) other;
        return Float.compare(this.topInset, pSMFocusHighlightStyle.topInset) == 0 && Float.compare(this.bottomInset, pSMFocusHighlightStyle.bottomInset) == 0 && Float.compare(this.leftInset, pSMFocusHighlightStyle.leftInset) == 0 && Float.compare(this.rightInset, pSMFocusHighlightStyle.rightInset) == 0 && l.c(this.borderRadius, pSMFocusHighlightStyle.borderRadius) && this.hidden == pSMFocusHighlightStyle.hidden;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getTopInset() {
        return this.topInset;
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.topInset) * 31) + Float.hashCode(this.bottomInset)) * 31) + Float.hashCode(this.leftInset)) * 31) + Float.hashCode(this.rightInset)) * 31;
        Float f10 = this.borderRadius;
        return ((iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31) + Boolean.hashCode(this.hidden);
    }

    public String toString() {
        return "PSMFocusHighlightStyle(topInset=" + this.topInset + ", bottomInset=" + this.bottomInset + ", leftInset=" + this.leftInset + ", rightInset=" + this.rightInset + ", borderRadius=" + this.borderRadius + ", hidden=" + this.hidden + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PSMFocusHighlightStyle(ReadableMap map) {
        this(map.hasKey("topInset") ? (float) map.getDouble("topInset") : 0.0f, map.hasKey("bottomInset") ? (float) map.getDouble("bottomInset") : 0.0f, map.hasKey("leftInset") ? (float) map.getDouble("leftInset") : 0.0f, map.hasKey("rightInset") ? (float) map.getDouble("rightInset") : 0.0f, map.hasKey(Snapshot.BORDER_RADIUS) ? Float.valueOf((float) map.getDouble(Snapshot.BORDER_RADIUS)) : null, map.hasKey("hidden") ? map.getBoolean("hidden") : false);
        l.g(map, "map");
    }
}
