package p101g1;

import T8.C;
import T8.e0;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p037c1.C1774a;
import p037c1.C1775b;
import p037c1.S;
import p069e1.d;

/* JADX INFO: compiled from: CachedContentIndex.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, j> f33745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<String> f33746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f33747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f33748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f33749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f33750f;

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private static final class a implements c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String[] f33751e = {"id", "key", "metadata"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p069e1.b f33752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<j> f33753b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f33754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f33755d;

        public a(p069e1.b bVar) {
            this.f33752a = bVar;
        }

        private void i(SQLiteDatabase sQLiteDatabase, j jVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            k.r(jVar.c(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(jVar.f33738a));
            contentValues.put("key", jVar.f33739b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) C1774a.f(this.f33755d), null, contentValues);
        }

        private static void j(p069e1.b bVar, String str) throws p069e1.a {
            try {
                String strN = n(str);
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    d.c(writableDatabase, 1, str);
                    l(writableDatabase, strN);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new p069e1.a(e10);
            }
        }

        private void k(SQLiteDatabase sQLiteDatabase, int i10) {
            sQLiteDatabase.delete((String) C1774a.f(this.f33755d), "id = ?", new String[]{Integer.toString(i10)});
        }

        private static void l(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private Cursor m() {
            return this.f33752a.getReadableDatabase().query((String) C1774a.f(this.f33755d), f33751e, null, null, null, null, null);
        }

        private static String n(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        private void o(SQLiteDatabase sQLiteDatabase) throws p069e1.a {
            d.d(sQLiteDatabase, 1, (String) C1774a.f(this.f33754c), 1);
            l(sQLiteDatabase, (String) C1774a.f(this.f33755d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f33755d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // g1.k.c
        public void a(j jVar, boolean z10) {
            if (z10) {
                this.f33753b.delete(jVar.f33738a);
            } else {
                this.f33753b.put(jVar.f33738a, null);
            }
        }

        @Override // g1.k.c
        public void b(HashMap<String, j> map) throws p069e1.a {
            try {
                SQLiteDatabase writableDatabase = this.f33752a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    o(writableDatabase);
                    Iterator<j> it = map.values().iterator();
                    while (it.hasNext()) {
                        i(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f33753b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new p069e1.a(e10);
            }
        }

        @Override // g1.k.c
        public void c(j jVar) {
            this.f33753b.put(jVar.f33738a, jVar);
        }

        @Override // g1.k.c
        public boolean d() throws p069e1.a {
            try {
                return d.b(this.f33752a.getReadableDatabase(), 1, (String) C1774a.f(this.f33754c)) != -1;
            } catch (SQLException e10) {
                throw new p069e1.a(e10);
            }
        }

        @Override // g1.k.c
        public void e(HashMap<String, j> map) throws p069e1.a {
            if (this.f33753b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f33752a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i10 = 0; i10 < this.f33753b.size(); i10++) {
                    try {
                        j jVarValueAt = this.f33753b.valueAt(i10);
                        if (jVarValueAt == null) {
                            k(writableDatabase, this.f33753b.keyAt(i10));
                        } else {
                            i(writableDatabase, jVarValueAt);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f33753b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e10) {
                throw new p069e1.a(e10);
            }
        }

        @Override // g1.k.c
        public void f(long j10) {
            String hexString = Long.toHexString(j10);
            this.f33754c = hexString;
            this.f33755d = n(hexString);
        }

        @Override // g1.k.c
        public void g(HashMap<String, j> map, SparseArray<String> sparseArray) throws p069e1.a {
            C1774a.h(this.f33753b.size() == 0);
            try {
                if (d.b(this.f33752a.getReadableDatabase(), 1, (String) C1774a.f(this.f33754c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f33752a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        o(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM = m();
                while (cursorM.moveToNext()) {
                    try {
                        j jVar = new j(cursorM.getInt(0), (String) C1774a.f(cursorM.getString(1)), k.o(new DataInputStream(new ByteArrayInputStream(cursorM.getBlob(2)))));
                        map.put(jVar.f33739b, jVar);
                        sparseArray.put(jVar.f33738a, jVar.f33739b);
                    } catch (Throwable th2) {
                        if (cursorM != null) {
                            try {
                                cursorM.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursorM.close();
            } catch (SQLiteException e10) {
                map.clear();
                sparseArray.clear();
                throw new p069e1.a(e10);
            }
        }

        @Override // g1.k.c
        public void h() throws p069e1.a {
            j(this.f33752a, (String) C1774a.f(this.f33754c));
        }
    }

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private interface c {
        void a(j jVar, boolean z10);

        void b(HashMap<String, j> map);

        void c(j jVar);

        boolean d();

        void e(HashMap<String, j> map);

        void f(long j10);

        void g(HashMap<String, j> map, SparseArray<String> sparseArray);

        void h();
    }

    public k(p069e1.b bVar, File file, byte[] bArr, boolean z10, boolean z11) {
        C1774a.h((bVar == null && file == null) ? false : true);
        this.f33745a = new HashMap<>();
        this.f33746b = new SparseArray<>();
        this.f33747c = new SparseBooleanArray();
        this.f33748d = new SparseBooleanArray();
        a aVar = bVar != null ? new a(bVar) : null;
        b bVar2 = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z10) : null;
        if (aVar == null || (bVar2 != null && z11)) {
            this.f33749e = (c) S.l(bVar2);
            this.f33750f = aVar;
        } else {
            this.f33749e = aVar;
            this.f33750f = bVar2;
        }
    }

    private j c(String str) {
        int iJ = j(this.f33746b);
        j jVar = new j(iJ, str);
        this.f33745a.put(str, jVar);
        this.f33746b.put(iJ, str);
        this.f33748d.put(iJ, true);
        this.f33749e.c(jVar);
        return jVar;
    }

    static int j(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i10 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i10 < size && i10 == sparseArray.keyAt(i10)) {
            i10++;
        }
        return i10;
    }

    public static boolean m(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n o(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String utf = dataInputStream.readUTF();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException("Invalid value size: " + i12);
            }
            int iMin = Math.min(i12, 10485760);
            byte[] bArrCopyOf = S.f22452f;
            int i13 = 0;
            while (i13 != i12) {
                int i14 = i13 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i14);
                dataInputStream.readFully(bArrCopyOf, i13, iMin);
                iMin = Math.min(i12 - i14, 10485760);
                i13 = i14;
            }
            map.put(utf, bArrCopyOf);
        }
        return new n(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(n nVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setH = nVar.h();
        dataOutputStream.writeInt(setH.size());
        for (Map.Entry<String, byte[]> entry : setH) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public void d(String str, m mVar) {
        j jVarK = k(str);
        if (jVarK.b(mVar)) {
            this.f33749e.c(jVarK);
        }
    }

    public int e(String str) {
        return k(str).f33738a;
    }

    public j f(String str) {
        return this.f33745a.get(str);
    }

    public Collection<j> g() {
        return Collections.unmodifiableCollection(this.f33745a.values());
    }

    public l h(String str) {
        j jVarF = f(str);
        return jVarF != null ? jVarF.c() : n.f33765c;
    }

    public String i(int i10) {
        return this.f33746b.get(i10);
    }

    public j k(String str) {
        j jVar = this.f33745a.get(str);
        return jVar == null ? c(str) : jVar;
    }

    public void l(long j10) {
        c cVar;
        this.f33749e.f(j10);
        c cVar2 = this.f33750f;
        if (cVar2 != null) {
            cVar2.f(j10);
        }
        if (this.f33749e.d() || (cVar = this.f33750f) == null || !cVar.d()) {
            this.f33749e.g(this.f33745a, this.f33746b);
        } else {
            this.f33750f.g(this.f33745a, this.f33746b);
            this.f33749e.b(this.f33745a);
        }
        c cVar3 = this.f33750f;
        if (cVar3 != null) {
            cVar3.h();
            this.f33750f = null;
        }
    }

    public void n(String str) {
        j jVar = this.f33745a.get(str);
        if (jVar != null && jVar.f() && jVar.h()) {
            this.f33745a.remove(str);
            int i10 = jVar.f33738a;
            boolean z10 = this.f33748d.get(i10);
            this.f33749e.a(jVar, z10);
            if (z10) {
                this.f33746b.remove(i10);
                this.f33748d.delete(i10);
            } else {
                this.f33746b.put(i10, null);
                this.f33747c.put(i10, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p() {
        e0 it = C.u(this.f33745a.keySet()).iterator();
        while (it.hasNext()) {
            n((String) it.next());
        }
    }

    public void q() {
        this.f33749e.e(this.f33745a);
        int size = this.f33747c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f33746b.remove(this.f33747c.keyAt(i10));
        }
        this.f33747c.clear();
        this.f33748d.clear();
    }

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f33756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f33757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SecretKeySpec f33758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SecureRandom f33759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final C1775b f33760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f33761f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private q f33762g;

        public b(File file, byte[] bArr, boolean z10) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            C1774a.h((bArr == null && z10) ? false : true);
            if (bArr != null) {
                C1774a.a(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
                    throw new IllegalStateException(e10);
                }
            } else {
                C1774a.a(!z10);
                cipher = null;
                secretKeySpec = null;
            }
            this.f33756a = z10;
            this.f33757b = cipher;
            this.f33758c = secretKeySpec;
            this.f33759d = z10 ? new SecureRandom() : null;
            this.f33760e = new C1775b(file);
        }

        private int i(j jVar, int i10) {
            int i11;
            int iHashCode;
            int iHashCode2 = (jVar.f33738a * 31) + jVar.f33739b.hashCode();
            if (i10 < 2) {
                long jB = l.b(jVar.c());
                i11 = iHashCode2 * 31;
                iHashCode = (int) (jB ^ (jB >>> 32));
            } else {
                i11 = iHashCode2 * 31;
                iHashCode = jVar.c().hashCode();
            }
            return i11 + iHashCode;
        }

        private j j(int i10, DataInputStream dataInputStream) throws IOException {
            n nVarO;
            int i11 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i10 < 2) {
                long j10 = dataInputStream.readLong();
                m mVar = new m();
                m.g(mVar, j10);
                nVarO = n.f33765c.g(mVar);
            } else {
                nVarO = k.o(dataInputStream);
            }
            return new j(i11, utf, nVarO);
        }

        private boolean k(HashMap<String, j> map, SparseArray<String> sparseArray) throws Throwable {
            if (!this.f33760e.c()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f33760e.d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i10 = dataInputStream2.readInt();
                    if (i10 >= 0 && i10 <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f33757b == null) {
                                S.p(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f33757b.init(2, (Key) S.l(this.f33758c), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f33757b));
                            } catch (InvalidAlgorithmParameterException e10) {
                                e = e10;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e11) {
                                e = e11;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f33756a) {
                            this.f33761f = true;
                        }
                        int i11 = dataInputStream2.readInt();
                        int i12 = 0;
                        for (int i13 = 0; i13 < i11; i13++) {
                            j jVarJ = j(i10, dataInputStream2);
                            map.put(jVarJ.f33739b, jVarJ);
                            sparseArray.put(jVarJ.f33738a, jVarJ.f33739b);
                            i12 += i(jVarJ, i10);
                        }
                        int i14 = dataInputStream2.readInt();
                        boolean z10 = dataInputStream2.read() == -1;
                        if (i14 == i12 && z10) {
                            S.p(dataInputStream2);
                            return true;
                        }
                        S.p(dataInputStream2);
                        return false;
                    }
                    S.p(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        S.p(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        S.p(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private void l(j jVar, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(jVar.f33738a);
            dataOutputStream.writeUTF(jVar.f33739b);
            k.r(jVar.c(), dataOutputStream);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void m(HashMap<String, j> map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamF = this.f33760e.f();
                q qVar = this.f33762g;
                if (qVar == null) {
                    this.f33762g = new q(outputStreamF);
                } else {
                    qVar.b(outputStreamF);
                }
                q qVar2 = this.f33762g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(qVar2);
                try {
                    dataOutputStream2.writeInt(2);
                    int i10 = 0;
                    dataOutputStream2.writeInt(this.f33756a ? 1 : 0);
                    if (this.f33756a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) S.l(this.f33759d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) S.l(this.f33757b)).init(1, (Key) S.l(this.f33758c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(qVar2, this.f33757b));
                        } catch (InvalidAlgorithmParameterException e10) {
                            e = e10;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e11) {
                            e = e11;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    for (j jVar : map.values()) {
                        l(jVar, dataOutputStream2);
                        i10 += i(jVar, 2);
                    }
                    dataOutputStream2.writeInt(i10);
                    this.f33760e.b(dataOutputStream2);
                    S.p(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    S.p(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // g1.k.c
        public void a(j jVar, boolean z10) {
            this.f33761f = true;
        }

        @Override // g1.k.c
        public void b(HashMap<String, j> map) throws Throwable {
            m(map);
            this.f33761f = false;
        }

        @Override // g1.k.c
        public void c(j jVar) {
            this.f33761f = true;
        }

        @Override // g1.k.c
        public boolean d() {
            return this.f33760e.c();
        }

        @Override // g1.k.c
        public void e(HashMap<String, j> map) throws Throwable {
            if (this.f33761f) {
                b(map);
            }
        }

        @Override // g1.k.c
        public void g(HashMap<String, j> map, SparseArray<String> sparseArray) {
            C1774a.h(!this.f33761f);
            if (k(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f33760e.a();
        }

        @Override // g1.k.c
        public void h() {
            this.f33760e.a();
        }

        @Override // g1.k.c
        public void f(long j10) {
        }
    }
}
