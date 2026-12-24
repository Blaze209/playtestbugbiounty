package com.swmansion.gesturehandler.react;

import Sb.C1069d;
import Sb.q;
import android.util.SparseArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: RNGestureHandlerInteractionManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00152\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\u00152\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u0019\u001a\u00020\u00152\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J'\u0010\u001a\u001a\u00020\u00152\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u0003R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001d¨\u0006!"}, d2 = {"Lcom/swmansion/gesturehandler/react/e;", "LSb/e;", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "config", "", "key", "", "f", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)[I", "", "handlerTag", "Lqc/E;", "g", "(I)V", "LSb/d;", "handler", "e", "(LSb/d;Lcom/facebook/react/bridge/ReadableMap;)V", "otherHandler", "", "d", "(LSb/d;LSb/d;)Z", "a", "c", "b", "h", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "waitForRelations", "simultaneousRelations", "blockingRelations", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements Sb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<int[]> waitForRelations = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<int[]> simultaneousRelations = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<int[]> blockingRelations = new SparseArray<>();

    private final int[] f(ReadableMap config, String key) {
        ReadableArray array = config.getArray(key);
        kotlin.jvm.internal.l.d(array);
        int size = array.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = array.getInt(i10);
        }
        return iArr;
    }

    @Override // Sb.e
    public boolean a(C1069d<?> handler, C1069d<?> otherHandler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        kotlin.jvm.internal.l.g(otherHandler, "otherHandler");
        int[] iArr = this.blockingRelations.get(handler.getTag());
        if (iArr == null) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 == otherHandler.getTag()) {
                return true;
            }
        }
        return false;
    }

    @Override // Sb.e
    public boolean b(C1069d<?> handler, C1069d<?> otherHandler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        kotlin.jvm.internal.l.g(otherHandler, "otherHandler");
        int[] iArr = this.simultaneousRelations.get(handler.getTag());
        if (iArr == null) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 == otherHandler.getTag()) {
                return true;
            }
        }
        return false;
    }

    @Override // Sb.e
    public boolean c(C1069d<?> handler, C1069d<?> otherHandler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        kotlin.jvm.internal.l.g(otherHandler, "otherHandler");
        if (otherHandler instanceof q) {
            return ((q) otherHandler).getDisallowInterruption();
        }
        return otherHandler instanceof j.b;
    }

    @Override // Sb.e
    public boolean d(C1069d<?> handler, C1069d<?> otherHandler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        kotlin.jvm.internal.l.g(otherHandler, "otherHandler");
        int[] iArr = this.waitForRelations.get(handler.getTag());
        if (iArr == null) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 == otherHandler.getTag()) {
                return true;
            }
        }
        return false;
    }

    public final void e(C1069d<?> handler, ReadableMap config) {
        kotlin.jvm.internal.l.g(handler, "handler");
        kotlin.jvm.internal.l.g(config, "config");
        handler.y0(this);
        if (config.hasKey("waitFor")) {
            this.waitForRelations.put(handler.getTag(), f(config, "waitFor"));
        }
        if (config.hasKey("simultaneousHandlers")) {
            this.simultaneousRelations.put(handler.getTag(), f(config, "simultaneousHandlers"));
        }
        if (config.hasKey("blocksHandlers")) {
            this.blockingRelations.put(handler.getTag(), f(config, "blocksHandlers"));
        }
    }

    public final void g(int handlerTag) {
        this.waitForRelations.remove(handlerTag);
        this.simultaneousRelations.remove(handlerTag);
    }

    public final void h() {
        this.waitForRelations.clear();
        this.simultaneousRelations.clear();
    }
}
