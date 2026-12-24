package p350wa;

import kotlin.Metadata;

/* JADX INFO: compiled from: GCController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u001a\u0010\u001f\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017¨\u0006 "}, d2 = {"Lwa/l;", "Lwa/d;", "<init>", "()V", "", "x", "y", "Lqc/E;", "k", "(FF)V", "Lwa/j;", "a", "Lwa/j;", "i", "()Lwa/j;", "xAxis", "b", "j", "yAxis", "Lwa/e;", "c", "Lwa/e;", "h", "()Lwa/e;", "up", "d", "e", "down", "f", "left", "g", "right", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j xAxis = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final j yAxis = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e up = new e(getYAxis(), -1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final e down = new e(getYAxis(), 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e left = new e(getXAxis(), -1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e right = new e(getXAxis(), 1.0f);

    @Override // p350wa.d
    /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
    public e a() {
        return this.down;
    }

    @Override // p350wa.d
    /* JADX INFO: renamed from: f, reason: from getter and merged with bridge method [inline-methods] */
    public e b() {
        return this.left;
    }

    @Override // p350wa.d
    /* JADX INFO: renamed from: g, reason: from getter and merged with bridge method [inline-methods] */
    public e c() {
        return this.right;
    }

    @Override // p350wa.d
    /* JADX INFO: renamed from: h, reason: from getter and merged with bridge method [inline-methods] */
    public e d() {
        return this.up;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public j getXAxis() {
        return this.xAxis;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public j getYAxis() {
        return this.yAxis;
    }

    public final void k(float x10, float y10) {
        float value = b().getValue();
        float value2 = c().getValue();
        if (getXAxis().c(x10)) {
            b().e(value);
            c().e(value2);
        }
        float value3 = d().getValue();
        float value4 = a().getValue();
        if (getYAxis().c(y10)) {
            d().e(value3);
            a().e(value4);
        }
    }
}
