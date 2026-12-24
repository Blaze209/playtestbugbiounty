package p325v0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import p340w0.f;

/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f47745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b[] f47746b;

        @Deprecated
        public a(int i10, b[] bVarArr) {
            this.f47745a = i10;
            this.f47746b = bVarArr;
        }

        static a a(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] b() {
            return this.f47746b;
        }

        public int c() {
            return this.f47745a;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f47747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f47749c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f47750d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f47751e;

        @Deprecated
        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f47747a = (Uri) f.g(uri);
            this.f47748b = i10;
            this.f47749c = i11;
            this.f47750d = z10;
            this.f47751e = i12;
        }

        static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f47751e;
        }

        public int c() {
            return this.f47748b;
        }

        public Uri d() {
            return this.f47747a;
        }

        public int e() {
            return this.f47749c;
        }

        public boolean f() {
            return this.f47750d;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class c {
        public void a(int i10) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return androidx.core.graphics.g.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) {
        return d.e(context, eVar, cancellationSignal);
    }

    public static Typeface c(Context context, e eVar, int i10, boolean z10, int i11, Handler handler, c cVar) {
        p325v0.a aVar = new p325v0.a(cVar, handler);
        return z10 ? f.e(context, eVar, aVar, i10, i11) : f.d(context, eVar, i10, null, aVar);
    }
}
