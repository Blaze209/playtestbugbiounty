package p278rd;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import p248pd.j;
import p248pd.k;
import p248pd.x;

/* JADX INFO: compiled from: Flags.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final C0512b f45810A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final C0512b f45811B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final C0512b f45812C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final C0512b f45813D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final C0512b f45814E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C0512b f45815F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C0512b f45816G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C0512b f45817H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C0512b f45818I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C0512b f45819J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C0512b f45820K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0512b f45821L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C0512b f45822M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C0512b f45823N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final C0512b f45824O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final C0512b f45825P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0512b f45826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0512b f45827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0512b f45828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d<x> f45829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d<k> f45830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d<p248pd.c.EnumC0491c> f45831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0512b f45832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0512b f45833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0512b f45834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0512b f45835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0512b f45836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0512b f45837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0512b f45838m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0512b f45839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0512b f45840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d<j> f45841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0512b f45842q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0512b f45843r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0512b f45844s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0512b f45845t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0512b f45846u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0512b f45847v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C0512b f45848w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C0512b f45849x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C0512b f45850y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C0512b f45851z;

    /* JADX INFO: renamed from: rd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flags.java */
    public static class C0512b extends d<Boolean> {
        public C0512b(int i10) {
            super(i10, 1);
        }

        @Override // rd.b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean d(int i10) {
            return Boolean.valueOf((i10 & (1 << this.f45853a)) != 0);
        }

        @Override // rd.b.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f45853a;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: Flags.java */
    private static class c<E extends wd.j.a> extends d<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final E[] f45852c;

        public c(int i10, E[] eArr) {
            super(i10, g(eArr));
            this.f45852c = eArr;
        }

        private static /* synthetic */ void f(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        private static <E> int g(E[] eArr) {
            if (eArr == null) {
                f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    return i10 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        @Override // rd.b.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public E d(int i10) {
            int i11 = (1 << this.f45854b) - 1;
            int i12 = this.f45853a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (E e10 : this.f45852c) {
                if (e10.a() == i13) {
                    return e10;
                }
            }
            return null;
        }

        @Override // rd.b.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int e(E e10) {
            return e10.a() << this.f45853a;
        }
    }

    /* JADX INFO: compiled from: Flags.java */
    public static abstract class d<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f45854b;

        /* JADX WARN: Incorrect types in method signature: <E::Lwd/j$a;>(Lrd/b$d<*>;[TE;)Lrd/b$d<TE;>; */
        public static d a(d dVar, wd.j.a[] aVarArr) {
            return new c(dVar.f45853a + dVar.f45854b, aVarArr);
        }

        public static C0512b b(d<?> dVar) {
            return new C0512b(dVar.f45853a + dVar.f45854b);
        }

        public static C0512b c() {
            return new C0512b(0);
        }

        public abstract E d(int i10);

        public abstract int e(E e10);

        private d(int i10, int i11) {
            this.f45853a = i10;
            this.f45854b = i11;
        }
    }

    static {
        C0512b c0512bC = d.c();
        f45826a = c0512bC;
        f45827b = d.b(c0512bC);
        C0512b c0512bC2 = d.c();
        f45828c = c0512bC2;
        d<x> dVarA = d.a(c0512bC2, x.values());
        f45829d = dVarA;
        d<k> dVarA2 = d.a(dVarA, k.values());
        f45830e = dVarA2;
        d<p248pd.c.EnumC0491c> dVarA3 = d.a(dVarA2, p248pd.c.EnumC0491c.values());
        f45831f = dVarA3;
        C0512b c0512bB = d.b(dVarA3);
        f45832g = c0512bB;
        C0512b c0512bB2 = d.b(c0512bB);
        f45833h = c0512bB2;
        C0512b c0512bB3 = d.b(c0512bB2);
        f45834i = c0512bB3;
        C0512b c0512bB4 = d.b(c0512bB3);
        f45835j = c0512bB4;
        C0512b c0512bB5 = d.b(c0512bB4);
        f45836k = c0512bB5;
        C0512b c0512bB6 = d.b(c0512bB5);
        f45837l = c0512bB6;
        f45838m = d.b(c0512bB6);
        C0512b c0512bB7 = d.b(dVarA);
        f45839n = c0512bB7;
        f45840o = d.b(c0512bB7);
        d<j> dVarA4 = d.a(dVarA2, j.values());
        f45841p = dVarA4;
        C0512b c0512bB8 = d.b(dVarA4);
        f45842q = c0512bB8;
        C0512b c0512bB9 = d.b(c0512bB8);
        f45843r = c0512bB9;
        C0512b c0512bB10 = d.b(c0512bB9);
        f45844s = c0512bB10;
        C0512b c0512bB11 = d.b(c0512bB10);
        f45845t = c0512bB11;
        C0512b c0512bB12 = d.b(c0512bB11);
        f45846u = c0512bB12;
        C0512b c0512bB13 = d.b(c0512bB12);
        f45847v = c0512bB13;
        C0512b c0512bB14 = d.b(c0512bB13);
        f45848w = c0512bB14;
        f45849x = d.b(c0512bB14);
        C0512b c0512bB15 = d.b(dVarA4);
        f45850y = c0512bB15;
        C0512b c0512bB16 = d.b(c0512bB15);
        f45851z = c0512bB16;
        C0512b c0512bB17 = d.b(c0512bB16);
        f45810A = c0512bB17;
        C0512b c0512bB18 = d.b(c0512bB17);
        f45811B = c0512bB18;
        C0512b c0512bB19 = d.b(c0512bB18);
        f45812C = c0512bB19;
        C0512b c0512bB20 = d.b(c0512bB19);
        f45813D = c0512bB20;
        C0512b c0512bB21 = d.b(c0512bB20);
        f45814E = c0512bB21;
        C0512b c0512bB22 = d.b(c0512bB21);
        f45815F = c0512bB22;
        f45816G = d.b(c0512bB22);
        C0512b c0512bB23 = d.b(c0512bC2);
        f45817H = c0512bB23;
        C0512b c0512bB24 = d.b(c0512bB23);
        f45818I = c0512bB24;
        f45819J = d.b(c0512bB24);
        C0512b c0512bB25 = d.b(dVarA2);
        f45820K = c0512bB25;
        C0512b c0512bB26 = d.b(c0512bB25);
        f45821L = c0512bB26;
        f45822M = d.b(c0512bB26);
        C0512b c0512bC3 = d.c();
        f45823N = c0512bC3;
        f45824O = d.b(c0512bC3);
        f45825P = d.c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 == 5) {
            objArr[0] = "modality";
        } else if (i10 == 6) {
            objArr[0] = "memberKind";
        } else if (i10 == 8) {
            objArr[0] = "modality";
        } else if (i10 == 9) {
            objArr[0] = "memberKind";
        } else if (i10 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "getFunctionFlags";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static int b(boolean z10, x xVar, k kVar, boolean z11, boolean z12, boolean z13) {
        if (xVar == null) {
            a(10);
        }
        if (kVar == null) {
            a(11);
        }
        return f45828c.e(Boolean.valueOf(z10)) | f45830e.e(kVar) | f45829d.e(xVar) | f45820K.e(Boolean.valueOf(z11)) | f45821L.e(Boolean.valueOf(z12)) | f45822M.e(Boolean.valueOf(z13));
    }
}
