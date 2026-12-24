package p263qd;

import Lc.f;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p277rc.G;

/* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends p278rd.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0502a f45298g = new C0502a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f45299h = new a(1, 0, 7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f45300i = new a(new int[0]);

    /* JADX INFO: renamed from: qd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
    public static final class C0502a {
        public /* synthetic */ C0502a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(InputStream stream) {
            l.g(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            f fVar = new f(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(C3181o.w(fVar, 10));
            Iterator<Integer> it = fVar.iterator();
            while (it.hasNext()) {
                ((G) it).c();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrO0 = C3181o.O0(arrayList);
            return new a(Arrays.copyOf(iArrO0, iArrO0.length));
        }

        private C0502a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        l.g(numbers, "numbers");
    }

    public boolean h() {
        return f(f45299h);
    }
}
