package p137i7;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: DataSubBlock.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f37002c = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37004b;

    public e(int i10) {
        this.f37003a = i10;
    }

    public static e c(GifReader gifReader) {
        int iPeek = gifReader.peek() & 255;
        if (iPeek == 0) {
            return f37002c;
        }
        e eVar = new e(iPeek);
        eVar.f37004b = gifReader.position();
        eVar.a(gifReader);
        return eVar;
    }

    @Override // p137i7.b
    public void a(GifReader gifReader) {
        gifReader.skip(this.f37003a);
    }

    public boolean b() {
        return this == f37002c;
    }
}
