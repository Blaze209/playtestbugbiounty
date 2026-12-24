package p220o0;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import p205n0.d;
import p205n0.i;

/* JADX INFO: compiled from: Guideline.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends e {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    protected float f41485w0 = -1.0f;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    protected int f41486x0 = -1;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    protected int f41487y0 = -1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private d f41488z0 = this.f41339C;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f41483A0 = 0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f41484B0 = 0;

    /* JADX INFO: compiled from: Guideline.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41489a;

        static {
            int[] iArr = new int[d.b.values().length];
            f41489a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41489a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41489a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41489a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41489a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41489a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41489a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f41489a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f41489a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public h() {
        this.f41347K.clear();
        this.f41347K.add(this.f41488z0);
        int length = this.f41346J.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f41346J[i10] = this.f41488z0;
        }
    }

    @Override // p220o0.e
    public void J0(d dVar) {
        if (G() == null) {
            return;
        }
        int iX = dVar.x(this.f41488z0);
        if (this.f41483A0 == 1) {
            F0(iX);
            G0(0);
            h0(G().v());
            E0(0);
            return;
        }
        F0(0);
        G0(iX);
        E0(G().P());
        h0(0);
    }

    public int K0() {
        return this.f41483A0;
    }

    public int L0() {
        return this.f41486x0;
    }

    public int M0() {
        return this.f41487y0;
    }

    public float N0() {
        return this.f41485w0;
    }

    public void O0(int i10) {
        if (i10 > -1) {
            this.f41485w0 = -1.0f;
            this.f41486x0 = i10;
            this.f41487y0 = -1;
        }
    }

    public void P0(int i10) {
        if (i10 > -1) {
            this.f41485w0 = -1.0f;
            this.f41486x0 = -1;
            this.f41487y0 = i10;
        }
    }

    public void Q0(float f10) {
        if (f10 > -1.0f) {
            this.f41485w0 = f10;
            this.f41486x0 = -1;
            this.f41487y0 = -1;
        }
    }

    public void R0(int i10) {
        if (this.f41483A0 == i10) {
            return;
        }
        this.f41483A0 = i10;
        this.f41347K.clear();
        if (this.f41483A0 == 1) {
            this.f41488z0 = this.f41338B;
        } else {
            this.f41488z0 = this.f41339C;
        }
        this.f41347K.add(this.f41488z0);
        int length = this.f41346J.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f41346J[i11] = this.f41488z0;
        }
    }

    @Override // p220o0.e
    public void f(d dVar) {
        f fVar = (f) G();
        if (fVar == null) {
            return;
        }
        d dVarM = fVar.m(d.b.LEFT);
        d dVarM2 = fVar.m(d.b.RIGHT);
        e eVar = this.f41350N;
        boolean z10 = eVar != null && eVar.f41349M[0] == e.b.WRAP_CONTENT;
        if (this.f41483A0 == 0) {
            dVarM = fVar.m(d.b.TOP);
            dVarM2 = fVar.m(d.b.BOTTOM);
            e eVar2 = this.f41350N;
            z10 = eVar2 != null && eVar2.f41349M[1] == e.b.WRAP_CONTENT;
        }
        if (this.f41486x0 != -1) {
            i iVarQ = dVar.q(this.f41488z0);
            dVar.e(iVarQ, dVar.q(dVarM), this.f41486x0, 8);
            if (z10) {
                dVar.h(dVar.q(dVarM2), iVarQ, 0, 5);
                return;
            }
            return;
        }
        if (this.f41487y0 == -1) {
            if (this.f41485w0 != -1.0f) {
                dVar.d(d.s(dVar, dVar.q(this.f41488z0), dVar.q(dVarM2), this.f41485w0));
                return;
            }
            return;
        }
        i iVarQ2 = dVar.q(this.f41488z0);
        i iVarQ3 = dVar.q(dVarM2);
        dVar.e(iVarQ2, iVarQ3, -this.f41487y0, 8);
        if (z10) {
            dVar.h(iVarQ2, dVar.q(dVarM), 0, 5);
            dVar.h(iVarQ3, iVarQ2, 0, 5);
        }
    }

    @Override // p220o0.e
    public boolean g() {
        return true;
    }

    @Override // p220o0.e
    public d m(d.b bVar) {
        switch (a.f41489a[bVar.ordinal()]) {
            case 1:
            case 2:
                if (this.f41483A0 == 1) {
                    return this.f41488z0;
                }
                break;
            case 3:
            case 4:
                if (this.f41483A0 == 0) {
                    return this.f41488z0;
                }
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                return null;
        }
        throw new AssertionError(bVar.name());
    }
}
