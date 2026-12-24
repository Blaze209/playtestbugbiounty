package com.playstation.psmobilerncontrollerfocus;

import android.os.Handler;
import android.os.Looper;
import com.playstation.psmobilerncontrollerfocus.f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.C3181o;

/* JADX INFO: compiled from: PSMFocusTree.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00150\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001bR(\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"¨\u0006$"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/f;", "", "<init>", "()V", "Lcom/playstation/psmobilerncontrollerfocus/g;", "view", "", "fullPathOverride", "Lqc/E;", "b", "(Lcom/playstation/psmobilerncontrollerfocus/g;Ljava/lang/String;)V", "j", "(Lcom/playstation/psmobilerncontrollerfocus/g;)V", "newPath", "k", "path", "h", "(Ljava/lang/String;)Lcom/playstation/psmobilerncontrollerfocus/g;", "f", "g", "()Ljava/lang/String;", "", "e", "(Ljava/lang/String;)Ljava/util/List;", "i", "(Ljava/lang/String;)Ljava/lang/String;", "", "Ljava/util/Map;", "registry", "c", "children", "d", "parents", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainThreadHandler", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f29582a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static Map<String, List<g>> registry = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static Map<String, List<String>> children = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static Map<String, String> parents = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final Handler mainThreadHandler = new Handler(Looper.getMainLooper());

    private f() {
    }

    public static /* synthetic */ void c(f fVar, g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        fVar.b(gVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(g gVar) {
        PSMFocusManager pSMFocusManagerA;
        PSMFocusManager.Companion bVar = PSMFocusManager.INSTANCE;
        PSMFocusManager pSMFocusManagerA2 = bVar.a();
        if (pSMFocusManagerA2 != null && pSMFocusManagerA2.getFocusEnabled() && (pSMFocusManagerA = bVar.a()) != null && pSMFocusManagerA.getHasController()) {
            e eVar = e.f29567a;
            String strT = eVar.t();
            if (strT == null) {
                strT = "";
            }
            gVar.q(strT, eVar.p());
        }
        d.f(d.f29561a, gVar, null, 2, null);
    }

    public final void b(final g view, String fullPathOverride) {
        l.g(view, "view");
        if (fullPathOverride == null) {
            fullPathOverride = view.getFullPath();
        }
        String str = fullPathOverride;
        if (str.length() == 0) {
            return;
        }
        synchronized (registry) {
            try {
                List<g> list = registry.get(str);
                if (list == null) {
                    registry.put(str, C3181o.r(view));
                } else {
                    if (list.contains(view)) {
                        return;
                    }
                    list.add(view);
                    if (list.size() > 1) {
                        C3181o.H0(list);
                    }
                }
                String parentPath = view.getParentPath();
                parents.put(str, parentPath);
                List<String> list2 = children.get(parentPath);
                if (list2 == null) {
                    children.put(parentPath, C3181o.r(str));
                } else if (!list2.contains(str)) {
                    list2.add(str);
                }
                E e10 = E.f45250a;
                e eVar = e.f29567a;
                if (l.c(str, eVar.p())) {
                    if (view.getFocusChild()) {
                        e.G(eVar, view.getDefaultChild(), str, false, 4, null);
                    } else {
                        mainThreadHandler.post(new Runnable() { // from class: va.o
                            @Override // java.lang.Runnable
                            public final void run() {
                                f.d(view);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<String> e(String path) {
        return children.get(path);
    }

    public final g f(String path) {
        return h(path);
    }

    public final String g() {
        return (String) C3181o.h0(registry.keySet());
    }

    public final g h(String path) {
        List<g> list = registry.get(path);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public final String i(String path) {
        return parents.get(path);
    }

    public final void j(g view) {
        l.g(view, "view");
        String fullPath = view.getFullPath();
        if (fullPath.length() == 0) {
            return;
        }
        synchronized (registry) {
            try {
                List<g> list = registry.get(fullPath);
                if (list != null && list.contains(view)) {
                    list.remove(view);
                    if (list.isEmpty()) {
                        registry.remove(fullPath);
                        parents.remove(fullPath);
                        List<String> list2 = children.get(view.getParentPath());
                        if (list2 != null) {
                            list2.remove(fullPath);
                        }
                    }
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(g view, String newPath) {
        l.g(view, "view");
        l.g(newPath, "newPath");
        j(view);
        b(view, newPath);
    }
}
