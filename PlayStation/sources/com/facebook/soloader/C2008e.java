package com.facebook.soloader;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.soloader.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DirectSplitSoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2008e extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f26140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected q f26141b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Set<String> f26142c = null;

    public C2008e(String str) {
        this.f26140a = str;
    }

    static String g(String str) {
        if ("base".equals(str)) {
            return SoLoader.f26120d.getApplicationInfo().sourceDir;
        }
        String[] strArr = SoLoader.f26120d.getApplicationInfo().splitSourceDirs;
        if (strArr == null) {
            throw new IllegalStateException("No splits avaiable");
        }
        String str2 = "split_" + str + ".apk";
        for (String str3 : strArr) {
            if (str3.endsWith(str2)) {
                return str3;
            }
        }
        throw new IllegalStateException("Could not find " + str + " split");
    }

    @Override // com.facebook.soloader.E
    public String c() {
        return "DirectSplitSoSource";
    }

    @Override // com.facebook.soloader.E
    public int d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        Set<String> set = this.f26142c;
        if (set == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (set.contains(str)) {
            return h(str, i10);
        }
        return 0;
    }

    @Override // com.facebook.soloader.E
    protected void e(int i10) throws IOException {
        InputStream inputStreamOpen = SoLoader.f26120d.getAssets().open(this.f26140a + ".soloader-manifest");
        try {
            this.f26141b = q.b(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            this.f26142c = new HashSet(this.f26141b.f26170b);
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String f(String str) {
        Set<String> set = this.f26142c;
        if (set == null || this.f26141b == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (!set.contains(str)) {
            return null;
        }
        return g(this.f26140a) + "!/lib/" + this.f26141b.f26169a + "/" + str;
    }

    @SuppressLint({"MissingSoLoaderLibrary"})
    protected int h(String str, int i10) {
        String strF = f(str);
        strF.getClass();
        System.load(strF);
        return 1;
    }
}
