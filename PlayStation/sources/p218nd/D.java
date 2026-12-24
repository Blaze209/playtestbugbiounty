package p218nd;

import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: PackagePartProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface D {

    /* JADX INFO: compiled from: PackagePartProvider.kt */
    public static final class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f40918a = new a();

        private a() {
        }

        @Override // p218nd.D
        public List<String> a(String packageFqName) {
            l.g(packageFqName, "packageFqName");
            return C3181o.l();
        }
    }

    List<String> a(String str);
}
