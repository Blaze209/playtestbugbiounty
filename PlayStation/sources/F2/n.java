package F2;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* JADX INFO: compiled from: WebMessagePortImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends E2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebMessagePortBoundaryInterface f2261a;

    public n(InvocationHandler invocationHandler) {
        this.f2261a = (WebMessagePortBoundaryInterface) Ce.a.a(WebMessagePortBoundaryInterface.class, invocationHandler);
    }
}
