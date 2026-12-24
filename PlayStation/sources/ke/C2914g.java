package ke;

import app.notifee.core.event.NotificationEvent;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;
import ze.C3376h;

/* JADX INFO: renamed from: ke.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CertificatePinner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0003\u000f\u0014\u0016B#\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lke/g;", "", "", "Lke/g$c;", "pins", "Lxe/c;", "certificateChainCleaner", "<init>", "(Ljava/util/Set;Lxe/c;)V", "", "hostname", "", "Ljava/security/cert/Certificate;", "peerCertificates", "Lqc/E;", "a", "(Ljava/lang/String;Ljava/util/List;)V", "Lkotlin/Function0;", "Ljava/security/cert/X509Certificate;", "cleanedPeerCertificatesFn", "b", "(Ljava/lang/String;LFc/a;)V", "c", "(Ljava/lang/String;)Ljava/util/List;", "e", "(Lxe/c;)Lke/g;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/util/Set;", "getPins", "()Ljava/util/Set;", "Lxe/c;", "d", "()Lxe/c;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C2914g {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2914g f38318d = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Set<c> pins;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final xe.c certificateChainCleaner;

    /* JADX INFO: renamed from: ke.g$a */
    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lke/g$a;", "", "<init>", "()V", "Lke/g;", "a", "()Lke/g;", "", "Lke/g$c;", "Ljava/util/List;", "getPins", "()Ljava/util/List;", "pins", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<c> pins = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        public final C2914g a() {
            return new C2914g(C3181o.T0(this.pins), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: ke.g$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lke/g$b;", "", "<init>", "()V", "Ljava/security/cert/X509Certificate;", "Lze/h;", "b", "(Ljava/security/cert/X509Certificate;)Lze/h;", "c", "Ljava/security/cert/Certificate;", "certificate", "", "a", "(Ljava/security/cert/Certificate;)Ljava/lang/String;", "Lke/g;", "DEFAULT", "Lke/g;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Certificate certificate) {
            kotlin.jvm.internal.l.g(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + c((X509Certificate) certificate).b();
        }

        public final C3376h b(X509Certificate x509Certificate) {
            kotlin.jvm.internal.l.g(x509Certificate, "<this>");
            C3376h.Companion companion = C3376h.INSTANCE;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            kotlin.jvm.internal.l.f(encoded, "publicKey.encoded");
            return C3376h.Companion.g(companion, encoded, 0, 0, 3, null).G();
        }

        public final C3376h c(X509Certificate x509Certificate) {
            kotlin.jvm.internal.l.g(x509Certificate, "<this>");
            C3376h.Companion companion = C3376h.INSTANCE;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            kotlin.jvm.internal.l.f(encoded, "publicKey.encoded");
            return C3376h.Companion.g(companion, encoded, 0, 0, 3, null).H();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ke.g$c */
    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017¨\u0006\u0019"}, d2 = {"Lke/g$c;", "", "", "hostname", "", "c", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "getPattern", "pattern", "b", "hashAlgorithm", "Lze/h;", "Lze/h;", "()Lze/h;", "hash", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String pattern;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String hashAlgorithm;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final C3376h hash;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C3376h getHash() {
            return this.hash;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        public final boolean c(String hostname) {
            kotlin.jvm.internal.l.g(hostname, "hostname");
            if (Zd.l.H(this.pattern, "**.", false, 2, null)) {
                int length = this.pattern.length() - 3;
                int length2 = hostname.length() - length;
                if (!Zd.l.w(hostname, hostname.length() - length, this.pattern, 3, length, false, 16, null)) {
                    return false;
                }
                if (length2 != 0 && hostname.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                if (!Zd.l.H(this.pattern, "*.", false, 2, null)) {
                    return kotlin.jvm.internal.l.c(hostname, this.pattern);
                }
                int length3 = this.pattern.length() - 1;
                int length4 = hostname.length() - length3;
                if (!Zd.l.w(hostname, hostname.length() - length3, this.pattern, 1, length3, false, 16, null) || Zd.l.e0(hostname, '.', length4 - 1, false, 4, null) != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return kotlin.jvm.internal.l.c(this.pattern, cVar.pattern) && kotlin.jvm.internal.l.c(this.hashAlgorithm, cVar.hashAlgorithm) && kotlin.jvm.internal.l.c(this.hash, cVar.hash);
        }

        public int hashCode() {
            return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
        }

        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.b();
        }
    }

    /* JADX INFO: renamed from: ke.g$d */
    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/X509Certificate;", "a", "()Ljava/util/List;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class d extends kotlin.jvm.internal.n implements Fc.a<List<? extends X509Certificate>> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ List<Certificate> f38326u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f38327v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(List<? extends Certificate> list, String str) {
            super(0);
            this.f38326u = list;
            this.f38327v = str;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> invoke() {
            List<Certificate> listA;
            xe.c certificateChainCleaner = C2914g.this.getCertificateChainCleaner();
            if (certificateChainCleaner == null || (listA = certificateChainCleaner.a(this.f38326u, this.f38327v)) == null) {
                listA = this.f38326u;
            }
            ArrayList arrayList = new ArrayList(C3181o.w(listA, 10));
            for (Certificate certificate : listA) {
                kotlin.jvm.internal.l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C2914g(Set<c> pins, xe.c cVar) {
        kotlin.jvm.internal.l.g(pins, "pins");
        this.pins = pins;
        this.certificateChainCleaner = cVar;
    }

    public final void a(String hostname, List<? extends Certificate> peerCertificates) {
        kotlin.jvm.internal.l.g(hostname, "hostname");
        kotlin.jvm.internal.l.g(peerCertificates, "peerCertificates");
        b(hostname, new d(peerCertificates, hostname));
    }

    public final void b(String hostname, Fc.a<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.l.g(hostname, "hostname");
        kotlin.jvm.internal.l.g(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List<c> listC = c(hostname);
        if (listC.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listInvoke = cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : listInvoke) {
            C3376h c3376hC = null;
            C3376h c3376hB = null;
            for (c cVar : listC) {
                String hashAlgorithm = cVar.getHashAlgorithm();
                if (kotlin.jvm.internal.l.c(hashAlgorithm, "sha256")) {
                    if (c3376hC == null) {
                        c3376hC = INSTANCE.c(x509Certificate);
                    }
                    if (kotlin.jvm.internal.l.c(cVar.getHash(), c3376hC)) {
                        return;
                    }
                } else {
                    if (!kotlin.jvm.internal.l.c(hashAlgorithm, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + cVar.getHashAlgorithm());
                    }
                    if (c3376hB == null) {
                        c3376hB = INSTANCE.b(x509Certificate);
                    }
                    if (kotlin.jvm.internal.l.c(cVar.getHash(), c3376hB)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listInvoke) {
            sb2.append("\n    ");
            sb2.append(INSTANCE.a(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(":");
        for (c cVar2 : listC) {
            sb2.append("\n    ");
            sb2.append(cVar2);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final List<c> c(String hostname) {
        kotlin.jvm.internal.l.g(hostname, "hostname");
        Set<c> set = this.pins;
        List<c> listL = C3181o.l();
        for (Object obj : set) {
            if (((c) obj).c(hostname)) {
                if (listL.isEmpty()) {
                    listL = new ArrayList<>();
                }
                kotlin.jvm.internal.l.e(listL, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                kotlin.jvm.internal.I.c(listL).add(obj);
            }
        }
        return listL;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final xe.c getCertificateChainCleaner() {
        return this.certificateChainCleaner;
    }

    public final C2914g e(xe.c certificateChainCleaner) {
        kotlin.jvm.internal.l.g(certificateChainCleaner, "certificateChainCleaner");
        return kotlin.jvm.internal.l.c(this.certificateChainCleaner, certificateChainCleaner) ? this : new C2914g(this.pins, certificateChainCleaner);
    }

    public boolean equals(Object other) {
        if (other instanceof C2914g) {
            C2914g c2914g = (C2914g) other;
            if (kotlin.jvm.internal.l.c(c2914g.pins, this.pins) && kotlin.jvm.internal.l.c(c2914g.certificateChainCleaner, this.certificateChainCleaner)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.pins.hashCode()) * 41;
        xe.c cVar = this.certificateChainCleaner;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public /* synthetic */ C2914g(Set set, xe.c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i10 & 2) != 0 ? null : cVar);
    }
}
