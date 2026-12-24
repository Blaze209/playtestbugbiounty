package p178l3;

import V2.n;
import android.graphics.RectF;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import p133i3.Options;
import p163k3.b;
import p163k3.e;
import p314u4.f;
import p314u4.g;

/* JADX INFO: compiled from: Svg.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001eR\u0014\u0010\u0014\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010\u0015\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Ll3/a;", "Ll3/b;", "Lu4/g;", "svg", "<init>", "(Lu4/g;)V", "", "value", "Lqc/E;", "a", "([F)V", "", "c", "(Ljava/lang/String;)V", "d", "Li3/n;", "options", "e", "(Li3/n;)V", "", Snapshot.WIDTH, Snapshot.HEIGHT, "LV2/n;", "f", "(II)LV2/n;", "Lu4/g;", "Lu4/f;", "b", "Lu4/f;", "renderOptions", "()[F", "viewBox", "", "getWidth", "()F", "getHeight", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g svg;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f renderOptions;

    public a(g gVar) {
        this.svg = gVar;
    }

    @Override // p178l3.b
    public void a(float[] value) {
        g gVar = this.svg;
        float f10 = value[0];
        float f11 = value[1];
        gVar.s(f10, f11, value[2] - f10, value[3] - f11);
    }

    @Override // p178l3.b
    public float[] b() {
        RectF rectFG = this.svg.g();
        if (rectFG != null) {
            return new float[]{rectFG.left, rectFG.top, rectFG.right, rectFG.bottom};
        }
        return null;
    }

    @Override // p178l3.b
    public void c(String value) {
        this.svg.t(value);
    }

    @Override // p178l3.b
    public void d(String value) {
        this.svg.r(value);
    }

    @Override // p178l3.b
    public void e(Options options) {
        String strA = b.a(options);
        if (strA != null) {
            f fVar = new f();
            fVar.a(strA);
            this.renderOptions = fVar;
        }
    }

    @Override // p178l3.b
    public n f(int width, int height) {
        return new e(this.svg, this.renderOptions, width, height);
    }

    @Override // p178l3.b
    public float getHeight() {
        return this.svg.f();
    }

    @Override // p178l3.b
    public float getWidth() {
        return this.svg.h();
    }
}
