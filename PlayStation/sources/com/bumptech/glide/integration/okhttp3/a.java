package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import com.bumptech.glide.j;
import java.io.InputStream;
import p056d4.g;
import p209n4.c;

/* JADX INFO: compiled from: OkHttpLibraryGlideModule.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {
    @Override // p209n4.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, j jVar) {
        jVar.t(g.class, InputStream.class, new b.a());
    }
}
