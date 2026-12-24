package p137i7;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: LogicalScreenDescriptor.java */
/* JADX INFO: loaded from: classes2.dex */
public class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte f37025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f37026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte f37027e;

    @Override // p137i7.b
    public void a(GifReader gifReader) {
        this.f37023a = gifReader.readUInt16();
        this.f37024b = gifReader.readUInt16();
        this.f37025c = gifReader.peek();
        this.f37026d = gifReader.peek();
        this.f37027e = gifReader.peek();
    }

    public boolean b() {
        return (this.f37025c & 128) == 128;
    }

    public int c() {
        return 2 << (this.f37025c & 7);
    }
}
