package p123h8;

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

/* JADX INFO: renamed from: h8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2715l implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f36265f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f36266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f36267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f36268i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f36269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f36270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f36271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f36272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2743p f36273e = new C2743p(this);

    static {
        c.b bVarA = c.a("key");
        C2673f c2673f = new C2673f();
        c2673f.a(1);
        f36266g = bVarA.b(c2673f.b()).a();
        c.b bVarA2 = c.a("value");
        C2673f c2673f2 = new C2673f();
        c2673f2.a(2);
        f36267h = bVarA2.b(c2673f2.b()).a();
        f36268i = new d() { // from class: h8.k
            @Override // p093f9.d
            public final void a(Object obj, Object obj2) {
                C2715l.j((Map.Entry) obj, (e) obj2);
            }
        };
    }

    C2715l(OutputStream outputStream, Map map, Map map2, d dVar) {
        this.f36269a = outputStream;
        this.f36270b = map;
        this.f36271c = map2;
        this.f36272d = dVar;
    }

    static /* synthetic */ void j(Map.Entry entry, e eVar) {
        eVar.c(f36266g, entry.getKey());
        eVar.c(f36267h, entry.getValue());
    }

    private static int k(c cVar) {
        InterfaceC2701j interfaceC2701j = (InterfaceC2701j) cVar.c(InterfaceC2701j.class);
        if (interfaceC2701j != null) {
            return interfaceC2701j.zza();
        }
        throw new b("Field has no @Protobuf config");
    }

    private final long l(d dVar, Object obj) throws IOException {
        C2680g c2680g = new C2680g();
        try {
            OutputStream outputStream = this.f36269a;
            this.f36269a = c2680g;
            try {
                dVar.a(obj, this);
                this.f36269a = outputStream;
                long jB = c2680g.b();
                c2680g.close();
                return jB;
            } catch (Throwable th) {
                this.f36269a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c2680g.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    private static InterfaceC2701j m(c cVar) {
        InterfaceC2701j interfaceC2701j = (InterfaceC2701j) cVar.c(InterfaceC2701j.class);
        if (interfaceC2701j != null) {
            return interfaceC2701j;
        }
        throw new b("Field has no @Protobuf config");
    }

    private final C2715l n(d dVar, c cVar, Object obj, boolean z10) throws IOException {
        long jL = l(dVar, obj);
        if (z10 && jL == 0) {
            return this;
        }
        q((k(cVar) << 3) | 2);
        r(jL);
        dVar.a(obj, this);
        return this;
    }

    private final C2715l o(f fVar, c cVar, Object obj, boolean z10) {
        this.f36273e.a(cVar, z10);
        fVar.a(obj, this.f36273e);
        return this;
    }

    private static ByteBuffer p(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void q(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f36269a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f36269a.write(i10 & 127);
    }

    private final void r(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f36269a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f36269a.write(((int) j10) & 127);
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
        this.f36269a.write(p(8).putDouble(d10).array());
        return this;
    }

    final e e(c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        q((k(cVar) << 3) | 5);
        this.f36269a.write(p(4).putFloat(f10).array());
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
            byte[] bytes = charSequence.toString().getBytes(f36265f);
            q(bytes.length);
            this.f36269a.write(bytes);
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
                n(f36268i, cVar, (Map.Entry) it2.next(), false);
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
            this.f36269a.write(bArr);
            return this;
        }
        d dVar = (d) this.f36270b.get(obj.getClass());
        if (dVar != null) {
            n(dVar, cVar, obj, z10);
            return this;
        }
        f fVar = (f) this.f36271c.get(obj.getClass());
        if (fVar != null) {
            o(fVar, cVar, obj, z10);
            return this;
        }
        if (obj instanceof InterfaceC2687h) {
            g(cVar, ((InterfaceC2687h) obj).zza(), true);
            return this;
        }
        if (obj instanceof Enum) {
            g(cVar, ((Enum) obj).ordinal(), true);
            return this;
        }
        n(this.f36272d, cVar, obj, z10);
        return this;
    }

    final C2715l g(c cVar, int i10, boolean z10) throws IOException {
        if (z10 && i10 == 0) {
            return this;
        }
        InterfaceC2701j interfaceC2701jM = m(cVar);
        EnumC2694i enumC2694i = EnumC2694i.DEFAULT;
        int iOrdinal = interfaceC2701jM.zzb().ordinal();
        if (iOrdinal == 0) {
            q(interfaceC2701jM.zza() << 3);
            q(i10);
        } else if (iOrdinal == 1) {
            q(interfaceC2701jM.zza() << 3);
            q((i10 + i10) ^ (i10 >> 31));
        } else if (iOrdinal == 2) {
            q((interfaceC2701jM.zza() << 3) | 5);
            this.f36269a.write(p(4).putInt(i10).array());
        }
        return this;
    }

    final C2715l h(c cVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return this;
        }
        InterfaceC2701j interfaceC2701jM = m(cVar);
        EnumC2694i enumC2694i = EnumC2694i.DEFAULT;
        int iOrdinal = interfaceC2701jM.zzb().ordinal();
        if (iOrdinal == 0) {
            q(interfaceC2701jM.zza() << 3);
            r(j10);
        } else if (iOrdinal == 1) {
            q(interfaceC2701jM.zza() << 3);
            r((j10 >> 63) ^ (j10 + j10));
        } else if (iOrdinal == 2) {
            q((interfaceC2701jM.zza() << 3) | 1);
            this.f36269a.write(p(8).putLong(j10).array());
        }
        return this;
    }

    final C2715l i(Object obj) {
        if (obj == null) {
            return this;
        }
        d dVar = (d) this.f36270b.get(obj.getClass());
        if (dVar == null) {
            throw new b("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dVar.a(obj, this);
        return this;
    }
}
