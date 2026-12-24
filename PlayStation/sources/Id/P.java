package Id;

import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.InterfaceC1163b;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class P {

    /* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f3990c;

        static {
            int[] iArr = new int[p248pd.j.values().length];
            try {
                iArr[p248pd.j.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p248pd.j.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p248pd.j.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p248pd.j.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3988a = iArr;
            int[] iArr2 = new int[InterfaceC1163b.a.values().length];
            try {
                iArr2[InterfaceC1163b.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InterfaceC1163b.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InterfaceC1163b.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InterfaceC1163b.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f3989b = iArr2;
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
            f3990c = iArr3;
        }
    }

    public static final AbstractC1181u a(O o10, p248pd.x xVar) {
        kotlin.jvm.internal.l.g(o10, "<this>");
        switch (xVar == null ? -1 : a.f3990c[xVar.ordinal()]) {
            case 1:
                AbstractC1181u INTERNAL = C1180t.f10135d;
                kotlin.jvm.internal.l.f(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                AbstractC1181u PRIVATE = C1180t.f10132a;
                kotlin.jvm.internal.l.f(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                AbstractC1181u PRIVATE_TO_THIS = C1180t.f10133b;
                kotlin.jvm.internal.l.f(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                AbstractC1181u PROTECTED = C1180t.f10134c;
                kotlin.jvm.internal.l.f(PROTECTED, "PROTECTED");
                return PROTECTED;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                AbstractC1181u PUBLIC = C1180t.f10136e;
                kotlin.jvm.internal.l.f(PUBLIC, "PUBLIC");
                return PUBLIC;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                AbstractC1181u LOCAL = C1180t.f10137f;
                kotlin.jvm.internal.l.f(LOCAL, "LOCAL");
                return LOCAL;
            default:
                AbstractC1181u PRIVATE2 = C1180t.f10132a;
                kotlin.jvm.internal.l.f(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static final InterfaceC1163b.a b(O o10, p248pd.j jVar) {
        kotlin.jvm.internal.l.g(o10, "<this>");
        int i10 = jVar == null ? -1 : a.f3988a[jVar.ordinal()];
        if (i10 == 1) {
            return InterfaceC1163b.a.DECLARATION;
        }
        if (i10 == 2) {
            return InterfaceC1163b.a.FAKE_OVERRIDE;
        }
        if (i10 != 3) {
            return i10 != 4 ? InterfaceC1163b.a.DECLARATION : InterfaceC1163b.a.SYNTHESIZED;
        }
        return InterfaceC1163b.a.DELEGATION;
    }
}
