package p139i9;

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

/* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
/* JADX INFO: loaded from: classes2.dex */
final class f implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f37041f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f37042g = c.a("key").b(p139i9.a.b().c(1).a()).a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f37043h = c.a("value").b(p139i9.a.b().c(2).a()).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d<Map.Entry<Object, Object>> f37044i = new d() { // from class: i9.e
        @Override // p093f9.d
        public final void a(Object obj, Object obj2) {
            f.t((Map.Entry) obj, (p093f9.e) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f37045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, d<?>> f37046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, p093f9.f<?>> f37047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d<Object> f37048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f37049e = new i(this);

    /* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37050a;

        static {
            int[] iArr = new int[d.a.values().length];
            f37050a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37050a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37050a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map<Class<?>, d<?>> map, Map<Class<?>, p093f9.f<?>> map2, d<Object> dVar) {
        this.f37045a = outputStream;
        this.f37046b = map;
        this.f37047c = map2;
        this.f37048d = dVar;
    }

    private static ByteBuffer m(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long n(d<T> dVar, T t10) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f37045a;
            this.f37045a = bVar;
            try {
                dVar.a(t10, this);
                this.f37045a = outputStream;
                long jB = bVar.b();
                bVar.close();
                return jB;
            } catch (Throwable th) {
                this.f37045a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private <T> f o(d<T> dVar, c cVar, T t10, boolean z10) throws IOException {
        long jN = n(dVar, t10);
        if (z10 && jN == 0) {
            return this;
        }
        u((s(cVar) << 3) | 2);
        v(jN);
        dVar.a(t10, this);
        return this;
    }

    private <T> f p(p093f9.f<T> fVar, c cVar, T t10, boolean z10) {
        this.f37049e.b(cVar, z10);
        fVar.a(t10, this.f37049e);
        return this;
    }

    private static d r(c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new b("Field has no @Protobuf config");
    }

    private static int s(c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new b("Field has no @Protobuf config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(Map.Entry entry, e eVar) {
        eVar.c(f37042g, entry.getKey());
        eVar.c(f37043h, entry.getValue());
    }

    private void u(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f37045a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f37045a.write(i10 & 127);
    }

    private void v(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f37045a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f37045a.write(((int) j10) & 127);
    }

    @Override // p093f9.e
    public e c(c cVar, Object obj) {
        return g(cVar, obj, true);
    }

    e e(c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        u((s(cVar) << 3) | 1);
        this.f37045a.write(m(8).putDouble(d10).array());
        return this;
    }

    e f(c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        u((s(cVar) << 3) | 5);
        this.f37045a.write(m(4).putFloat(f10).array());
        return this;
    }

    e g(c cVar, Object obj, boolean z10) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return this;
            }
            u((s(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f37041f);
            u(bytes.length);
            this.f37045a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                g(cVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                o(f37044i, cVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            return e(cVar, ((Double) obj).doubleValue(), z10);
        }
        if (obj instanceof Float) {
            return f(cVar, ((Float) obj).floatValue(), z10);
        }
        if (obj instanceof Number) {
            return k(cVar, ((Number) obj).longValue(), z10);
        }
        if (obj instanceof Boolean) {
            return l(cVar, ((Boolean) obj).booleanValue(), z10);
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return this;
            }
            u((s(cVar) << 3) | 2);
            u(bArr.length);
            this.f37045a.write(bArr);
            return this;
        }
        d<?> dVar = this.f37046b.get(obj.getClass());
        if (dVar != null) {
            return o(dVar, cVar, obj, z10);
        }
        p093f9.f<?> fVar = this.f37047c.get(obj.getClass());
        if (fVar != null) {
            return p(fVar, cVar, obj, z10);
        }
        if (obj instanceof c) {
            return a(cVar, ((c) obj).a());
        }
        return obj instanceof Enum ? a(cVar, ((Enum) obj).ordinal()) : o(this.f37048d, cVar, obj, z10);
    }

    @Override // p093f9.e
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public f a(c cVar, int i10) {
        return i(cVar, i10, true);
    }

    f i(c cVar, int i10, boolean z10) throws IOException {
        if (z10 && i10 == 0) {
            return this;
        }
        d dVarR = r(cVar);
        int i11 = a.f37050a[dVarR.intEncoding().ordinal()];
        if (i11 == 1) {
            u(dVarR.tag() << 3);
            u(i10);
        } else if (i11 == 2) {
            u(dVarR.tag() << 3);
            u((i10 << 1) ^ (i10 >> 31));
        } else if (i11 == 3) {
            u((dVarR.tag() << 3) | 5);
            this.f37045a.write(m(4).putInt(i10).array());
        }
        return this;
    }

    @Override // p093f9.e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f b(c cVar, long j10) {
        return k(cVar, j10, true);
    }

    f k(c cVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return this;
        }
        d dVarR = r(cVar);
        int i10 = a.f37050a[dVarR.intEncoding().ordinal()];
        if (i10 == 1) {
            u(dVarR.tag() << 3);
            v(j10);
        } else if (i10 == 2) {
            u(dVarR.tag() << 3);
            v((j10 >> 63) ^ (j10 << 1));
        } else if (i10 == 3) {
            u((dVarR.tag() << 3) | 1);
            this.f37045a.write(m(8).putLong(j10).array());
        }
        return this;
    }

    f l(c cVar, boolean z10, boolean z11) {
        return i(cVar, z10 ? 1 : 0, z11);
    }

    f q(Object obj) {
        if (obj == null) {
            return this;
        }
        d<?> dVar = this.f37046b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new b("No encoder for " + obj.getClass());
    }
}
