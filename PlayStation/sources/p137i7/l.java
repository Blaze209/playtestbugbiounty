package p137i7;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PlaintTextExtension.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<e> f37028a = new ArrayList();

    @Override // p137i7.b
    public void a(GifReader gifReader) {
        gifReader.peek();
        gifReader.readUInt16();
        gifReader.readUInt16();
        gifReader.readUInt16();
        gifReader.readUInt16();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        while (true) {
            e eVarC = e.c(gifReader);
            if (eVarC.b()) {
                return;
            } else {
                this.f37028a.add(eVarC);
            }
        }
    }
}
