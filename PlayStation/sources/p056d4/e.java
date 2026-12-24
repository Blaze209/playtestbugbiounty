package p056d4;

import X3.i;
import android.util.Base64;
import com.bumptech.glide.h;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p269r4.d;

/* JADX INFO: compiled from: DataUrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<Data> f30866a;

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public interface a<Data> {
        Class<Data> a();

        void b(Data data);

        Data c(String str);
    }

    public e(a<Data> aVar) {
        this.f30866a = aVar;
    }

    @Override // p056d4.n
    public boolean a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // p056d4.n
    public n.a<Data> b(Model model, int i10, int i11, i iVar) {
        return new n.a<>(new d(model), new b(model.toString(), this.f30866a));
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f30867q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final a<Data> f30868u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Data f30869v;

        b(String str, a<Data> aVar) {
            this.f30867q = str;
            this.f30868u = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f30868u.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            try {
                this.f30868u.b(this.f30869v);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public X3.a d() {
            return X3.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void e(h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                Data dataC = this.f30868u.c(this.f30867q);
                this.f30869v = dataC;
                aVar.f(dataC);
            } catch (IllegalArgumentException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public static final class c<Model> implements o<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<InputStream> f30870a = new a();

        /* JADX INFO: compiled from: DataUrlLoader.java */
        class a implements a<InputStream> {
            a() {
            }

            @Override // d4.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // d4.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // d4.e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // p056d4.o
        public n<Model, InputStream> a(r rVar) {
            return new e(this.f30870a);
        }

        @Override // p056d4.o
        public void b() {
        }
    }
}
