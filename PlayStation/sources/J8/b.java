package J8;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: AdjustedCornerSize.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4312b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f4311a;
            f10 += ((b) cVar).f4312b;
        }
        this.f4311a = cVar;
        this.f4312b = f10;
    }

    @Override // J8.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f4311a.a(rectF) + this.f4312b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4311a.equals(bVar.f4311a) && this.f4312b == bVar.f4312b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4311a, Float.valueOf(this.f4312b)});
    }
}
