package p137i7;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: ColorTable.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f37000a;

    public c(int i10) {
        this.f37000a = new int[i10];
    }

    @Override // p137i7.b
    public void a(GifReader gifReader) {
        for (int i10 = 0; i10 < this.f37000a.length; i10++) {
            byte bPeek = gifReader.peek();
            byte bPeek2 = gifReader.peek();
            int i11 = (bPeek2 & 255) << 8;
            int i12 = bPeek & 255;
            this.f37000a[i10] = i12 | i11 | ((gifReader.peek() & 255) << 16) | (-16777216);
        }
    }

    public int[] b() {
        return this.f37000a;
    }
}
