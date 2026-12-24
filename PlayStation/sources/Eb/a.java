package Eb;

import android.content.Context;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: DuidGeneratorFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b.a[] f2097a = {new c.a()};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f2098b = null;

    public static Set<String> a(Context context) {
        HashSet hashSet = new HashSet();
        for (b.a aVar : f2097a) {
            if (aVar.b(context)) {
                String[] strArrC = aVar.c();
                if (strArrC == null) {
                    break;
                }
                hashSet.addAll(Arrays.asList(strArrC));
                break;
            }
        }
        return hashSet;
    }

    public static b b(Context context) {
        b bVar = f2098b;
        if (bVar != null) {
            return bVar;
        }
        for (b.a aVar : f2097a) {
            if (aVar.d(context)) {
                b bVarA = aVar.a(context);
                f2098b = bVarA;
                return bVarA;
            }
        }
        return null;
    }
}
