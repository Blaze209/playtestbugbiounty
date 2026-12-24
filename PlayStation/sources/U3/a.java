package U3;

import android.annotation.TargetApi;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Writer f9416B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f9418D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final File f9422q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final File f9423u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final File f9424v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final File f9425w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f9426x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f9427y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f9428z;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f9415A = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final LinkedHashMap<String, d> f9417C = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f9419E = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final ThreadPoolExecutor f9420F = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Callable<Void> f9421G = new CallableC0133a();

    /* JADX INFO: renamed from: U3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0133a implements Callable<Void> {
        CallableC0133a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                try {
                    if (a.this.f9416B == null) {
                        return null;
                    }
                    a.this.w1();
                    if (a.this.T0()) {
                        a.this.n1();
                        a.this.f9418D = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0133a callableC0133a) {
            this();
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f9430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f9431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9432c;

        /* synthetic */ c(a aVar, d dVar, CallableC0133a callableC0133a) {
            this(dVar);
        }

        public void a() {
            a.this.e0(this, false);
        }

        public void b() {
            if (this.f9432c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            a.this.e0(this, true);
            this.f9432c = true;
        }

        public File f(int i10) {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f9430a.f9439f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f9430a.f9438e) {
                        this.f9431b[i10] = true;
                    }
                    fileK = this.f9430a.k(i10);
                    a.this.f9422q.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f9430a = dVar;
            this.f9431b = dVar.f9438e ? null : new boolean[a.this.f9428z];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f9435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f9436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f9437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f9439f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f9440g;

        /* synthetic */ d(a aVar, String str, CallableC0133a callableC0133a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f9428z) {
                throw m(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f9435b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i10) {
            return this.f9436c[i10];
        }

        public File k(int i10) {
            return this.f9437d[i10];
        }

        public String l() {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f9435b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f9434a = str;
            this.f9435b = new long[a.this.f9428z];
            this.f9436c = new File[a.this.f9428z];
            this.f9437d = new File[a.this.f9428z];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < a.this.f9428z; i10++) {
                sb2.append(i10);
                this.f9436c[i10] = new File(a.this.f9422q, sb2.toString());
                sb2.append(".tmp");
                this.f9437d[i10] = new File(a.this.f9422q, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f9443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f9444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f9445d;

        /* synthetic */ e(a aVar, String str, long j10, File[] fileArr, long[] jArr, CallableC0133a callableC0133a) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f9445d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f9442a = str;
            this.f9443b = j10;
            this.f9445d = fileArr;
            this.f9444c = jArr;
        }
    }

    private a(File file, int i10, int i11, long j10) {
        this.f9422q = file;
        this.f9426x = i10;
        this.f9423u = new File(file, "journal");
        this.f9424v = new File(file, "journal.tmp");
        this.f9425w = new File(file, "journal.bkp");
        this.f9428z = i11;
        this.f9427y = j10;
    }

    @TargetApi(26)
    private static void B0(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    private void T() {
        if (this.f9416B == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean T0() {
        int i10 = this.f9418D;
        return i10 >= 2000 && i10 >= this.f9417C.size();
    }

    public static a V0(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                u1(file2, file3, false);
            }
        }
        a aVar = new a(file, i10, i11, j10);
        if (aVar.f9423u.exists()) {
            try {
                aVar.b1();
                aVar.Y0();
                return aVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                aVar.i0();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i10, i11, j10);
        aVar2.n1();
        return aVar2;
    }

    private void Y0() throws IOException {
        j0(this.f9424v);
        Iterator<d> it = this.f9417C.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i10 = 0;
            if (next.f9439f == null) {
                while (i10 < this.f9428z) {
                    this.f9415A += next.f9435b[i10];
                    i10++;
                }
            } else {
                next.f9439f = null;
                while (i10 < this.f9428z) {
                    j0(next.j(i10));
                    j0(next.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    @TargetApi(26)
    private static void b0(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    private void b1() {
        U3.b bVar = new U3.b(new FileInputStream(this.f9423u), U3.c.f9453a);
        try {
            String strT = bVar.t();
            String strT2 = bVar.t();
            String strT3 = bVar.t();
            String strT4 = bVar.t();
            String strT5 = bVar.t();
            if (!"libcore.io.DiskLruCache".equals(strT) || !"1".equals(strT2) || !Integer.toString(this.f9426x).equals(strT3) || !Integer.toString(this.f9428z).equals(strT4) || !"".equals(strT5)) {
                throw new IOException("unexpected journal header: [" + strT + ", " + strT2 + ", " + strT4 + ", " + strT5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    d1(bVar.t());
                    i10++;
                } catch (EOFException unused) {
                    this.f9418D = i10 - this.f9417C.size();
                    if (bVar.p()) {
                        n1();
                    } else {
                        this.f9416B = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f9423u, true), U3.c.f9453a));
                    }
                    U3.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            U3.c.a(bVar);
            throw th;
        }
    }

    private void d1(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f9417C.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = this.f9417C.get(strSubstring);
        CallableC0133a callableC0133a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0133a);
            this.f9417C.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f9438e = true;
            dVar.f9439f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f9439f = new c(this, dVar, callableC0133a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e0(c cVar, boolean z10) {
        d dVar = cVar.f9430a;
        if (dVar.f9439f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f9438e) {
            for (int i10 = 0; i10 < this.f9428z; i10++) {
                if (!cVar.f9431b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.k(i10).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f9428z; i11++) {
            File fileK = dVar.k(i11);
            if (!z10) {
                j0(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i11);
                fileK.renameTo(fileJ);
                long j10 = dVar.f9435b[i11];
                long length = fileJ.length();
                dVar.f9435b[i11] = length;
                this.f9415A = (this.f9415A - j10) + length;
            }
        }
        this.f9418D++;
        dVar.f9439f = null;
        if (dVar.f9438e || z10) {
            dVar.f9438e = true;
            this.f9416B.append((CharSequence) "CLEAN");
            this.f9416B.append(' ');
            this.f9416B.append((CharSequence) dVar.f9434a);
            this.f9416B.append((CharSequence) dVar.l());
            this.f9416B.append('\n');
            if (z10) {
                long j11 = this.f9419E;
                this.f9419E = 1 + j11;
                dVar.f9440g = j11;
            }
        } else {
            this.f9417C.remove(dVar.f9434a);
            this.f9416B.append((CharSequence) "REMOVE");
            this.f9416B.append(' ');
            this.f9416B.append((CharSequence) dVar.f9434a);
            this.f9416B.append('\n');
        }
        B0(this.f9416B);
        if (this.f9415A > this.f9427y || T0()) {
            this.f9420F.submit(this.f9421G);
        }
    }

    private static void j0(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n1() {
        try {
            Writer writer = this.f9416B;
            if (writer != null) {
                b0(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f9424v), U3.c.f9453a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f9426x));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f9428z));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f9417C.values()) {
                    if (dVar.f9439f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f9434a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f9434a + dVar.l() + '\n');
                    }
                }
                b0(bufferedWriter);
                if (this.f9423u.exists()) {
                    u1(this.f9423u, this.f9425w, true);
                }
                u1(this.f9424v, this.f9423u, false);
                this.f9425w.delete();
                this.f9416B = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f9423u, true), U3.c.f9453a));
            } catch (Throwable th) {
                b0(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void u1(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            j0(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private synchronized c v0(String str, long j10) {
        T();
        d dVar = this.f9417C.get(str);
        CallableC0133a callableC0133a = null;
        if (j10 != -1 && (dVar == null || dVar.f9440g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0133a);
            this.f9417C.put(str, dVar);
        } else if (dVar.f9439f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0133a);
        dVar.f9439f = cVar;
        this.f9416B.append((CharSequence) "DIRTY");
        this.f9416B.append(' ');
        this.f9416B.append((CharSequence) str);
        this.f9416B.append('\n');
        B0(this.f9416B);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w1() {
        while (this.f9415A > this.f9427y) {
            t1(this.f9417C.entrySet().iterator().next().getKey());
        }
    }

    public synchronized e L0(String str) {
        T();
        d dVar = this.f9417C.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f9438e) {
            return null;
        }
        for (File file : dVar.f9436c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f9418D++;
        this.f9416B.append((CharSequence) "READ");
        this.f9416B.append(' ');
        this.f9416B.append((CharSequence) str);
        this.f9416B.append('\n');
        if (T0()) {
            this.f9420F.submit(this.f9421G);
        }
        return new e(this, str, dVar.f9440g, dVar.f9436c, dVar.f9435b, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f9416B == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f9417C.values())) {
                if (dVar.f9439f != null) {
                    dVar.f9439f.a();
                }
            }
            w1();
            b0(this.f9416B);
            this.f9416B = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void i0() throws IOException {
        close();
        U3.c.b(this.f9422q);
    }

    public c m0(String str) {
        return v0(str, -1L);
    }

    public synchronized boolean t1(String str) {
        try {
            T();
            d dVar = this.f9417C.get(str);
            if (dVar != null && dVar.f9439f == null) {
                for (int i10 = 0; i10 < this.f9428z; i10++) {
                    File fileJ = dVar.j(i10);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f9415A -= dVar.f9435b[i10];
                    dVar.f9435b[i10] = 0;
                }
                this.f9418D++;
                this.f9416B.append((CharSequence) "REMOVE");
                this.f9416B.append(' ');
                this.f9416B.append((CharSequence) str);
                this.f9416B.append('\n');
                this.f9417C.remove(str);
                if (T0()) {
                    this.f9420F.submit(this.f9421G);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
