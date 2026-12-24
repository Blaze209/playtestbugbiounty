package p092f8;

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

/* JADX INFO: renamed from: f8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2269p implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f33482f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f33483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f33484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f33485i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f33486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f33487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f33488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f33489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2292t f33490e = new C2292t(this);

    static {
        c.b bVarA = c.a("key");
        C2233j c2233j = new C2233j();
        c2233j.a(1);
        f33483g = bVarA.b(c2233j.b()).a();
        c.b bVarA2 = c.a("value");
        C2233j c2233j2 = new C2233j();
        c2233j2.a(2);
        f33484h = bVarA2.b(c2233j2.b()).a();
        f33485i = new d() { // from class: f8.o
            @Override // p093f9.d
            public final void a(Object obj, Object obj2) {
                C2269p.j((Map.Entry) obj, (e) obj2);
            }
        };
    }

    C2269p(OutputStream outputStream, Map map, Map map2, d dVar) {
        this.f33486a = outputStream;
        this.f33487b = map;
        this.f33488c = map2;
        this.f33489d = dVar;
    }

    static /* synthetic */ void j(Map.Entry entry, e eVar) {
        eVar.c(f33483g, entry.getKey());
        eVar.c(f33484h, entry.getValue());
    }

    private static int k(c cVar) {
        InterfaceC2257n interfaceC2257n = (InterfaceC2257n) cVar.c(InterfaceC2257n.class);
        if (interfaceC2257n != null) {
            return interfaceC2257n.zza();
        }
        throw new b("Field has no @Protobuf config");
    }

    private final long l(d dVar, Object obj) throws IOException {
        C2239k c2239k = new C2239k();
        try {
            OutputStream outputStream = this.f33486a;
            this.f33486a = c2239k;
            try {
                dVar.a(obj, this);
                this.f33486a = outputStream;
                long jB = c2239k.b();
                c2239k.close();
                return jB;
            } catch (Throwable th) {
                this.f33486a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c2239k.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    private static InterfaceC2257n m(c cVar) {
        InterfaceC2257n interfaceC2257n = (InterfaceC2257n) cVar.c(InterfaceC2257n.class);
        if (interfaceC2257n != null) {
            return interfaceC2257n;
        }
        throw new b("Field has no @Protobuf config");
    }

    private final C2269p n(d dVar, c cVar, Object obj, boolean z10) throws IOException {
        long jL = l(dVar, obj);
        if (z10 && jL == 0) {
            return this;
        }
        q((k(cVar) << 3) | 2);
        r(jL);
        dVar.a(obj, this);
        return this;
    }

    private final C2269p o(f fVar, c cVar, Object obj, boolean z10) {
        this.f33490e.a(cVar, z10);
        fVar.a(obj, this.f33490e);
        return this;
    }

    private static ByteBuffer p(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void q(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f33486a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f33486a.write(i10 & 127);
    }

    private final void r(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f33486a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f33486a.write(((int) j10) & 127);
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
        this.f33486a.write(p(8).putDouble(d10).array());
        return this;
    }

    final e e(c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        q((k(cVar) << 3) | 5);
        this.f33486a.write(p(4).putFloat(f10).array());
        return this;
    }

    final e f(c cVar, Object obj, boolean z10) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return this;
            }
            q((k(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f33482f);
            q(bytes.length);
            this.f33486a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                f(cVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                n(f33485i, cVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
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
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return this;
            }
            q((k(cVar) << 3) | 2);
            q(bArr.length);
            this.f33486a.write(bArr);
            return this;
        }
        d dVar = (d) this.f33487b.get(obj.getClass());
        if (dVar != null) {
            n(dVar, cVar, obj, z10);
            return this;
        }
        f fVar = (f) this.f33488c.get(obj.getClass());
        if (fVar != null) {
            o(fVar, cVar, obj, z10);
            return this;
        }
        if (obj instanceof InterfaceC2245l) {
            g(cVar, ((InterfaceC2245l) obj).zza(), true);
            return this;
        }
        if (obj instanceof Enum) {
            g(cVar, ((Enum) obj).ordinal(), true);
            return this;
        }
        n(this.f33489d, cVar, obj, z10);
        return this;
    }

    final C2269p g(c cVar, int i10, boolean z10) throws IOException {
        if (z10 && i10 == 0) {
            return this;
        }
        InterfaceC2257n interfaceC2257nM = m(cVar);
        EnumC2251m enumC2251m = EnumC2251m.DEFAULT;
        int iOrdinal = interfaceC2257nM.zzb().ordinal();
        if (iOrdinal == 0) {
            q(interfaceC2257nM.zza() << 3);
            q(i10);
        } else if (iOrdinal == 1) {
            q(interfaceC2257nM.zza() << 3);
            q((i10 + i10) ^ (i10 >> 31));
        } else if (iOrdinal == 2) {
            q((interfaceC2257nM.zza() << 3) | 5);
            this.f33486a.write(p(4).putInt(i10).array());
        }
        return this;
    }

    final C2269p h(c cVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return this;
        }
        InterfaceC2257n interfaceC2257nM = m(cVar);
        EnumC2251m enumC2251m = EnumC2251m.DEFAULT;
        int iOrdinal = interfaceC2257nM.zzb().ordinal();
        if (iOrdinal == 0) {
            q(interfaceC2257nM.zza() << 3);
            r(j10);
        } else if (iOrdinal == 1) {
            q(interfaceC2257nM.zza() << 3);
            r((j10 >> 63) ^ (j10 + j10));
        } else if (iOrdinal == 2) {
            q((interfaceC2257nM.zza() << 3) | 1);
            this.f33486a.write(p(8).putLong(j10).array());
        }
        return this;
    }

    final C2269p i(Object obj) {
        if (obj == null) {
            return this;
        }
        d dVar = (d) this.f33487b.get(obj.getClass());
        if (dVar == null) {
            throw new b("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dVar.a(obj, this);
        return this;
    }
}
