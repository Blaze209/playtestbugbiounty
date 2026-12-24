package Td;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.AbstractC3168b;
import p277rc.C3175i;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> extends c<T> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f8862v = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f8863q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8864u;

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class b extends AbstractC3168b<T> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f8865v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ d<T> f8866w;

        b(d<T> dVar) {
            this.f8866w = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p277rc.AbstractC3168b
        protected void c() {
            do {
                int i10 = this.f8865v + 1;
                this.f8865v = i10;
                if (i10 >= ((d) this.f8866w).f8863q.length) {
                    break;
                }
            } while (((d) this.f8866w).f8863q[this.f8865v] == null);
            if (this.f8865v >= ((d) this.f8866w).f8863q.length) {
                d();
                return;
            }
            Object obj = ((d) this.f8866w).f8863q[this.f8865v];
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            g(obj);
        }
    }

    private d(Object[] objArr, int i10) {
        super(null);
        this.f8863q = objArr;
        this.f8864u = i10;
    }

    private final void n(int i10) {
        Object[] objArr = this.f8863q;
        if (objArr.length > i10) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i10);
        Object[] objArrCopyOf = Arrays.copyOf(this.f8863q, length);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        this.f8863q = objArrCopyOf;
    }

    @Override // Td.c
    public int b() {
        return this.f8864u;
    }

    @Override // Td.c
    public void c(int i10, T value) {
        kotlin.jvm.internal.l.g(value, "value");
        n(i10);
        if (this.f8863q[i10] == null) {
            this.f8864u = b() + 1;
        }
        this.f8863q[i10] = value;
    }

    @Override // Td.c
    public T get(int i10) {
        return (T) C3175i.K(this.f8863q, i10);
    }

    @Override // Td.c, java.lang.Iterable
    public Iterator<T> iterator() {
        return new b(this);
    }

    public d() {
        this(new Object[20], 0);
    }
}
