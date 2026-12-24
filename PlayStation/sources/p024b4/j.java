package p024b4;

import X3.f;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p284s4.g;
import p284s4.k;
import p299t4.c;
import p340w0.d;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<f, String> f21896a = new g<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d<b> f21897b = p299t4.a.d(10, new a());

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements t4.a.d<b> {
        a() {
        }

        @Override // t4.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements t4.a.f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final MessageDigest f21899q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final c f21900u = c.a();

        b(MessageDigest messageDigest) {
            this.f21899q = messageDigest;
        }

        @Override // t4.a.f
        public c f() {
            return this.f21900u;
        }
    }

    private String a(f fVar) {
        b bVar = (b) p284s4.j.d(this.f21897b.b());
        try {
            fVar.a(bVar.f21899q);
            return k.w(bVar.f21899q.digest());
        } finally {
            this.f21897b.a(bVar);
        }
    }

    public String b(f fVar) {
        String strG;
        synchronized (this.f21896a) {
            strG = this.f21896a.g(fVar);
        }
        if (strG == null) {
            strG = a(fVar);
        }
        synchronized (this.f21896a) {
            this.f21896a.k(fVar, strG);
        }
        return strG;
    }
}
