package p033bd;

import Ec.a;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p323ud.c;

/* JADX INFO: compiled from: ReflectJavaAnnotationOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    public static final C1772g a(Annotation[] annotationArr, c fqName) {
        l.g(annotationArr, "<this>");
        l.g(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (l.c(C1771f.e(a.b(a.a(annotation))).a(), fqName)) {
                if (annotation != null) {
                    return new C1772g(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new C1772g(annotation);
        }
        return null;
    }

    public static final List<C1772g> b(Annotation[] annotationArr) {
        l.g(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C1772g(annotation));
        }
        return arrayList;
    }
}
