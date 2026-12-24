package p296t1;

import Q1.b;
import U1.h;
import W1.c;
import Z0.C1276u;

/* JADX INFO: compiled from: MetadataDecoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f46576a = new C0535a();

    /* JADX INFO: renamed from: t1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MetadataDecoderFactory.java */
    class C0535a implements a {
        C0535a() {
        }

        @Override // p296t1.a
        public boolean b(C1276u c1276u) {
            String str = c1276u.f12337n;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // p296t1.a
        public P1.a c(C1276u c1276u) {
            String str = c1276u.f12337n;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new b();
                    case "application/x-icy":
                        return new T1.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new R1.b();
                    case "application/x-scte35":
                        return new c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean b(C1276u c1276u);

    P1.a c(C1276u c1276u);
}
