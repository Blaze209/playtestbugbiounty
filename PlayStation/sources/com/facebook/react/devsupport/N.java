package com.facebook.react.devsupport;

import java.io.IOException;
import java.util.Locale;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;

/* JADX INFO: compiled from: PackagerStatusCheck.java */
/* JADX INFO: loaded from: classes2.dex */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ke.z f24580a;

    /* JADX INFO: compiled from: PackagerStatusCheck.java */
    class a implements InterfaceC2913f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p151j6.g f24581q;

        a(p151j6.g gVar) {
            this.f24581q = gVar;
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e interfaceC2912e, ke.D d10) throws IOException {
            if (!d10.h1()) {
                M4.a.m("ReactNative", "Got non-success http code from packager when requesting status: " + d10.getCode());
                this.f24581q.a(false);
                return;
            }
            ke.E body = d10.getBody();
            if (body == null) {
                M4.a.m("ReactNative", "Got null body response from packager when requesting status");
                this.f24581q.a(false);
                return;
            }
            String strI = body.I();
            if ("packager-status:running".equals(strI)) {
                this.f24581q.a(true);
                return;
            }
            M4.a.m("ReactNative", "Got unexpected response from packager when requesting status: " + strI);
            this.f24581q.a(false);
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e interfaceC2912e, IOException iOException) {
            M4.a.J("ReactNative", "The packager does not seem to be running as we got an IOException requesting its status: " + iOException.getMessage());
            this.f24581q.a(false);
        }
    }

    public N(ke.z zVar) {
        this.f24580a = zVar;
    }

    private static String a(String str) {
        return String.format(Locale.US, "http://%s/status", str);
    }

    public void b(String str, p151j6.g gVar) {
        this.f24580a.a(new ke.B.a().l(a(str)).b()).D(new a(gVar));
    }
}
