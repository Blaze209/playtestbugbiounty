package p101g1;

import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import p037c1.C1774a;
import p069e1.b;

/* JADX INFO: compiled from: SimpleCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements p101g1.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashSet<File> f33772l = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f33773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f33774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f33775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f33776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, ArrayList<g1.a.b>> f33777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Random f33778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f33779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f33781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p101g1.a.C0400a f33783k;

    /* JADX INFO: compiled from: SimpleCache.java */
    class a extends Thread {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f33784q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f33784q = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (r.this) {
                this.f33784q.open();
                r.this.p();
                r.this.f33774b.e();
            }
        }
    }

    public r(File file, d dVar, b bVar) {
        this(file, dVar, bVar, null, false, false);
    }

    private void k(s sVar) {
        this.f33775c.k(sVar.f33732q).a(sVar);
        this.f33781i += sVar.f33734v;
        t(sVar);
    }

    private static void m(File file) throws p101g1.a.C0400a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        p037c1.r.d("SimpleCache", str);
        throw new p101g1.a.C0400a(str);
    }

    private static long n(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    private s o(String str, long j10, long j11) {
        s sVarD;
        j jVarF = this.f33775c.f(str);
        if (jVarF == null) {
            return s.k(str, j10, j11);
        }
        while (true) {
            sVarD = jVarF.d(j10, j11);
            if (!sVarD.f33735w || ((File) C1774a.f(sVarD.f33736x)).length() == sVarD.f33734v) {
                break;
            }
            y();
        }
        return sVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (!this.f33773a.exists()) {
            try {
                m(this.f33773a);
            } catch (p101g1.a.C0400a e10) {
                this.f33783k = e10;
                return;
            }
        }
        File[] fileArrListFiles = this.f33773a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f33773a;
            p037c1.r.d("SimpleCache", str);
            this.f33783k = new p101g1.a.C0400a(str);
            return;
        }
        long jR = r(fileArrListFiles);
        this.f33780h = jR;
        if (jR == -1) {
            try {
                this.f33780h = n(this.f33773a);
            } catch (IOException e11) {
                String str2 = "Failed to create cache UID: " + this.f33773a;
                p037c1.r.e("SimpleCache", str2, e11);
                this.f33783k = new p101g1.a.C0400a(str2, e11);
                return;
            }
        }
        try {
            this.f33775c.l(this.f33780h);
            f fVar = this.f33776d;
            if (fVar != null) {
                fVar.e(this.f33780h);
                Map<String, e> mapB = this.f33776d.b();
                q(this.f33773a, true, fileArrListFiles, mapB);
                this.f33776d.g(mapB.keySet());
            } else {
                q(this.f33773a, true, fileArrListFiles, null);
            }
            this.f33775c.p();
            try {
                this.f33775c.q();
            } catch (IOException e12) {
                p037c1.r.e("SimpleCache", "Storing index file failed", e12);
            }
        } catch (IOException e13) {
            String str3 = "Failed to initialize cache indices: " + this.f33773a;
            p037c1.r.e("SimpleCache", str3, e13);
            this.f33783k = new p101g1.a.C0400a(str3, e13);
        }
    }

    private void q(File file, boolean z10, File[] fileArr, Map<String, e> map) {
        long j10;
        long j11;
        if (fileArr == null || fileArr.length == 0) {
            if (z10) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z10 && name.indexOf(46) == -1) {
                q(file2, false, file2.listFiles(), map);
            } else if (!z10 || (!k.m(name) && !name.endsWith(".uid"))) {
                e eVarRemove = map != null ? map.remove(name) : null;
                if (eVarRemove != null) {
                    j11 = eVarRemove.f33726a;
                    j10 = eVarRemove.f33727b;
                } else {
                    j10 = -9223372036854775807L;
                    j11 = -1;
                }
                s sVarH = s.h(file2, j11, j10, this.f33775c);
                if (sVarH != null) {
                    k(sVarH);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long r(File[] fileArr) {
        int length = fileArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            File file = fileArr[i10];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return w(name);
                } catch (NumberFormatException unused) {
                    p037c1.r.d("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean s(File file) {
        return f33772l.add(file.getAbsoluteFile());
    }

    private void t(s sVar) {
        ArrayList<g1.a.b> arrayList = this.f33777e.get(sVar.f33732q);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).c(this, sVar);
            }
        }
        this.f33774b.c(this, sVar);
    }

    private void u(i iVar) {
        ArrayList<g1.a.b> arrayList = this.f33777e.get(iVar.f33732q);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, iVar);
            }
        }
        this.f33774b.a(this, iVar);
    }

    private void v(s sVar, i iVar) {
        ArrayList<g1.a.b> arrayList = this.f33777e.get(sVar.f33732q);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).d(this, sVar, iVar);
            }
        }
        this.f33774b.d(this, sVar, iVar);
    }

    private static long w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void x(i iVar) {
        j jVarF = this.f33775c.f(iVar.f33732q);
        if (jVarF == null || !jVarF.j(iVar)) {
            return;
        }
        this.f33781i -= iVar.f33734v;
        if (this.f33776d != null) {
            String name = ((File) C1774a.f(iVar.f33736x)).getName();
            try {
                this.f33776d.f(name);
            } catch (IOException unused) {
                p037c1.r.i("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f33775c.n(jVarF.f33739b);
        u(iVar);
    }

    private void y() {
        ArrayList arrayList = new ArrayList();
        Iterator<j> it = this.f33775c.g().iterator();
        while (it.hasNext()) {
            for (s sVar : it.next().e()) {
                if (((File) C1774a.f(sVar.f33736x)).length() != sVar.f33734v) {
                    arrayList.add(sVar);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            x((i) arrayList.get(i10));
        }
    }

    private s z(String str, s sVar) {
        boolean z10;
        if (!this.f33779g) {
            return sVar;
        }
        String name = ((File) C1774a.f(sVar.f33736x)).getName();
        long j10 = sVar.f33734v;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f33776d;
        if (fVar != null) {
            try {
                fVar.h(name, j10, jCurrentTimeMillis);
            } catch (IOException unused) {
                p037c1.r.i("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        s sVarK = ((j) C1774a.f(this.f33775c.f(str))).k(sVar, jCurrentTimeMillis, z10);
        v(sVar, sVarK);
        return sVarK;
    }

    @Override // p101g1.a
    public synchronized File a(String str, long j10, long j11) {
        j jVarF;
        File file;
        try {
            C1774a.h(!this.f33782j);
            l();
            jVarF = this.f33775c.f(str);
            C1774a.f(jVarF);
            C1774a.h(jVarF.g(j10, j11));
            if (!this.f33773a.exists()) {
                m(this.f33773a);
                y();
            }
            this.f33774b.b(this, str, j10, j11);
            file = new File(this.f33773a, Integer.toString(this.f33778f.nextInt(10)));
            if (!file.exists()) {
                m(file);
            }
        } catch (Throwable th) {
            throw th;
        }
        return s.m(file, jVarF.f33738a, j10, System.currentTimeMillis());
    }

    @Override // p101g1.a
    public synchronized void b(i iVar) {
        C1774a.h(!this.f33782j);
        x(iVar);
    }

    @Override // p101g1.a
    public synchronized l c(String str) {
        C1774a.h(!this.f33782j);
        return this.f33775c.h(str);
    }

    @Override // p101g1.a
    public synchronized void d(i iVar) {
        C1774a.h(!this.f33782j);
        j jVar = (j) C1774a.f(this.f33775c.f(iVar.f33732q));
        jVar.l(iVar.f33733u);
        this.f33775c.n(jVar.f33739b);
        notifyAll();
    }

    @Override // p101g1.a
    public synchronized i e(String str, long j10, long j11) {
        C1774a.h(!this.f33782j);
        l();
        s sVarO = o(str, j10, j11);
        if (sVarO.f33735w) {
            return z(str, sVarO);
        }
        if (this.f33775c.k(str).i(j10, sVarO.f33734v)) {
            return sVarO;
        }
        return null;
    }

    @Override // p101g1.a
    public synchronized i f(String str, long j10, long j11) {
        i iVarE;
        C1774a.h(!this.f33782j);
        l();
        while (true) {
            iVarE = e(str, j10, j11);
            if (iVarE == null) {
                wait();
            }
        }
        return iVarE;
    }

    @Override // p101g1.a
    public synchronized void g(String str, m mVar) {
        C1774a.h(!this.f33782j);
        l();
        this.f33775c.d(str, mVar);
        try {
            this.f33775c.q();
        } catch (IOException e10) {
            throw new p101g1.a.C0400a(e10);
        }
    }

    @Override // p101g1.a
    public synchronized void h(File file, long j10) {
        C1774a.h(!this.f33782j);
        if (file.exists()) {
            if (j10 == 0) {
                file.delete();
                return;
            }
            s sVar = (s) C1774a.f(s.j(file, j10, this.f33775c));
            j jVar = (j) C1774a.f(this.f33775c.f(sVar.f33732q));
            C1774a.h(jVar.g(sVar.f33733u, sVar.f33734v));
            long jB = l.b(jVar.c());
            if (jB != -1) {
                C1774a.h(sVar.f33733u + sVar.f33734v <= jB);
            }
            if (this.f33776d == null) {
                k(sVar);
                this.f33775c.q();
                notifyAll();
                return;
            }
            try {
                this.f33776d.h(file.getName(), sVar.f33734v, sVar.f33737y);
                k(sVar);
                try {
                    this.f33775c.q();
                    notifyAll();
                    return;
                } catch (IOException e10) {
                    throw new p101g1.a.C0400a(e10);
                }
            } catch (IOException e11) {
                throw new p101g1.a.C0400a(e11);
            }
            throw th;
        }
    }

    public synchronized void l() {
        p101g1.a.C0400a c0400a = this.f33783k;
        if (c0400a != null) {
            throw c0400a;
        }
    }

    public r(File file, d dVar, b bVar, byte[] bArr, boolean z10, boolean z11) {
        this(file, dVar, new k(bVar, file, bArr, z10, z11), (bVar == null || z11) ? null : new f(bVar));
    }

    r(File file, d dVar, k kVar, f fVar) {
        if (s(file)) {
            this.f33773a = file;
            this.f33774b = dVar;
            this.f33775c = kVar;
            this.f33776d = fVar;
            this.f33777e = new HashMap<>();
            this.f33778f = new Random();
            this.f33779g = dVar.f();
            this.f33780h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
