package Yb;

import com.playstation.ssowebview.SsoWebViewManager;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.n;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: EventHelpers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0003\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0004j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00050\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LXb/c;", "event", "Lqc/n;", "", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "a", "(LXb/c;)Lqc/n;", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    public static final n<String, HashMap<String, String>> a(Xb.c event) {
        l.g(event, "event");
        return t.a(event.getEventName(), I.j(t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, event.a())));
    }
}
