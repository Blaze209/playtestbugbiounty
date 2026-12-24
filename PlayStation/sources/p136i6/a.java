package p136i6;

import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import ke.B;
import ke.D;
import ke.E;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import ke.t;
import ke.z;

/* JADX INFO: compiled from: InspectorNetworkHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static z f36996a;

    /* JADX INFO: renamed from: i6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InspectorNetworkHelper.java */
    class C0418a implements InterfaceC2913f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InspectorNetworkRequestListener f36997q;

        C0418a(InspectorNetworkRequestListener inspectorNetworkRequestListener) {
            this.f36997q = inspectorNetworkRequestListener;
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e interfaceC2912e, D d10) {
            t headers = d10.getHeaders();
            HashMap map = new HashMap();
            for (String str : headers.m()) {
                map.put(str, headers.b(str));
            }
            this.f36997q.onHeaders(d10.getCode(), map);
            try {
                E body = d10.getBody();
                if (body != null) {
                    try {
                        InputStream inputStreamB = body.b();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            try {
                                int i10 = inputStreamB.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                this.f36997q.onData(new String(bArr, 0, i10));
                            } catch (Throwable th) {
                                inputStreamB.close();
                                throw th;
                            }
                        }
                        inputStreamB.close();
                    } catch (Throwable th2) {
                        if (body != null) {
                            try {
                                body.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                this.f36997q.onCompletion();
                if (body != null) {
                    body.close();
                }
            } catch (IOException e10) {
                this.f36997q.onError(e10.getMessage());
            }
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e interfaceC2912e, IOException iOException) {
            if (interfaceC2912e.getCanceled()) {
                return;
            }
            this.f36997q.onError(iOException.getMessage());
        }
    }

    public static void a(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        if (f36996a == null) {
            z.a aVar = new z.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f36996a = aVar.f(10L, timeUnit).W(10L, timeUnit).S(0L, TimeUnit.MINUTES).c();
        }
        try {
            f36996a.a(new B.a().l(str).b()).D(new C0418a(inspectorNetworkRequestListener));
        } catch (IllegalArgumentException unused) {
            inspectorNetworkRequestListener.onError("Not a valid URL: " + str);
        }
    }
}
