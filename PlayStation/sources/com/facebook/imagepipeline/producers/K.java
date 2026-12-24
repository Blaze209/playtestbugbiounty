package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalContentUriThumbnailFetchProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class K extends M implements v0<O5.j> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class<?> f23845d = K.class;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f23846e = {"_id", "_data"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f23847f = {"_data"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Rect f23848g = new Rect(0, 0, 512, 384);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Rect f23849h = new Rect(0, 0, 96, 96);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f23850c;

    public K(Executor executor, O4.i iVar, ContentResolver contentResolver) {
        super(executor, iVar);
        this.f23850c = contentResolver;
    }

    private O5.j g(Uri uri, J5.f fVar) {
        Cursor cursorQuery;
        O5.j jVarJ;
        if (fVar == null || (cursorQuery = this.f23850c.query(uri, f23846e, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (jVarJ = j(fVar, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))) == null) {
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                jVarJ.L1(i(cursorQuery.getString(columnIndex)));
            }
            return jVarJ;
        } finally {
            cursorQuery.close();
        }
    }

    private static int h(String str) {
        if (str == null) {
            return -1;
        }
        return (int) new File(str).length();
    }

    private static int i(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Z5.f.a(new ExifInterface(str).getAttributeInt("Orientation", 1));
        } catch (IOException e10) {
            M4.a.l(f23845d, e10, "Unable to retrieve thumbnail rotation for %s", str);
            return 0;
        }
    }

    private O5.j j(J5.f fVar, long j10) {
        Cursor cursorQueryMiniThumbnail;
        int columnIndex;
        int iK = k(fVar);
        if (iK == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.f23850c, j10, iK, f23847f)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String str = (String) L4.k.g(cursorQueryMiniThumbnail.getString(columnIndex));
                if (new File(str).exists()) {
                    return e(new FileInputStream(str), h(str));
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }

    private static int k(J5.f fVar) {
        Rect rect = f23849h;
        if (w0.b(rect.width(), rect.height(), fVar)) {
            return 3;
        }
        Rect rect2 = f23848g;
        return w0.b(rect2.width(), rect2.height(), fVar) ? 1 : 0;
    }

    @Override // com.facebook.imagepipeline.producers.v0
    public boolean a(J5.f fVar) {
        Rect rect = f23848g;
        return w0.b(rect.width(), rect.height(), fVar);
    }

    @Override // com.facebook.imagepipeline.producers.M
    protected O5.j d(U5.b bVar) {
        Uri uriV = bVar.v();
        if (T4.f.j(uriV)) {
            return g(uriV, bVar.r());
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.producers.M
    protected String f() {
        return "LocalContentUriThumbnailFetchProducer";
    }
}
