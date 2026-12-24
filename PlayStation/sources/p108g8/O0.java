package p108g8;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p093f9.b;
import p093f9.c;
import p093f9.d;
import p093f9.e;
import p093f9.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class O0 implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f34374f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f34375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f34376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f34377i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f34378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f34379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f34380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f34381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S0 f34382e = new S0(this);

    static {
        c.b bVarA = c.a("key");
        I0 i10 = new I0();
        i10.a(1);
        f34375g = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("value");
        I0 i11 = new I0();
        i11.a(2);
        f34376h = bVarA2.b(i11.b()).a();
        f34377i = new d() { // from class: g8.N0
            @Override // p093f9.d
            public final void a(Object obj, Object obj2) {
                O0.j((Map.Entry) obj, (e) obj2);
            }
        };
    }

    O0(OutputStream outputStream, Map map, Map map2, d dVar) {
        this.f34378a = outputStream;
        this.f34379b = map;
        this.f34380c = map2;
        this.f34381d = dVar;
    }

    static /* synthetic */ void j(Map.Entry entry, e eVar) {
        eVar.c(f34375g, entry.getKey());
        eVar.c(f34376h, entry.getValue());
    }

    private static int k(c cVar) {
        M0 m10 = (M0) cVar.c(M0.class);
        if (m10 != null) {
            return m10.zza();
        }
        throw new b("Field has no @Protobuf config");
    }

    private final long l(d dVar, Object obj) throws IOException {
        J0 j10 = new J0();
        try {
            OutputStream outputStream = this.f34378a;
            this.f34378a = j10;
            try {
                dVar.a(obj, this);
                this.f34378a = outputStream;
                long jB = j10.b();
                j10.close();
                return jB;
            } catch (Throwable th) {
                this.f34378a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                j10.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static M0 m(c cVar) {
        M0 m10 = (M0) cVar.c(M0.class);
        if (m10 != null) {
            return m10;
        }
        throw new b("Field has no @Protobuf config");
    }

    private final O0 n(d dVar, c cVar, Object obj, boolean z10) throws IOException {
        long jL = l(dVar, obj);
        if (z10 && jL == 0) {
            return this;
        }
        q((k(cVar) << 3) | 2);
        r(jL);
        dVar.a(obj, this);
        return this;
    }

    private final O0 o(f fVar, c cVar, Object obj, boolean z10) {
        this.f34382e.a(cVar, z10);
        fVar.a(obj, this.f34382e);
        return this;
    }

    private static ByteBuffer p(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void q(int i10) throws IOException {
        while (true) {
            int i11 = i10 & 127;
            if ((i10 & (-128)) == 0) {
                this.f34378a.write(i11);
                return;
            } else {
                this.f34378a.write(i11 | 128);
                i10 >>>= 7;
            }
        }
    }

    private final void r(long j10) throws IOException {
        while (true) {
            int i10 = ((int) j10) & 127;
            if (((-128) & j10) == 0) {
                this.f34378a.write(i10);
                return;
            } else {
                this.f34378a.write(i10 | 128);
                j10 >>>= 7;
            }
        }
    }

    @Override // p093f9.e
    public final /* synthetic */ e a(c cVar, int i10) throws IOException {
        g(cVar, i10, true);
        return this;
    }

    @Override // p093f9.e
    public final /* synthetic */ e b(c cVar, long j10) throws IOException {
        h(cVar, j10, true);
        return this;
    }

    @Override // p093f9.e
    public final e c(c cVar, Object obj) throws IOException {
        f(cVar, obj, true);
        return this;
    }

    final e d(c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        q((k(cVar) << 3) | 1);
        this.f34378a.write(p(8).putDouble(d10).array());
        return this;
    }

    final e e(c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        q((k(cVar) << 3) | 5);
        this.f34378a.write(p(4).putFloat(f10).array());
        return this;
    }

    final e f(c cVar, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    q((k(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f34374f);
                    q(bytes.length);
                    this.f34378a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    n(f34377i, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    d(cVar, ((Double) obj).doubleValue(), z10);
                    return this;
                }
                if (obj instanceof Float) {
                    e(cVar, ((Float) obj).floatValue(), z10);
                    return this;
                }
                if (obj instanceof Number) {
                    h(cVar, ((Number) obj).longValue(), z10);
                    return this;
                }
                if (obj instanceof Boolean) {
                    g(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    d dVar = (d) this.f34379b.get(obj.getClass());
                    if (dVar != null) {
                        n(dVar, cVar, obj, z10);
                        return this;
                    }
                    f fVar = (f) this.f34380c.get(obj.getClass());
                    if (fVar != null) {
                        o(fVar, cVar, obj, z10);
                        return this;
                    }
                    if (obj instanceof K0) {
                        g(cVar, ((K0) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        g(cVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    n(this.f34381d, cVar, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    q((k(cVar) << 3) | 2);
                    q(bArr.length);
                    this.f34378a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final O0 g(c cVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            M0 m0M = m(cVar);
            int iOrdinal = m0M.zzb().ordinal();
            if (iOrdinal == 0) {
                q(m0M.zza() << 3);
                q(i10);
            } else if (iOrdinal == 1) {
                q(m0M.zza() << 3);
                q((i10 + i10) ^ (i10 >> 31));
            } else if (iOrdinal == 2) {
                q((m0M.zza() << 3) | 5);
                this.f34378a.write(p(4).putInt(i10).array());
            }
        }
        return this;
    }

    final O0 h(c cVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            M0 m0M = m(cVar);
            int iOrdinal = m0M.zzb().ordinal();
            if (iOrdinal == 0) {
                q(m0M.zza() << 3);
                r(j10);
            } else if (iOrdinal == 1) {
                q(m0M.zza() << 3);
                r((j10 >> 63) ^ (j10 + j10));
            } else if (iOrdinal == 2) {
                q((m0M.zza() << 3) | 1);
                this.f34378a.write(p(8).putLong(j10).array());
            }
        }
        return this;
    }

    final O0 i(Object obj) {
        if (obj == null) {
            return this;
        }
        d dVar = (d) this.f34379b.get(obj.getClass());
        if (dVar == null) {
            throw new b("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dVar.a(obj, this);
        return this;
    }
}
