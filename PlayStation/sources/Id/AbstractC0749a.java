package Id;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: renamed from: Id.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0749a<A> implements InterfaceC0756h<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Hd.a f4008a;

    /* JADX INFO: renamed from: Id.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractAnnotationLoader.kt */
    public /* synthetic */ class C0056a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4009a;

        static {
            int[] iArr = new int[EnumC0752d.values().length];
            try {
                iArr[EnumC0752d.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0752d.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0752d.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4009a = iArr;
        }
    }

    public AbstractC0749a(Hd.a protocol) {
        kotlin.jvm.internal.l.g(protocol, "protocol");
        this.f4008a = protocol;
    }

    @Override // Id.InterfaceC0756h
    public List<A> a(p248pd.s proto, p278rd.c nameResolver) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        List listL = (List) proto.w(this.f4008a.p());
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> b(N container, p248pd.n proto) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(proto, "proto");
        wd.i.f<p248pd.n, List<p248pd.b>> fVarJ = this.f4008a.j();
        List listL = fVarJ != null ? (List) proto.w(fVarJ) : null;
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> c(N container, p248pd.n proto) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(proto, "proto");
        wd.i.f<p248pd.n, List<p248pd.b>> fVarK = this.f4008a.k();
        List listL = fVarK != null ? (List) proto.w(fVarK) : null;
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> e(N container, p353wd.q proto, EnumC0752d kind) {
        List listL;
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(kind, "kind");
        if (proto instanceof p248pd.d) {
            listL = (List) ((p248pd.d) proto).w(this.f4008a.c());
        } else if (proto instanceof p248pd.i) {
            listL = (List) ((p248pd.i) proto).w(this.f4008a.f());
        } else {
            if (!(proto instanceof p248pd.n)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = C0056a.f4009a[kind.ordinal()];
            if (i10 == 1) {
                listL = (List) ((p248pd.n) proto).w(this.f4008a.i());
            } else if (i10 == 2) {
                listL = (List) ((p248pd.n) proto).w(this.f4008a.m());
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listL = (List) ((p248pd.n) proto).w(this.f4008a.n());
            }
        }
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> f(N container, p353wd.q callableProto, EnumC0752d kind, int i10, p248pd.u proto) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(callableProto, "callableProto");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(proto, "proto");
        List listL = (List) proto.w(this.f4008a.h());
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> g(p248pd.q proto, p278rd.c nameResolver) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        List listL = (List) proto.w(this.f4008a.o());
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> h(N container, p353wd.q proto, EnumC0752d kind) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(kind, "kind");
        List listL = null;
        if (proto instanceof p248pd.i) {
            wd.i.f<p248pd.i, List<p248pd.b>> fVarG = this.f4008a.g();
            if (fVarG != null) {
                listL = (List) ((p248pd.i) proto).w(fVarG);
            }
        } else {
            if (!(proto instanceof p248pd.n)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = C0056a.f4009a[kind.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            wd.i.f<p248pd.n, List<p248pd.b>> fVarL = this.f4008a.l();
            if (fVarL != null) {
                listL = (List) ((p248pd.n) proto).w(fVarL);
            }
        }
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> k(N.a container) {
        kotlin.jvm.internal.l.g(container, "container");
        List listL = (List) container.f().w(this.f4008a.a());
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // Id.InterfaceC0756h
    public List<A> l(N container, p248pd.g proto) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(proto, "proto");
        List listL = (List) proto.w(this.f4008a.d());
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(i((p248pd.b) it.next(), container.b()));
        }
        return arrayList;
    }

    protected final Hd.a m() {
        return this.f4008a;
    }
}
