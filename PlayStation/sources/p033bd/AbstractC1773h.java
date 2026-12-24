package p033bd;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2970b;
import p323ud.f;

/* JADX INFO: renamed from: bd.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1773h implements InterfaceC2970b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f22341b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f22342a;

    /* JADX INFO: renamed from: bd.h$a */
    /* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC1773h a(Object value, f fVar) {
            l.g(value, "value");
            if (C1771f.l(value.getClass())) {
                return new v(fVar, (Enum) value);
            }
            if (value instanceof Annotation) {
                return new i(fVar, (Annotation) value);
            }
            if (value instanceof Object[]) {
                return new l(fVar, (Object[]) value);
            }
            return value instanceof Class ? new r(fVar, (Class) value) : new x(fVar, value);
        }

        private a() {
        }
    }

    public /* synthetic */ AbstractC1773h(f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    @Override // p188ld.InterfaceC2970b
    public f getName() {
        return this.f22342a;
    }

    private AbstractC1773h(f fVar) {
        this.f22342a = fVar;
    }
}
