package F0;

import B0.AbstractC0661b;
import B0.C0664e;
import B0.C0666g;
import B0.f0;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: FrameworkImplHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"LF0/b;", "", "a", "credentials_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F0.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FrameworkImplHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LF0/b$a;", "", "<init>", "()V", "LB0/b;", "request", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "a", "(LB0/b;Landroid/content/Context;)Landroid/os/Bundle;", "credentials_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle a(AbstractC0661b request, Context context) {
            int i10;
            l.g(request, "request");
            l.g(context, "context");
            Bundle credentialData = request.getCredentialData();
            Bundle bundleA = request.getDisplayInfo().a();
            if (request instanceof C0664e) {
                i10 = f0.f690c;
            } else {
                i10 = request instanceof C0666g ? f0.f689b : f0.f688a;
            }
            bundleA.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, i10));
            credentialData.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundleA);
            return credentialData;
        }

        private Companion() {
        }
    }
}
