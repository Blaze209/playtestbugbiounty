package com.bumptech.glide.integration.okhttp3;

import X3.i;
import java.io.InputStream;
import ke.InterfaceC2912e;
import ke.z;
import p056d4.g;
import p056d4.n;
import p056d4.o;
import p056d4.r;

/* JADX INFO: compiled from: OkHttpUrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements n<g, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2912e.a f23299a;

    /* JADX INFO: compiled from: OkHttpUrlLoader.java */
    public static class a implements o<g, InputStream> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static volatile InterfaceC2912e.a f23300b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2912e.a f23301a;

        public a() {
            this(c());
        }

        private static InterfaceC2912e.a c() {
            if (f23300b == null) {
                synchronized (a.class) {
                    try {
                        if (f23300b == null) {
                            f23300b = new z();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f23300b;
        }

        @Override // p056d4.o
        public n<g, InputStream> a(r rVar) {
            return new b(this.f23301a);
        }

        public a(InterfaceC2912e.a aVar) {
            this.f23301a = aVar;
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    public b(InterfaceC2912e.a aVar) {
        this.f23299a = aVar;
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(g gVar, int i10, int i11, i iVar) {
        return new n.a<>(gVar, new W3.a(this.f23299a, gVar));
    }

    @Override // p056d4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(g gVar) {
        return true;
    }
}
