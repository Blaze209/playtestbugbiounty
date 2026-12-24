package M7;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: M7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0858h {

    /* JADX INFO: renamed from: M7.h$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f5960b;

        /* synthetic */ a(Object obj, J j10) {
            C0860j.l(obj);
            this.f5960b = obj;
            this.f5959a = new ArrayList();
        }

        public a a(String str, Object obj) {
            C0860j.l(str);
            this.f5959a.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f5960b.getClass().getSimpleName());
            sb2.append('{');
            int size = this.f5959a.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) this.f5959a.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == bundle2;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        Set<String> setKeySet = bundle.keySet();
        if (!setKeySet.containsAll(bundle2.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!b(bundle.get(str), bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int c(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a d(Object obj) {
        return new a(obj, null);
    }
}
