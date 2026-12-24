package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MetadataRepo.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.b f16635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f16636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f16637c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f16638d;

    /* JADX INFO: compiled from: MetadataRepo.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<a> f16639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f16640b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray<a> sparseArray = this.f16639a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        final o b() {
            return this.f16640b;
        }

        void c(o oVar, int i10, int i11) {
            a aVarA = a(oVar.b(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f16639a.put(oVar.b(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(oVar, i10 + 1, i11);
            } else {
                aVarA.f16640b = oVar;
            }
        }

        a(int i10) {
            this.f16639a = new SparseArray<>(i10);
        }
    }

    private n(Typeface typeface, N0.b bVar) {
        this.f16638d = typeface;
        this.f16635a = bVar;
        this.f16636b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(N0.b bVar) {
        int iK = bVar.k();
        for (int i10 = 0; i10 < iK; i10++) {
            o oVar = new o(this, i10);
            Character.toChars(oVar.f(), this.f16636b, i10 * 2);
            h(oVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            androidx.core.os.l.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            androidx.core.os.l.b();
        }
    }

    public char[] c() {
        return this.f16636b;
    }

    public N0.b d() {
        return this.f16635a;
    }

    int e() {
        return this.f16635a.l();
    }

    a f() {
        return this.f16637c;
    }

    Typeface g() {
        return this.f16638d;
    }

    void h(o oVar) {
        p340w0.f.h(oVar, "emoji metadata cannot be null");
        p340w0.f.b(oVar.c() > 0, "invalid metadata codepoint length");
        this.f16637c.c(oVar, 0, oVar.c() - 1);
    }
}
