package p071e3;

import V2.Extras;
import V2.m;
import kotlin.Metadata;
import p133i3.Options;

/* JADX INFO: compiled from: imageRequests.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0003\"\u0015\u0010\r\u001a\u00020\u0001*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\f\"\u0015\u0010\u000f\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000e\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\b*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0010¨\u0006\u0012"}, d2 = {"LV2/l$c;", "", "a", "LV2/l$c;", "httpMethodKey", "Le3/n;", "b", "httpHeadersKey", "Le3/p;", "c", "httpBodyKey", "Li3/n;", "(Li3/n;)Ljava/lang/String;", "httpMethod", "(Li3/n;)Le3/n;", "httpHeaders", "(Li3/n;)Le3/p;", "httpBody", "coil-network-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Extras.c<String> f31908a = new Extras.c<>("GET");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<NetworkHeaders> f31909b = new Extras.c<>(NetworkHeaders.f31953c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Extras.c<p> f31910c = new Extras.c<>(null);

    public static final p a(Options options) {
        return (p) m.b(options, f31910c);
    }

    public static final NetworkHeaders b(Options options) {
        return (NetworkHeaders) m.b(options, f31909b);
    }

    public static final String c(Options options) {
        return (String) m.b(options, f31908a);
    }
}
