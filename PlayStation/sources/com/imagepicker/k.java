package com.imagepicker;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: VideoMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f29177e;

    public k(Uri uri, Context context) {
        try {
            a aVar = new a();
            try {
                aVar.setDataSource(context, uri);
                String strExtractMetadata = aVar.extractMetadata(9);
                String strExtractMetadata2 = aVar.extractMetadata(20);
                String strExtractMetadata3 = aVar.extractMetadata(5);
                if (strExtractMetadata != null) {
                    this.f29176d = Math.round(Float.parseFloat(strExtractMetadata)) / 1000;
                }
                if (strExtractMetadata2 != null) {
                    this.f29177e = Integer.parseInt(strExtractMetadata2);
                }
                int i10 = 0;
                if (strExtractMetadata3 != null) {
                    this.f29155a = a(strExtractMetadata3.substring(0, strExtractMetadata3.indexOf(".")) + "+GMT", "yyyyMMdd'T'HHmmss+zzz");
                }
                String strExtractMetadata4 = aVar.extractMetadata(18);
                String strExtractMetadata5 = aVar.extractMetadata(19);
                if (strExtractMetadata5 != null && strExtractMetadata4 != null) {
                    String strExtractMetadata6 = aVar.extractMetadata(24);
                    if (strExtractMetadata6 != null) {
                        i10 = Integer.parseInt(strExtractMetadata6);
                    }
                    if (i10 == 90 || i10 == 270) {
                        this.f29157c = Integer.parseInt(strExtractMetadata5);
                        this.f29156b = Integer.parseInt(strExtractMetadata4);
                    } else {
                        this.f29157c = Integer.parseInt(strExtractMetadata4);
                        this.f29156b = Integer.parseInt(strExtractMetadata5);
                    }
                }
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public int b() {
        return this.f29177e;
    }

    public String c() {
        return this.f29155a;
    }

    public int d() {
        return this.f29176d;
    }

    public int e() {
        return this.f29156b;
    }

    public int f() {
        return this.f29157c;
    }
}
