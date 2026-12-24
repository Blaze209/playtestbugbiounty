package Md;

import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: TypeProjectionImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class G0 extends F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q0 f6058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U f6059b;

    public G0(Q0 q10, U u10) {
        if (q10 == null) {
            c(0);
        }
        if (u10 == null) {
            c(1);
        }
        this.f6058a = q10;
        this.f6059b = u10;
    }

    private static /* synthetic */ void c(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Md.E0
    public Q0 a() {
        Q0 q10 = this.f6058a;
        if (q10 == null) {
            c(4);
        }
        return q10;
    }

    @Override // Md.E0
    public boolean b() {
        return false;
    }

    @Override // Md.E0
    public U getType() {
        U u10 = this.f6059b;
        if (u10 == null) {
            c(5);
        }
        return u10;
    }

    @Override // Md.E0
    public E0 s(Nd.g gVar) {
        if (gVar == null) {
            c(6);
        }
        return new G0(this.f6058a, gVar.a(this.f6059b));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G0(U u10) {
        this(Q0.INVARIANT, u10);
        if (u10 == null) {
            c(2);
        }
    }
}
