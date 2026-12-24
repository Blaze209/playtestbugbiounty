package com.swmansion.gesturehandler.react;

import Sb.D;
import Sb.v;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.EnumC1952f0;
import com.facebook.react.uimanager.InterfaceC1970o0;
import kotlin.Metadata;

/* JADX INFO: compiled from: RNViewConfigurationHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swmansion/gesturehandler/react/n;", "LSb/D;", "<init>", "()V", "Landroid/view/View;", "view", "LSb/v;", "a", "(Landroid/view/View;)LSb/v;", "Landroid/view/ViewGroup;", "parent", "", "index", "c", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "", "b", "(Landroid/view/ViewGroup;)Z", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n implements D {

    /* JADX INFO: compiled from: RNViewConfigurationHelper.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30171a;

        static {
            int[] iArr = new int[EnumC1952f0.values().length];
            try {
                iArr[EnumC1952f0.BOX_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1952f0.BOX_NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1952f0.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1952f0.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f30171a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Sb.D
    public v a(View view) {
        EnumC1952f0 pointerEvents;
        kotlin.jvm.internal.l.g(view, "view");
        if (view instanceof InterfaceC1970o0) {
            pointerEvents = ((InterfaceC1970o0) view).getPointerEvents();
            kotlin.jvm.internal.l.d(pointerEvents);
        } else {
            pointerEvents = EnumC1952f0.AUTO;
        }
        if (!view.isEnabled()) {
            if (pointerEvents == EnumC1952f0.AUTO) {
                return v.BOX_NONE;
            }
            if (pointerEvents == EnumC1952f0.BOX_ONLY) {
                return v.NONE;
            }
        }
        int i10 = a.f30171a[pointerEvents.ordinal()];
        if (i10 == 1) {
            return v.BOX_ONLY;
        }
        if (i10 == 2) {
            return v.BOX_NONE;
        }
        if (i10 == 3) {
            return v.NONE;
        }
        if (i10 == 4) {
            return v.AUTO;
        }
        throw new p262qc.l();
    }

    @Override // Sb.D
    public boolean b(ViewGroup view) {
        kotlin.jvm.internal.l.g(view, "view");
        if (view.getClipChildren()) {
            return true;
        }
        if (view instanceof com.facebook.react.views.scroll.f) {
            if (!kotlin.jvm.internal.l.c(((com.facebook.react.views.scroll.f) view).getOverflow(), "visible")) {
                return true;
            }
        } else if (view instanceof com.facebook.react.views.scroll.e) {
            if (!kotlin.jvm.internal.l.c(((com.facebook.react.views.scroll.e) view).getOverflow(), "visible")) {
                return true;
            }
        } else if (view instanceof com.facebook.react.views.view.g) {
            return kotlin.jvm.internal.l.c(((com.facebook.react.views.view.g) view).getOverflow(), "hidden");
        }
        return false;
    }

    @Override // Sb.D
    public View c(ViewGroup parent, int index) {
        kotlin.jvm.internal.l.g(parent, "parent");
        if (parent instanceof com.facebook.react.views.view.g) {
            View childAt = parent.getChildAt(((com.facebook.react.views.view.g) parent).getZIndexMappedChildIndex(index));
            kotlin.jvm.internal.l.d(childAt);
            return childAt;
        }
        View childAt2 = parent.getChildAt(index);
        kotlin.jvm.internal.l.f(childAt2, "getChildAt(...)");
        return childAt2;
    }
}
