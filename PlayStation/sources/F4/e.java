package F4;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CacheKeyUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"LF4/e;", "", "<init>", "()V", "LF4/d;", "key", "", "", "b", "(LF4/d;)Ljava/util/List;", "a", "(LF4/d;)Ljava/lang/String;", "c", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f2513a = new e();

    private e() {
    }

    public static final String a(d key) {
        l.g(key, "key");
        try {
            if (!(key instanceof f)) {
                return f2513a.c(key);
            }
            List<d> listD = ((f) key).d();
            l.f(listD, "getCacheKeys(...)");
            e eVar = f2513a;
            d dVar = listD.get(0);
            l.f(dVar, "get(...)");
            return eVar.c(dVar);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final List<String> b(d key) {
        ArrayList arrayList;
        l.g(key, "key");
        try {
            if (key instanceof f) {
                List<d> listD = ((f) key).d();
                l.f(listD, "getCacheKeys(...)");
                arrayList = new ArrayList(listD.size());
                int size = listD.size();
                for (int i10 = 0; i10 < size; i10++) {
                    e eVar = f2513a;
                    d dVar = listD.get(i10);
                    l.f(dVar, "get(...)");
                    arrayList.add(eVar.c(dVar));
                }
            } else {
                arrayList = new ArrayList(1);
                arrayList.add(key.b() ? key.c() : f2513a.c(key));
            }
            return arrayList;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    private final String c(d key) {
        String strC = key.c();
        l.f(strC, "getUriString(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        l.f(charsetForName, "forName(...)");
        byte[] bytes = strC.getBytes(charsetForName);
        l.f(bytes, "getBytes(...)");
        String strA = T4.c.a(bytes);
        l.f(strA, "makeSHA1HashBase64(...)");
        return strA;
    }
}
