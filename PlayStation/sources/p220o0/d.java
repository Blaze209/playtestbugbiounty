package p220o0;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.HashSet;
import java.util.Iterator;
import p205n0.c;
import p205n0.i;

/* JADX INFO: compiled from: ConstraintAnchor.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f41319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f41320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f41321d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    i f41324g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f41318a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41322e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f41323f = -1;

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41325a;

        static {
            int[] iArr = new int[b.values().length];
            f41325a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41325a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41325a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41325a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41325a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41325a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41325a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f41325a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f41325a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f41319b = eVar;
        this.f41320c = bVar;
    }

    public boolean a(d dVar, int i10) {
        return b(dVar, i10, -1, false);
    }

    public boolean b(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            l();
            return true;
        }
        if (!z10 && !k(dVar)) {
            return false;
        }
        this.f41321d = dVar;
        if (dVar.f41318a == null) {
            dVar.f41318a = new HashSet<>();
        }
        this.f41321d.f41318a.add(this);
        if (i10 > 0) {
            this.f41322e = i10;
        } else {
            this.f41322e = 0;
        }
        this.f41323f = i11;
        return true;
    }

    public int c() {
        d dVar;
        if (this.f41319b.O() == 8) {
            return 0;
        }
        return (this.f41323f <= -1 || (dVar = this.f41321d) == null || dVar.f41319b.O() != 8) ? this.f41322e : this.f41323f;
    }

    public final d d() {
        switch (a.f41325a[this.f41320c.ordinal()]) {
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                return null;
            case 2:
                return this.f41319b.f41340D;
            case 3:
                return this.f41319b.f41338B;
            case 4:
                return this.f41319b.f41341E;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return this.f41319b.f41339C;
            default:
                throw new AssertionError(this.f41320c.name());
        }
    }

    public e e() {
        return this.f41319b;
    }

    public i f() {
        return this.f41324g;
    }

    public d g() {
        return this.f41321d;
    }

    public b h() {
        return this.f41320c;
    }

    public boolean i() {
        HashSet<d> hashSet = this.f41318a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().d().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f41321d != null;
    }

    public boolean k(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarH = dVar.h();
        b bVar = this.f41320c;
        if (bVarH == bVar) {
            return bVar != b.BASELINE || (dVar.e().S() && e().S());
        }
        switch (a.f41325a[bVar.ordinal()]) {
            case 1:
                return (bVarH == b.BASELINE || bVarH == b.CENTER_X || bVarH == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = bVarH == b.LEFT || bVarH == b.RIGHT;
                if (dVar.e() instanceof h) {
                    return z10 || bVarH == b.CENTER_X;
                }
                return z10;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                boolean z11 = bVarH == b.TOP || bVarH == b.BOTTOM;
                if (dVar.e() instanceof h) {
                    return z11 || bVarH == b.CENTER_Y;
                }
                return z11;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f41320c.name());
        }
    }

    public void l() {
        HashSet<d> hashSet;
        d dVar = this.f41321d;
        if (dVar != null && (hashSet = dVar.f41318a) != null) {
            hashSet.remove(this);
        }
        this.f41321d = null;
        this.f41322e = 0;
        this.f41323f = -1;
    }

    public void m(c cVar) {
        i iVar = this.f41324g;
        if (iVar == null) {
            this.f41324g = new i(i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public void n(int i10) {
        if (j()) {
            this.f41323f = i10;
        }
    }

    public String toString() {
        return this.f41319b.r() + ":" + this.f41320c.toString();
    }
}
