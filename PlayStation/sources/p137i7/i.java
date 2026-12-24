package p137i7;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: GraphicControlExtension.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f37012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37014d;

    @Override // p137i7.b
    public void a(GifReader gifReader) throws h.a {
        this.f37011a = gifReader.peek() & 255;
        this.f37012b = gifReader.peek();
        this.f37013c = gifReader.readUInt16();
        this.f37014d = gifReader.peek() & 255;
        if (gifReader.peek() != 0) {
            throw new h.a();
        }
    }

    public int c() {
        return (this.f37012b >> 2) & 7;
    }

    public boolean d() {
        return (this.f37012b & 1) == 1;
    }
}
