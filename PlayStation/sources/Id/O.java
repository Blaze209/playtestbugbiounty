package Id;

import Md.Q0;
import Vc.EnumC1167f;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: ProtoEnumFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f3979a = new O();

    /* JADX INFO: compiled from: ProtoEnumFlags.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f3982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f3983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f3984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f3985f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int[] f3986g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ int[] f3987h;

        static {
            int[] iArr = new int[p248pd.k.values().length];
            try {
                iArr[p248pd.k.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p248pd.k.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p248pd.k.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p248pd.k.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3980a = iArr;
            int[] iArr2 = new int[Vc.F.values().length];
            try {
                iArr2[Vc.F.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Vc.F.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Vc.F.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Vc.F.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f3981b = iArr2;
            int[] iArr3 = new int[p248pd.x.values().length];
            try {
                iArr3[p248pd.x.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[p248pd.x.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[p248pd.x.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[p248pd.x.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[p248pd.x.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[p248pd.x.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f3982c = iArr3;
            int[] iArr4 = new int[p248pd.c.EnumC0491c.values().length];
            try {
                iArr4[p248pd.c.EnumC0491c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[p248pd.c.EnumC0491c.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[p248pd.c.EnumC0491c.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[p248pd.c.EnumC0491c.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[p248pd.c.EnumC0491c.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[p248pd.c.EnumC0491c.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[p248pd.c.EnumC0491c.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f3983d = iArr4;
            int[] iArr5 = new int[EnumC1167f.values().length];
            try {
                iArr5[EnumC1167f.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[EnumC1167f.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[EnumC1167f.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[EnumC1167f.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[EnumC1167f.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[EnumC1167f.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            f3984e = iArr5;
            int[] iArr6 = new int[pd.s.c.values().length];
            try {
                iArr6[pd.s.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[pd.s.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[pd.s.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f3985f = iArr6;
            int[] iArr7 = new int[pd.q.b.c.values().length];
            try {
                iArr7[pd.q.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[pd.q.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[pd.q.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[pd.q.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f3986g = iArr7;
            int[] iArr8 = new int[Q0.values().length];
            try {
                iArr8[Q0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[Q0.OUT_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[Q0.INVARIANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            f3987h = iArr8;
        }
    }

    private O() {
    }

    public final EnumC1167f a(p248pd.c.EnumC0491c enumC0491c) {
        switch (enumC0491c == null ? -1 : a.f3983d[enumC0491c.ordinal()]) {
            case 1:
                return EnumC1167f.CLASS;
            case 2:
                return EnumC1167f.INTERFACE;
            case 3:
                return EnumC1167f.ENUM_CLASS;
            case 4:
                return EnumC1167f.ENUM_ENTRY;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return EnumC1167f.ANNOTATION_CLASS;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return EnumC1167f.OBJECT;
            default:
                return EnumC1167f.CLASS;
        }
    }

    public final Vc.F b(p248pd.k kVar) {
        int i10 = kVar == null ? -1 : a.f3980a[kVar.ordinal()];
        if (i10 == 1) {
            return Vc.F.FINAL;
        }
        if (i10 == 2) {
            return Vc.F.OPEN;
        }
        if (i10 != 3) {
            return i10 != 4 ? Vc.F.FINAL : Vc.F.SEALED;
        }
        return Vc.F.ABSTRACT;
    }

    public final Q0 c(pd.q.b.c projection) {
        kotlin.jvm.internal.l.g(projection, "projection");
        int i10 = a.f3986g[projection.ordinal()];
        if (i10 == 1) {
            return Q0.IN_VARIANCE;
        }
        if (i10 == 2) {
            return Q0.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return Q0.INVARIANT;
        }
        if (i10 != 4) {
            throw new p262qc.l();
        }
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
    }

    public final Q0 d(pd.s.c variance) {
        kotlin.jvm.internal.l.g(variance, "variance");
        int i10 = a.f3985f[variance.ordinal()];
        if (i10 == 1) {
            return Q0.IN_VARIANCE;
        }
        if (i10 == 2) {
            return Q0.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return Q0.INVARIANT;
        }
        throw new p262qc.l();
    }
}
