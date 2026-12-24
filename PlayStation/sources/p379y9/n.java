package p379y9;

import B9.c;
import B9.d;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.s;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: compiled from: Streams.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n {
    public static k a(B9.a aVar) {
        boolean z10;
        try {
            try {
                aVar.J1();
                z10 = false;
                try {
                    return com.google.gson.internal.bind.n.f29026V.b(aVar);
                } catch (EOFException e10) {
                    e = e10;
                    if (z10) {
                        return m.f29085q;
                    }
                    throw new s(e);
                }
            } catch (EOFException e11) {
                e = e11;
                z10 = true;
            }
        } catch (d e12) {
            throw new s(e12);
        } catch (IOException e13) {
            throw new l(e13);
        } catch (NumberFormatException e14) {
            throw new s(e14);
        }
    }

    public static void b(k kVar, c cVar) {
        com.google.gson.internal.bind.n.f29026V.d(cVar, kVar);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    /* JADX INFO: compiled from: Streams.java */
    private static final class b extends Writer {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Appendable f50045q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final a f50046u = new a();

        /* JADX INFO: compiled from: Streams.java */
        private static class a implements CharSequence {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private char[] f50047q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private String f50048u;

            private a() {
            }

            void a(char[] cArr) {
                this.f50047q = cArr;
                this.f50048u = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.f50047q[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f50047q.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.f50047q, i10, i11 - i10);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f50048u == null) {
                    this.f50048u = new String(this.f50047q);
                }
                return this.f50048u;
            }
        }

        b(Appendable appendable) {
            this.f50045q = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) throws IOException {
            this.f50046u.a(cArr);
            this.f50045q.append(this.f50046u, i10, i11 + i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f50045q.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i10) throws IOException {
            this.f50045q.append((char) i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i10, int i11) throws IOException {
            this.f50045q.append(charSequence, i10, i11);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i10, int i11) throws IOException {
            Objects.requireNonNull(str);
            this.f50045q.append(str, i10, i11 + i10);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
