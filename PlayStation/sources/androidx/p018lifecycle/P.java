package androidx.p018lifecycle;

import V0.c;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ViewModel.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0003J\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\r*\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/P;", "", "<init>", "()V", "Lqc/E;", "d", "b", "", "key", "Ljava/lang/AutoCloseable;", "closeable", "a", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "T", "c", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "LV0/c;", "LV0/c;", "impl", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public abstract class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c impl = new c();

    public final void a(String key, AutoCloseable closeable) {
        l.g(key, "key");
        l.g(closeable, "closeable");
        c cVar = this.impl;
        if (cVar != null) {
            cVar.d(key, closeable);
        }
    }

    public final void b() {
        c cVar = this.impl;
        if (cVar != null) {
            cVar.e();
        }
        d();
    }

    public final <T extends AutoCloseable> T c(String key) {
        l.g(key, "key");
        c cVar = this.impl;
        if (cVar != null) {
            return (T) cVar.g(key);
        }
        return null;
    }

    protected void d() {
    }
}
