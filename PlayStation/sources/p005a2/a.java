package p005a2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p037c1.C;

/* JADX INFO: compiled from: Atom.java */
/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13063a;

    /* JADX INFO: renamed from: a2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Atom.java */
    static final class C0180a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<b> f13065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<C0180a> f13066d;

        public C0180a(int i10, long j10) {
            super(i10);
            this.f13064b = j10;
            this.f13065c = new ArrayList();
            this.f13066d = new ArrayList();
        }

        public void d(C0180a c0180a) {
            this.f13066d.add(c0180a);
        }

        public void e(b bVar) {
            this.f13065c.add(bVar);
        }

        public C0180a f(int i10) {
            int size = this.f13066d.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0180a c0180a = this.f13066d.get(i11);
                if (c0180a.f13063a == i10) {
                    return c0180a;
                }
            }
            return null;
        }

        public b g(int i10) {
            int size = this.f13065c.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f13065c.get(i11);
                if (bVar.f13063a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p005a2.a
        public String toString() {
            return a.a(this.f13063a) + " leaves: " + Arrays.toString(this.f13065c.toArray()) + " containers: " + Arrays.toString(this.f13066d.toArray());
        }
    }

    /* JADX INFO: compiled from: Atom.java */
    static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C f13067b;

        public b(int i10, C c10) {
            super(i10);
            this.f13067b = c10;
        }
    }

    public a(int i10) {
        this.f13063a = i10;
    }

    public static String a(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public static int b(int i10) {
        return i10 & 16777215;
    }

    public static int c(int i10) {
        return (i10 >> 24) & 255;
    }

    public String toString() {
        return a(this.f13063a);
    }
}
