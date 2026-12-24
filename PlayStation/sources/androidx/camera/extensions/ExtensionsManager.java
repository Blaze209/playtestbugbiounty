package androidx.camera.extensions;

import androidx.camera.extensions.impl.InitializerImpl;
import p354x.C3236g0;
import p354x.InterfaceC3251p;

/* JADX INFO: loaded from: classes.dex */
public final class ExtensionsManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f15179c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ExtensionsManager f15180d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtensionsAvailability f15181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f15182b;

    /* JADX INFO: renamed from: androidx.camera.extensions.ExtensionsManager$1, reason: invalid class name */
    class AnonymousClass1 implements InitializerImpl.OnExtensionsInitializedCallback {
        final /* synthetic */ InterfaceC3251p val$cameraProvider;
        final /* synthetic */ androidx.concurrent.futures.c.a val$completer;

        AnonymousClass1(androidx.concurrent.futures.c.a aVar, InterfaceC3251p interfaceC3251p) {
            this.val$completer = aVar;
            this.val$cameraProvider = interfaceC3251p;
        }

        public void onFailure(int i10) {
            C3236g0.c("ExtensionsManager", "Failed to initialize extensions");
            this.val$completer.c(ExtensionsManager.a(ExtensionsAvailability.LIBRARY_UNAVAILABLE_ERROR_LOADING, this.val$cameraProvider));
        }

        public void onSuccess() {
            C3236g0.a("ExtensionsManager", "Successfully initialized extensions");
            this.val$completer.c(ExtensionsManager.a(ExtensionsAvailability.LIBRARY_AVAILABLE, this.val$cameraProvider));
        }
    }

    /* JADX INFO: renamed from: androidx.camera.extensions.ExtensionsManager$2, reason: invalid class name */
    class AnonymousClass2 implements InitializerImpl.OnExtensionsDeinitializedCallback {
        final /* synthetic */ androidx.concurrent.futures.c.a val$completer;

        AnonymousClass2(androidx.concurrent.futures.c.a aVar) {
            this.val$completer = aVar;
        }

        public void onFailure(int i10) {
            this.val$completer.f(new Exception("Failed to deinitialize extensions."));
        }

        public void onSuccess() {
            this.val$completer.c(null);
        }
    }

    enum ExtensionsAvailability {
        LIBRARY_AVAILABLE,
        LIBRARY_UNAVAILABLE_ERROR_LOADING,
        LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION,
        NONE
    }

    private ExtensionsManager(ExtensionsAvailability extensionsAvailability, InterfaceC3251p interfaceC3251p) {
        this.f15181a = extensionsAvailability;
        this.f15182b = new b(interfaceC3251p);
    }

    static ExtensionsManager a(ExtensionsAvailability extensionsAvailability, InterfaceC3251p interfaceC3251p) {
        synchronized (f15179c) {
            try {
                ExtensionsManager extensionsManager = f15180d;
                if (extensionsManager != null) {
                    return extensionsManager;
                }
                ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, interfaceC3251p);
                f15180d = extensionsManager2;
                return extensionsManager2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
