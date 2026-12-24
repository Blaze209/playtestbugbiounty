package p176l1;

import Z0.C1259c;
import Z0.C1262f;
import Z0.C1276u;
import Z0.M;
import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;
import p037c1.InterfaceC1778e;
import p161k1.B1;

/* JADX INFO: renamed from: l1.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioSink.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2950y {

    /* JADX INFO: renamed from: l1.y$a */
    /* JADX INFO: compiled from: AudioSink.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f38961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f38962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f38963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f38964f;

        public a(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
            this.f38959a = i10;
            this.f38960b = i11;
            this.f38961c = i12;
            this.f38962d = z10;
            this.f38963e = z11;
            this.f38964f = i13;
        }
    }

    /* JADX INFO: renamed from: l1.y$c */
    /* JADX INFO: compiled from: AudioSink.java */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f38966q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final boolean f38967u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final C1276u f38968v;

        public c(int i10, int i11, int i12, int i13, C1276u c1276u, boolean z10, Exception exc) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append("Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(")");
            sb2.append(" ");
            sb2.append(c1276u);
            sb2.append(z10 ? " (recoverable)" : "");
            super(sb2.toString(), exc);
            this.f38966q = i10;
            this.f38967u = z10;
            this.f38968v = c1276u;
        }
    }

    /* JADX INFO: renamed from: l1.y$e */
    /* JADX INFO: compiled from: AudioSink.java */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final long f38969q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final long f38970u;

        public e(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
            this.f38969q = j10;
            this.f38970u = j11;
        }
    }

    /* JADX INFO: renamed from: l1.y$f */
    /* JADX INFO: compiled from: AudioSink.java */
    public static final class f extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f38971q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final boolean f38972u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final C1276u f38973v;

        public f(int i10, C1276u c1276u, boolean z10) {
            super("AudioTrack write failed: " + i10);
            this.f38972u = z10;
            this.f38971q = i10;
            this.f38973v = c1276u;
        }
    }

    void A(C1262f c1262f);

    void B(boolean z10);

    void a();

    boolean b(C1276u c1276u);

    void d();

    void e();

    boolean f();

    void flush();

    boolean g();

    default C2937k h(C1276u c1276u) {
        return C2937k.f38921d;
    }

    void i(M m10);

    void j(int i10);

    M m();

    void n(float f10);

    long o(boolean z10);

    void p();

    void reset();

    void s(d dVar);

    void t();

    void u(C1276u c1276u, int i10, int[] iArr);

    void w();

    void x(C1259c c1259c);

    int y(C1276u c1276u);

    boolean z(ByteBuffer byteBuffer, long j10, int i10);

    /* JADX INFO: renamed from: l1.y$b */
    /* JADX INFO: compiled from: AudioSink.java */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final C1276u f38965q;

        public b(Throwable th, C1276u c1276u) {
            super(th);
            this.f38965q = c1276u;
        }

        public b(String str, C1276u c1276u) {
            super(str);
            this.f38965q = c1276u;
        }
    }

    /* JADX INFO: renamed from: l1.y$d */
    /* JADX INFO: compiled from: AudioSink.java */
    public interface d {
        void g(int i10, long j10, long j11);

        void i();

        void q(boolean z10);

        default void e() {
        }

        default void f() {
        }

        default void h() {
        }

        default void j() {
        }

        default void a(long j10) {
        }

        default void b(a aVar) {
        }

        default void c(a aVar) {
        }

        default void d(Exception exc) {
        }
    }

    default void release() {
    }

    default void c(AudioDeviceInfo audioDeviceInfo) {
    }

    default void l(int i10) {
    }

    default void q(long j10) {
    }

    default void r(InterfaceC1778e interfaceC1778e) {
    }

    default void v(B1 b10) {
    }

    default void k(int i10, int i11) {
    }
}
