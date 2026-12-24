package Id;

import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import java.util.List;

/* JADX INFO: renamed from: Id.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ErrorReporter.java */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0770w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InterfaceC0770w f4081a = new a();

    /* JADX INFO: renamed from: Id.w$a */
    /* JADX INFO: compiled from: ErrorReporter.java */
    static class a implements InterfaceC0770w {
        a() {
        }

        private static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Id.InterfaceC0770w
        public void a(InterfaceC1166e interfaceC1166e, List<String> list) {
            if (interfaceC1166e == null) {
                c(0);
            }
            if (list == null) {
                c(1);
            }
        }

        @Override // Id.InterfaceC0770w
        public void b(InterfaceC1163b interfaceC1163b) {
            if (interfaceC1163b == null) {
                c(2);
            }
        }
    }

    void a(InterfaceC1166e interfaceC1166e, List<String> list);

    void b(InterfaceC1163b interfaceC1163b);
}
