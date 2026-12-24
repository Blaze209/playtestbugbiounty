package p085f1;

import S8.s;
import S8.t;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.google.common.util.concurrent.q;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import p037c1.C1774a;
import p037c1.InterfaceC1776c;

/* JADX INFO: compiled from: DataSourceBitmapLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC1776c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s<com.google.common.util.concurrent.s> f32397d = t.a(new s() { // from class: f1.h
        @Override // S8.s
        public final Object get() {
            return k.i();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.util.concurrent.s f32398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2176g.a f32399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BitmapFactory.Options f32400c;

    public k(Context context) {
        this((com.google.common.util.concurrent.s) C1774a.j(f32397d.get()), new p.a(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap g(byte[] bArr) {
        return C2172c.a(bArr, bArr.length, this.f32400c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap h(Uri uri) {
        return j(this.f32399b.a(), uri, this.f32400c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.s i() {
        return com.google.common.util.concurrent.t.b(Executors.newSingleThreadExecutor());
    }

    private static Bitmap j(InterfaceC2176g interfaceC2176g, Uri uri, BitmapFactory.Options options) {
        try {
            interfaceC2176g.a(new o(uri));
            byte[] bArrB = n.b(interfaceC2176g);
            return C2172c.a(bArrB, bArrB.length, options);
        } finally {
            interfaceC2176g.close();
        }
    }

    @Override // p037c1.InterfaceC1776c
    public q<Bitmap> a(final Uri uri) {
        return this.f32398a.submit(new Callable() { // from class: f1.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f32393a.h(uri);
            }
        });
    }

    @Override // p037c1.InterfaceC1776c
    public q<Bitmap> b(final byte[] bArr) {
        return this.f32398a.submit(new Callable() { // from class: f1.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f32395a.g(bArr);
            }
        });
    }

    public k(com.google.common.util.concurrent.s sVar, InterfaceC2176g.a aVar) {
        this(sVar, aVar, null);
    }

    public k(com.google.common.util.concurrent.s sVar, InterfaceC2176g.a aVar, BitmapFactory.Options options) {
        this.f32398a = sVar;
        this.f32399b = aVar;
        this.f32400c = options;
    }
}
