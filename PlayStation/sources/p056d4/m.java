package p056d4;

import java.util.Queue;
import p284s4.g;
import p284s4.k;

/* JADX INFO: compiled from: ModelCache.java */
/* JADX INFO: loaded from: classes.dex */
public class m<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<b<A>, B> f30899a;

    /* JADX INFO: compiled from: ModelCache.java */
    class a extends g<b<A>, B> {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p284s4.g
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b<A> bVar, B b10) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: ModelCache.java */
    static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f30901d = k.f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f30902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f30903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f30904c;

        private b() {
        }

        static <A> b<A> a(A a10, int i10, int i11) {
            b<A> bVar;
            Queue<b<?>> queue = f30901d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a10, i10, i11);
            return bVar;
        }

        private void b(A a10, int i10, int i11) {
            this.f30904c = a10;
            this.f30903b = i10;
            this.f30902a = i11;
        }

        public void c() {
            Queue<b<?>> queue = f30901d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f30903b == bVar.f30903b && this.f30902a == bVar.f30902a && this.f30904c.equals(bVar.f30904c);
        }

        public int hashCode() {
            return (((this.f30902a * 31) + this.f30903b) * 31) + this.f30904c.hashCode();
        }
    }

    public m(long j10) {
        this.f30899a = new a(j10);
    }

    public B a(A a10, int i10, int i11) {
        b<A> bVarA = b.a(a10, i10, i11);
        B bG = this.f30899a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a10, int i10, int i11, B b10) {
        this.f30899a.k(b.a(a10, i10, i11), b10);
    }
}
