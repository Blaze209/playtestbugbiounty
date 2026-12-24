package W4;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: NoopPrinter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\b\"\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LW4/a;", "LW4/b;", "<init>", "()V", "LV4/a;", "tag", "", "message", "", "", "args", "Lqc/E;", "b", "(LV4/a;Ljava/lang/String;[Ljava/lang/Object;)V", "c", "(LV4/a;Ljava/lang/String;)V", "", "a", "(LV4/a;)Z", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10274a = new a();

    private a() {
    }

    @Override // W4.b
    public boolean a(V4.a tag) {
        l.g(tag, "tag");
        return false;
    }

    @Override // W4.b
    public void b(V4.a tag, String message, Object... args) {
        l.g(tag, "tag");
        l.g(message, "message");
        l.g(args, "args");
    }

    @Override // W4.b
    public void c(V4.a tag, String message) {
        l.g(tag, "tag");
        l.g(message, "message");
    }
}
