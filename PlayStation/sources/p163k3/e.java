package p163k3;

import V2.n;
import android.graphics.Canvas;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import p314u4.f;
import p314u4.g;

/* JADX INFO: compiled from: SvgImage.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001fR\u0014\u0010#\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\"¨\u0006$"}, d2 = {"Lk3/e;", "LV2/n;", "Lu4/g;", "svg", "Lu4/f;", "renderOptions", "", Snapshot.WIDTH, Snapshot.HEIGHT, "<init>", "(Lu4/g;Lu4/f;II)V", "Landroid/graphics/Canvas;", "Lcoil3/Canvas;", "canvas", "Lqc/E;", "c", "(Landroid/graphics/Canvas;)V", "a", "Lu4/g;", "getSvg", "()Lu4/g;", "b", "Lu4/f;", "getRenderOptions", "()Lu4/f;", "I", "getWidth", "()I", "d", "getHeight", "", "()J", "size", "", "()Z", "shareable", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g svg;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f renderOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int height;

    public e(g gVar, f fVar, int i10, int i11) {
        this.svg = gVar;
        this.renderOptions = fVar;
        this.width = i10;
        this.height = i11;
    }

    @Override // V2.n
    public long a() {
        return 2048L;
    }

    @Override // V2.n
    /* JADX INFO: renamed from: b */
    public boolean getShareable() {
        return true;
    }

    @Override // V2.n
    public void c(Canvas canvas) {
        this.svg.o(canvas, this.renderOptions);
    }

    @Override // V2.n
    public int getHeight() {
        return this.height;
    }

    @Override // V2.n
    public int getWidth() {
        return this.width;
    }
}
