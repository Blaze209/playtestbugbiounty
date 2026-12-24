package F2;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: WebMessageAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements WebMessageBoundaryInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f2259a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    private static E2.c[] a(InvocationHandler[] invocationHandlerArr) {
        E2.c[] cVarArr = new E2.c[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            cVarArr[i10] = new n(invocationHandlerArr[i10]);
        }
        return cVarArr;
    }

    public static E2.b b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        E2.c[] cVarArrA = a(webMessageBoundaryInterface.getPorts());
        if (!q.f2265C.d()) {
            return new E2.b(webMessageBoundaryInterface.getData(), cVarArrA);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) Ce.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new E2.b(webMessagePayloadBoundaryInterface.getAsString(), cVarArrA);
        }
        if (type != 1) {
            return null;
        }
        return new E2.b(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), cVarArrA);
    }
}
