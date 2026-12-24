package com.swmansion.gesturehandler.react;

import Sb.C1069d;
import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: RNGestureHandlerRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0003J!\u0010\u0019\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001e\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R$\u0010$\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00180\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 ¨\u0006%"}, d2 = {"Lcom/swmansion/gesturehandler/react/h;", "LSb/j;", "<init>", "()V", "", "viewTag", "LSb/d;", "handler", "Lqc/E;", "k", "(ILSb/d;)V", "d", "(LSb/d;)V", "j", "handlerTag", "h", "(I)LSb/d;", "actionType", "", "c", "(III)Z", "g", "(I)V", "f", "Ljava/util/ArrayList;", "i", "(I)Ljava/util/ArrayList;", "Landroid/view/View;", "view", "a", "(Landroid/view/View;)Ljava/util/ArrayList;", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "handlers", "b", "attachedTo", "handlersForView", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements Sb.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<C1069d<?>> handlers = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<Integer> attachedTo = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<ArrayList<C1069d<?>>> handlersForView = new SparseArray<>();

    private final synchronized void d(final C1069d<?> handler) {
        try {
            Integer num = this.attachedTo.get(handler.getTag());
            if (num != null) {
                this.attachedTo.remove(handler.getTag());
                ArrayList<C1069d<?>> arrayList = this.handlersForView.get(num.intValue());
                if (arrayList != null) {
                    synchronized (arrayList) {
                        arrayList.remove(handler);
                    }
                    if (arrayList.size() == 0) {
                        this.handlersForView.remove(num.intValue());
                    }
                }
            }
            if (handler.getView() != null) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.e(handler);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(C1069d c1069d) {
        c1069d.o();
    }

    private final synchronized void k(int viewTag, C1069d<?> handler) {
        try {
            if (this.attachedTo.get(handler.getTag()) != null) {
                throw new IllegalStateException(("Handler " + handler + " already attached").toString());
            }
            this.attachedTo.put(handler.getTag(), Integer.valueOf(viewTag));
            ArrayList<C1069d<?>> arrayList = this.handlersForView.get(viewTag);
            if (arrayList == null) {
                ArrayList<C1069d<?>> arrayList2 = new ArrayList<>(1);
                arrayList2.add(handler);
                this.handlersForView.put(viewTag, arrayList2);
            } else {
                synchronized (arrayList) {
                    arrayList.add(handler);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // Sb.j
    public synchronized ArrayList<C1069d<?>> a(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        return i(view.getId());
    }

    public final synchronized boolean c(int handlerTag, int viewTag, int actionType) {
        boolean z10;
        C1069d<?> c1069d = this.handlers.get(handlerTag);
        if (c1069d != null) {
            d(c1069d);
            c1069d.r0(actionType);
            k(viewTag, c1069d);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10;
    }

    public final synchronized void f() {
        this.handlers.clear();
        this.attachedTo.clear();
        this.handlersForView.clear();
    }

    public final synchronized void g(int handlerTag) {
        C1069d<?> c1069d = this.handlers.get(handlerTag);
        if (c1069d != null) {
            d(c1069d);
            this.handlers.remove(handlerTag);
        }
    }

    public final synchronized C1069d<?> h(int handlerTag) {
        return this.handlers.get(handlerTag);
    }

    public final synchronized ArrayList<C1069d<?>> i(int viewTag) {
        return this.handlersForView.get(viewTag);
    }

    public final synchronized void j(C1069d<?> handler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        this.handlers.put(handler.getTag(), handler);
    }
}
