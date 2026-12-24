package com.facebook.imagepipeline.producers;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskCacheDecision.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/producers/v;", "", "<init>", "()V", "LU5/b;", "imageRequest", "LI5/j;", "smallDiskCache", "defaultDiskCache", "", "", "dynamicDiskCaches", "a", "(LU5/b;LI5/j;LI5/j;Ljava/util/Map;)LI5/j;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1889v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1889v f24088a = new C1889v();

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v$a */
    /* JADX INFO: compiled from: DiskCacheDecision.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/imagepipeline/producers/v$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "message", "<init>", "(Ljava/lang/String;)V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    private C1889v() {
    }

    public static final I5.j a(U5.b imageRequest, I5.j smallDiskCache, I5.j defaultDiskCache, Map<String, I5.j> dynamicDiskCaches) {
        String strF;
        kotlin.jvm.internal.l.g(imageRequest, "imageRequest");
        if (imageRequest.c() == U5.b.EnumC0134b.SMALL) {
            return smallDiskCache;
        }
        if (imageRequest.c() == U5.b.EnumC0134b.DEFAULT) {
            return defaultDiskCache;
        }
        if (imageRequest.c() != U5.b.EnumC0134b.DYNAMIC || dynamicDiskCaches == null || (strF = imageRequest.f()) == null) {
            return null;
        }
        return dynamicDiskCaches.get(strF);
    }
}
