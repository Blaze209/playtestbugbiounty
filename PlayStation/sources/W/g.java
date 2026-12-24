package W;

import U.AbstractC1126u;
import U.C1123q;
import U.C1125t;
import U.r;
import android.net.Uri;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OutputStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"LW/g;", "LW/f;", "LU/u;", "outputOptions", "<init>", "(LU/u;)V", "", "a", "()J", "LU/u;", "b", "camera-video_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class g implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f10181b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1126u outputOptions;

    /* JADX INFO: compiled from: OutputStorageImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LW/g$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-video_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g(AbstractC1126u outputOptions) {
        l.g(outputOptions, "outputOptions");
        this.outputOptions = outputOptions;
    }

    @Override // W.f
    public long a() {
        AbstractC1126u abstractC1126u = this.outputOptions;
        if (abstractC1126u instanceof r) {
            String path = ((r) abstractC1126u).d().getPath();
            l.f(path, "outputOptions.file.path");
            return p036c0.e.c(path);
        }
        if (abstractC1126u instanceof C1125t) {
            Uri uriD = ((C1125t) abstractC1126u).d();
            l.f(uriD, "outputOptions.collectionUri");
            return p036c0.e.d(uriD);
        }
        if (abstractC1126u instanceof C1123q) {
            return Long.MAX_VALUE;
        }
        throw new AssertionError("Unknown OutputOptions: " + this.outputOptions);
    }
}
