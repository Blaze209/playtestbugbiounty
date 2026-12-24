package Gb;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NpHttpMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d> f3435a = new ArrayList();

    /* JADX INFO: compiled from: NpHttpMessage.java */
    private static class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3436c;

        public a(String str, String str2, long j10) {
            super(str, str2);
            this.f3436c = j10;
        }

        public long c() {
            return this.f3436c;
        }
    }

    public void b(d dVar) {
        this.f3435a.add(dVar);
    }

    public void c(String str, String str2) {
        this.f3435a.add(new d(str, str2));
    }

    public void d(String str, String str2, long j10) {
        this.f3435a.add(new a(str, str2, j10));
    }

    public List<d> e() {
        return new ArrayList(this.f3435a);
    }

    public d f(String str) {
        for (d dVar : this.f3435a) {
            if (dVar.a().equalsIgnoreCase(str)) {
                return dVar;
            }
        }
        return null;
    }

    public long g(String str, long j10) {
        d dVarF = f(str);
        return dVarF instanceof a ? ((a) dVarF).c() : j10;
    }

    final void a() {
    }
}
