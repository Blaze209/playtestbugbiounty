package A;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: A.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0626l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InterfaceC0626l0 f275a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<Integer> f276b = Collections.unmodifiableList(Arrays.asList(13, 10, 8, 11, 6, 5, 4, 9, 3, 7, 2));

    /* JADX INFO: renamed from: A.l0$a */
    /* JADX INFO: compiled from: EncoderProfilesProvider.java */
    class a implements InterfaceC0626l0 {
        a() {
        }

        @Override // A.InterfaceC0626l0
        public boolean a(int i10) {
            return false;
        }

        @Override // A.InterfaceC0626l0
        public InterfaceC0628m0 b(int i10) {
            return null;
        }
    }

    boolean a(int i10);

    InterfaceC0628m0 b(int i10);
}
