package Xd;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: addToStdlib.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<Fc.a<?>, Object> f10925a = new ConcurrentHashMap<>();

    public static final Void a(String message) {
        l.g(message, "message");
        throw new IllegalStateException(message.toString());
    }

    public static /* synthetic */ Void b(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "should not be called";
        }
        return a(str);
    }
}
