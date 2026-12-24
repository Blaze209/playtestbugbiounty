package W3;

import X3.e;
import android.util.Log;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import ke.B;
import ke.D;
import ke.E;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import p056d4.g;
import p284s4.c;
import p284s4.j;

/* JADX INFO: compiled from: OkHttpStreamFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d<InputStream>, InterfaceC2913f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2912e.a f10268q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f10269u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InputStream f10270v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private E f10271w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private d.a<? super InputStream> f10272x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile InterfaceC2912e f10273y;

    public a(InterfaceC2912e.a aVar, g gVar) {
        this.f10268q = aVar;
        this.f10269u = gVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        try {
            InputStream inputStream = this.f10270v;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        E e10 = this.f10271w;
        if (e10 != null) {
            e10.close();
        }
        this.f10272x = null;
    }

    @Override // ke.InterfaceC2913f
    public void c(InterfaceC2912e interfaceC2912e, D d10) {
        this.f10271w = d10.getBody();
        if (!d10.h1()) {
            this.f10272x.c(new e(d10.getMessage(), d10.getCode()));
            return;
        }
        InputStream inputStreamC = c.c(this.f10271w.b(), ((E) j.d(this.f10271w)).getContentLength());
        this.f10270v = inputStreamC;
        this.f10272x.f(inputStreamC);
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        InterfaceC2912e interfaceC2912e = this.f10273y;
        if (interfaceC2912e != null) {
            interfaceC2912e.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public X3.a d() {
        return X3.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(h hVar, d.a<? super InputStream> aVar) {
        B.a aVarL = new B.a().l(this.f10269u.h());
        for (Map.Entry<String, String> entry : this.f10269u.e().entrySet()) {
            aVarL.a(entry.getKey(), entry.getValue());
        }
        B b10 = aVarL.b();
        this.f10272x = aVar;
        this.f10273y = this.f10268q.a(b10);
        this.f10273y.D(this);
    }

    @Override // ke.InterfaceC2913f
    public void h(InterfaceC2912e interfaceC2912e, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f10272x.c(iOException);
    }
}
