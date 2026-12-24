package p124h9;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import p093f9.e;
import p093f9.f;
import p093f9.g;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements p109g9.b<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p093f9.d<Object> f36654e = new p093f9.d() { // from class: h9.a
        @Override // p093f9.d
        public final void a(Object obj, Object obj2) {
            d.l(obj, (e) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f<String> f36655f = new f() { // from class: h9.b
        @Override // p093f9.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).d((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f<Boolean> f36656g = new f() { // from class: h9.c
        @Override // p093f9.f
        public final void a(Object obj, Object obj2) {
            d.n((Boolean) obj, (g) obj2);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f36657h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, p093f9.d<?>> f36658a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, f<?>> f36659b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p093f9.d<Object> f36660c = f36654e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36661d = false;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    class a implements p093f9.a {
        a() {
        }

        @Override // p093f9.a
        public void a(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.f36658a, d.this.f36659b, d.this.f36660c, d.this.f36661d);
            eVar.h(obj, false);
            eVar.p();
        }

        @Override // p093f9.a
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    private static final class b implements f<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f36663a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f36663a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // p093f9.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, g gVar) {
            gVar.d(f36663a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        p(String.class, f36655f);
        p(Boolean.class, f36656g);
        p(Date.class, f36657h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Object obj, e eVar) {
        throw new p093f9.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Boolean bool, g gVar) {
        gVar.e(bool.booleanValue());
    }

    public p093f9.a i() {
        return new a();
    }

    public d j(p109g9.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z10) {
        this.f36661d = z10;
        return this;
    }

    @Override // p109g9.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public <T> d a(Class<T> cls, p093f9.d<? super T> dVar) {
        this.f36658a.put(cls, dVar);
        this.f36659b.remove(cls);
        return this;
    }

    public <T> d p(Class<T> cls, f<? super T> fVar) {
        this.f36659b.put(cls, fVar);
        this.f36658a.remove(cls);
        return this;
    }
}
