package p004a1;

import S8.j;
import Z0.C1276u;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p037c1.S;

/* JADX INFO: compiled from: AudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f13012a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: compiled from: AudioProcessor.java */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f13013e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f13017d;

        public a(C1276u c1276u) {
            this(c1276u.f12314C, c1276u.f12313B, c1276u.f12315D);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f13014a == aVar.f13014a && this.f13015b == aVar.f13015b && this.f13016c == aVar.f13016c;
        }

        public int hashCode() {
            return j.b(Integer.valueOf(this.f13014a), Integer.valueOf(this.f13015b), Integer.valueOf(this.f13016c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f13014a + ", channelCount=" + this.f13015b + ", encoding=" + this.f13016c + ']';
        }

        public a(int i10, int i11, int i12) {
            this.f13014a = i10;
            this.f13015b = i11;
            this.f13016c = i12;
            this.f13017d = S.P0(i12) ? S.q0(i12, i11) : -1;
        }
    }

    /* JADX INFO: renamed from: a1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioProcessor.java */
    public static final class C0179b extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final a f13018q;

        public C0179b(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public C0179b(String str, a aVar) {
            super(str + " " + aVar);
            this.f13018q = aVar;
        }
    }

    boolean c();

    ByteBuffer d();

    void e(ByteBuffer byteBuffer);

    boolean f();

    void flush();

    a g(a aVar);

    void h();

    void reset();
}
