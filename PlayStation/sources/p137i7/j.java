package p137i7;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: ImageDescriptor.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f37019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f37020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37022h;

    @Override // p137i7.b
    public void a(GifReader gifReader) {
        this.f37015a = gifReader.readUInt16();
        this.f37016b = gifReader.readUInt16();
        this.f37017c = gifReader.readUInt16();
        this.f37018d = gifReader.readUInt16();
        this.f37019e = gifReader.peek();
        if (c()) {
            c cVar = new c(d());
            this.f37020f = cVar;
            cVar.a(gifReader);
        }
        this.f37021g = gifReader.peek() & 255;
        this.f37022h = gifReader.position();
        while (true) {
            byte bPeek = gifReader.peek();
            if (bPeek == 0) {
                return;
            } else {
                gifReader.skip(bPeek & 255);
            }
        }
    }

    public boolean b() {
        return (this.f37019e & 64) == 64;
    }

    public boolean c() {
        return (this.f37019e & 128) == 128;
    }

    public int d() {
        return 2 << (this.f37019e & 15);
    }
}
