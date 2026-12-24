package p139i9;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import p093f9.d;
import p093f9.e;
import p093f9.f;
import p109g9.b;

/* JADX INFO: compiled from: ProtobufEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, d<?>> f37051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, f<?>> f37052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<Object> f37053c;

    /* JADX INFO: compiled from: ProtobufEncoder.java */
    public static final class a implements b<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final d<Object> f37054d = new d() { // from class: i9.g
            @Override // p093f9.d
            public final void a(Object obj, Object obj2) {
                h.a.e(obj, (e) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, d<?>> f37055a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Class<?>, f<?>> f37056b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d<Object> f37057c = f37054d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Object obj, e eVar) {
            throw new p093f9.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f37055a), new HashMap(this.f37056b), this.f37057c);
        }

        public a d(p109g9.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // p109g9.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public <U> a a(Class<U> cls, d<? super U> dVar) {
            this.f37055a.put(cls, dVar);
            this.f37056b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, d<?>> map, Map<Class<?>, f<?>> map2, d<Object> dVar) {
        this.f37051a = map;
        this.f37052b = map2;
        this.f37053c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.f37051a, this.f37052b, this.f37053c).q(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
