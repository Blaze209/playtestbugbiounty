package p124h9;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import p093f9.b;
import p093f9.c;
import p093f9.d;
import p093f9.f;
import p093f9.g;

/* JADX INFO: compiled from: JsonValueObjectEncoderContext.java */
/* JADX INFO: loaded from: classes2.dex */
final class e implements p093f9.e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f36664a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36665b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f36666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, d<?>> f36667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, f<?>> f36668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d<Object> f36669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f36670g;

    e(Writer writer, Map<Class<?>, d<?>> map, Map<Class<?>, f<?>> map2, d<Object> dVar, boolean z10) {
        this.f36666c = new JsonWriter(writer);
        this.f36667d = map;
        this.f36668e = map2;
        this.f36669f = dVar;
        this.f36670g = z10;
    }

    private boolean o(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e r(String str, Object obj) throws IOException {
        t();
        this.f36666c.name(str);
        if (obj != null) {
            return h(obj, false);
        }
        this.f36666c.nullValue();
        return this;
    }

    private e s(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        t();
        this.f36666c.name(str);
        return h(obj, false);
    }

    private void t() throws IOException {
        if (!this.f36665b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f36664a;
        if (eVar != null) {
            eVar.t();
            this.f36664a.f36665b = false;
            this.f36664a = null;
            this.f36666c.endObject();
        }
    }

    @Override // p093f9.e
    public p093f9.e a(c cVar, int i10) {
        return j(cVar.b(), i10);
    }

    @Override // p093f9.e
    public p093f9.e b(c cVar, long j10) {
        return k(cVar.b(), j10);
    }

    @Override // p093f9.e
    public p093f9.e c(c cVar, Object obj) {
        return l(cVar.b(), obj);
    }

    public e f(int i10) throws IOException {
        t();
        this.f36666c.value(i10);
        return this;
    }

    public e g(long j10) throws IOException {
        t();
        this.f36666c.value(j10);
        return this;
    }

    e h(Object obj, boolean z10) throws IOException {
        if (z10 && o(obj)) {
            throw new b(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f36666c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f36666c.value((Number) obj);
            return this;
        }
        int i10 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f36666c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(it.next(), false);
                }
                this.f36666c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f36666c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        l((String) key, entry.getValue());
                    } catch (ClassCastException e10) {
                        throw new b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                this.f36666c.endObject();
                return this;
            }
            d<?> dVar = this.f36667d.get(obj.getClass());
            if (dVar != null) {
                return q(dVar, obj, z10);
            }
            f<?> fVar = this.f36668e.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return q(this.f36669f, obj, z10);
            }
            d(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return n((byte[]) obj);
        }
        this.f36666c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i10 < length) {
                this.f36666c.value(iArr[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                g(jArr[i10]);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                this.f36666c.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                this.f36666c.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                h(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                h(obj2, false);
            }
        }
        this.f36666c.endArray();
        return this;
    }

    @Override // p093f9.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e d(String str) throws IOException {
        t();
        this.f36666c.value(str);
        return this;
    }

    public e j(String str, int i10) throws IOException {
        t();
        this.f36666c.name(str);
        return f(i10);
    }

    public e k(String str, long j10) throws IOException {
        t();
        this.f36666c.name(str);
        return g(j10);
    }

    public e l(String str, Object obj) {
        return this.f36670g ? s(str, obj) : r(str, obj);
    }

    @Override // p093f9.g
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e e(boolean z10) throws IOException {
        t();
        this.f36666c.value(z10);
        return this;
    }

    public e n(byte[] bArr) throws IOException {
        t();
        if (bArr == null) {
            this.f36666c.nullValue();
        } else {
            this.f36666c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    void p() throws IOException {
        t();
        this.f36666c.flush();
    }

    e q(d<Object> dVar, Object obj, boolean z10) throws IOException {
        if (!z10) {
            this.f36666c.beginObject();
        }
        dVar.a(obj, this);
        if (!z10) {
            this.f36666c.endObject();
        }
        return this;
    }
}
