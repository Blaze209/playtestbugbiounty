package p101g1;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import p037c1.C1774a;
import p037c1.r;

/* JADX INFO: compiled from: CachedContent.java */
/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet<s> f33740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<a> f33741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f33742e;

    /* JADX INFO: compiled from: CachedContent.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f33743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f33744b;

        public a(long j10, long j11) {
            this.f33743a = j10;
            this.f33744b = j11;
        }

        public boolean a(long j10, long j11) {
            long j12 = this.f33744b;
            if (j12 == -1) {
                return j10 >= this.f33743a;
            }
            if (j11 == -1) {
                return false;
            }
            long j13 = this.f33743a;
            return j13 <= j10 && j10 + j11 <= j13 + j12;
        }

        public boolean b(long j10, long j11) {
            long j12 = this.f33743a;
            if (j12 > j10) {
                return j11 == -1 || j10 + j11 > j12;
            }
            long j13 = this.f33744b;
            return j13 == -1 || j12 + j13 > j10;
        }
    }

    public j(int i10, String str) {
        this(i10, str, n.f33765c);
    }

    public void a(s sVar) {
        this.f33740c.add(sVar);
    }

    public boolean b(m mVar) {
        n nVar = this.f33742e;
        n nVarG = nVar.g(mVar);
        this.f33742e = nVarG;
        return !nVarG.equals(nVar);
    }

    public n c() {
        return this.f33742e;
    }

    public s d(long j10, long j11) {
        s sVarL = s.l(this.f33739b, j10);
        s sVarFloor = this.f33740c.floor(sVarL);
        if (sVarFloor != null && sVarFloor.f33733u + sVarFloor.f33734v > j10) {
            return sVarFloor;
        }
        s sVarCeiling = this.f33740c.ceiling(sVarL);
        if (sVarCeiling != null) {
            long j12 = sVarCeiling.f33733u - j10;
            j11 = j11 == -1 ? j12 : Math.min(j12, j11);
        }
        return s.k(this.f33739b, j10, j11);
    }

    public TreeSet<s> e() {
        return this.f33740c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f33738a == jVar.f33738a && this.f33739b.equals(jVar.f33739b) && this.f33740c.equals(jVar.f33740c) && this.f33742e.equals(jVar.f33742e);
    }

    public boolean f() {
        return this.f33740c.isEmpty();
    }

    public boolean g(long j10, long j11) {
        for (int i10 = 0; i10 < this.f33741d.size(); i10++) {
            if (this.f33741d.get(i10).a(j10, j11)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.f33741d.isEmpty();
    }

    public int hashCode() {
        return (((this.f33738a * 31) + this.f33739b.hashCode()) * 31) + this.f33742e.hashCode();
    }

    public boolean i(long j10, long j11) {
        for (int i10 = 0; i10 < this.f33741d.size(); i10++) {
            if (this.f33741d.get(i10).b(j10, j11)) {
                return false;
            }
        }
        this.f33741d.add(new a(j10, j11));
        return true;
    }

    public boolean j(i iVar) {
        if (!this.f33740c.remove(iVar)) {
            return false;
        }
        File file = iVar.f33736x;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public s k(s sVar, long j10, boolean z10) {
        C1774a.h(this.f33740c.remove(sVar));
        File file = (File) C1774a.f(sVar.f33736x);
        if (z10) {
            File fileM = s.m((File) C1774a.f(file.getParentFile()), this.f33738a, sVar.f33733u, j10);
            if (file.renameTo(fileM)) {
                file = fileM;
            } else {
                r.i("CachedContent", "Failed to rename " + file + " to " + fileM);
            }
        }
        s sVarF = sVar.f(file, j10);
        this.f33740c.add(sVarF);
        return sVarF;
    }

    public void l(long j10) {
        for (int i10 = 0; i10 < this.f33741d.size(); i10++) {
            if (this.f33741d.get(i10).f33743a == j10) {
                this.f33741d.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public j(int i10, String str, n nVar) {
        this.f33738a = i10;
        this.f33739b = str;
        this.f33742e = nVar;
        this.f33740c = new TreeSet<>();
        this.f33741d = new ArrayList<>();
    }
}
