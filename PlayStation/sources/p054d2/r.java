package p054d2;

import T8.AbstractC1093y;
import Z0.C1276u;
import java.util.Objects;
import p037c1.InterfaceC1782i;

/* JADX INFO: compiled from: SubtitleParser.java */
/* JADX INFO: loaded from: classes.dex */
public interface r {

    /* JADX INFO: compiled from: SubtitleParser.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30803a = new C0375a();

        /* JADX INFO: renamed from: d2.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubtitleParser.java */
        class C0375a implements a {
            C0375a() {
            }

            @Override // d2.r.a
            public r a(C1276u c1276u) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }

            @Override // d2.r.a
            public boolean b(C1276u c1276u) {
                return false;
            }

            @Override // d2.r.a
            public int c(C1276u c1276u) {
                return 1;
            }
        }

        r a(C1276u c1276u);

        boolean b(C1276u c1276u);

        int c(C1276u c1276u);
    }

    /* JADX INFO: compiled from: SubtitleParser.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f30804c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f30805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f30806b;

        private b(long j10, boolean z10) {
            this.f30805a = j10;
            this.f30806b = z10;
        }

        public static b b() {
            return f30804c;
        }

        public static b c(long j10) {
            return new b(j10, true);
        }
    }

    default j a(byte[] bArr, int i10, int i11) {
        final AbstractC1093y.a aVarS = AbstractC1093y.s();
        b bVar = b.f30804c;
        Objects.requireNonNull(aVarS);
        b(bArr, i10, i11, bVar, new InterfaceC1782i() { // from class: d2.q
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                aVarS.a((d) obj);
            }
        });
        return new f(aVarS.k());
    }

    void b(byte[] bArr, int i10, int i11, b bVar, InterfaceC1782i<d> interfaceC1782i);

    int c();

    default void reset() {
    }
}
