package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: ExtractFromZipSoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends G {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final File f26158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final String f26159g;

    /* JADX INFO: compiled from: ExtractFromZipSoSource.java */
    protected static final class a extends G.c implements Comparable<a> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final ZipEntry f26160v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final int f26161w;

        a(String str, ZipEntry zipEntry, int i10) {
            super(str, String.valueOf(zipEntry.getCrc()));
            this.f26160v = zipEntry;
            this.f26161w = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f26113q.compareTo(aVar.f26113q);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26160v.equals(aVar.f26160v) && this.f26161w == aVar.f26161w;
        }

        public int hashCode() {
            return (this.f26161w * 31) + this.f26160v.hashCode();
        }
    }

    /* JADX INFO: compiled from: ExtractFromZipSoSource.java */
    protected class b extends G.e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected a[] f26162q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final ZipFile f26163u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final G f26164v;

        b(G g10) {
            this.f26163u = new ZipFile(m.this.f26158f);
            this.f26164v = g10;
        }

        a[] A() {
            a[] aVarArr = this.f26162q;
            if (aVarArr != null) {
                return aVarArr;
            }
            a[] aVarArrT = t();
            this.f26162q = aVarArrT;
            return aVarArrT;
        }

        @Override // com.facebook.soloader.G.e
        public final G.c[] c() {
            return A();
        }

        @Override // com.facebook.soloader.G.e, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f26163u.close();
        }

        @Override // com.facebook.soloader.G.e
        public void p(File file) throws IOException {
            byte[] bArr = new byte[32768];
            for (a aVar : A()) {
                InputStream inputStream = this.f26163u.getInputStream(aVar.f26160v);
                try {
                    G.d dVar = new G.d(aVar, inputStream);
                    inputStream = null;
                    try {
                        b(dVar, bArr, file);
                        dVar.close();
                    } catch (Throwable th) {
                        try {
                            dVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th3;
                }
            }
        }

        a[] t() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashMap map = new HashMap();
            Pattern patternCompile = Pattern.compile(m.this.f26159g);
            String[] strArrJ = SysUtil.j();
            Enumeration<? extends ZipEntry> enumerationEntries = this.f26163u.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
                if (matcher.matches()) {
                    int iGroupCount = matcher.groupCount();
                    String strGroup = matcher.group(iGroupCount - 1);
                    String strGroup2 = matcher.group(iGroupCount);
                    int iE = SysUtil.e(strArrJ, strGroup);
                    if (iE >= 0) {
                        linkedHashSet.add(strGroup);
                        a aVar = (a) map.get(strGroup2);
                        if (aVar == null || iE < aVar.f26161w) {
                            map.put(strGroup2, new a(strGroup2, zipEntryNextElement, iE));
                        }
                    }
                }
            }
            this.f26164v.t((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            a[] aVarArr = (a[]) map.values().toArray(new a[map.size()]);
            Arrays.sort(aVarArr);
            return aVarArr;
        }
    }

    public m(Context context, String str, File file, String str2) {
        super(context, str);
        this.f26158f = file;
        this.f26159g = str2;
    }

    @Override // com.facebook.soloader.C2009f, com.facebook.soloader.E
    public String c() {
        return "ExtractFromZipSoSource";
    }

    @Override // com.facebook.soloader.G
    protected G.e q() {
        return new b(this);
    }

    @Override // com.facebook.soloader.C2009f, com.facebook.soloader.E
    public String toString() {
        try {
            return this.f26158f.getCanonicalPath();
        } catch (IOException unused) {
            return this.f26158f.getName();
        }
    }

    public boolean v() throws IOException {
        b bVar = new b(this);
        try {
            boolean z10 = bVar.t().length != 0;
            bVar.close();
            return z10;
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
