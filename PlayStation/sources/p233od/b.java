package p233od;

import Ad.C0659f;
import Vc.i0;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p081ed.I;
import p218nd.x;
import p323ud.f;

/* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements x.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f42098j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<p323ud.b, p233od.a.EnumC0474a> f42099k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f42100a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42101b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42102c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42103d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f42104e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f42105f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f42106g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p233od.a.EnumC0474a f42107h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f42108i = null;

    /* JADX INFO: renamed from: od.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private static abstract class AbstractC0476b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f42109a = new ArrayList();

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i10 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i10 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i10 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i10 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // nd.x.b
        public void a() {
            g((String[]) this.f42109a.toArray(new String[0]));
        }

        @Override // nd.x.b
        public void b(p323ud.b bVar, f fVar) {
            if (bVar == null) {
                f(0);
            }
            if (fVar == null) {
                f(1);
            }
        }

        @Override // nd.x.b
        public void c(C0659f c0659f) {
            if (c0659f == null) {
                f(2);
            }
        }

        @Override // nd.x.b
        public x.a d(p323ud.b bVar) {
            if (bVar != null) {
                return null;
            }
            f(3);
            return null;
        }

        @Override // nd.x.b
        public void e(Object obj) {
            if (obj instanceof String) {
                this.f42109a.add((String) obj);
            }
        }

        protected abstract void g(String[] strArr);
    }

    static {
        try {
            f42098j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f42098j = false;
        }
        HashMap map = new HashMap();
        f42099k = map;
        map.put(p323ud.b.k(new p323ud.c("kotlin.jvm.internal.KotlinClass")), p233od.a.EnumC0474a.CLASS);
        map.put(p323ud.b.k(new p323ud.c("kotlin.jvm.internal.KotlinFileFacade")), p233od.a.EnumC0474a.FILE_FACADE);
        map.put(p323ud.b.k(new p323ud.c("kotlin.jvm.internal.KotlinMultifileClass")), p233od.a.EnumC0474a.MULTIFILE_CLASS);
        map.put(p323ud.b.k(new p323ud.c("kotlin.jvm.internal.KotlinMultifileClassPart")), p233od.a.EnumC0474a.MULTIFILE_CLASS_PART);
        map.put(p323ud.b.k(new p323ud.c("kotlin.jvm.internal.KotlinSyntheticClass")), p233od.a.EnumC0474a.SYNTHETIC_CLASS);
    }

    private static /* synthetic */ void d(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    private boolean o() {
        p233od.a.EnumC0474a enumC0474a = this.f42107h;
        return enumC0474a == p233od.a.EnumC0474a.CLASS || enumC0474a == p233od.a.EnumC0474a.FILE_FACADE || enumC0474a == p233od.a.EnumC0474a.MULTIFILE_CLASS_PART;
    }

    @Override // nd.x.c
    public x.a c(p323ud.b bVar, i0 i0Var) {
        p233od.a.EnumC0474a enumC0474a;
        if (bVar == null) {
            d(0);
        }
        if (i0Var == null) {
            d(1);
        }
        p323ud.c cVarA = bVar.a();
        if (cVarA.equals(I.f32127a)) {
            return new c();
        }
        if (cVarA.equals(I.f32146t)) {
            return new d();
        }
        if (f42098j || this.f42107h != null || (enumC0474a = f42099k.get(bVar)) == null) {
            return null;
        }
        this.f42107h = enumC0474a;
        return new e();
    }

    public p233od.a m(p308td.e eVar) {
        if (this.f42107h == null || this.f42100a == null) {
            return null;
        }
        p308td.e eVar2 = new p308td.e(this.f42100a, (this.f42102c & 8) != 0);
        if (!eVar2.h(eVar)) {
            this.f42106g = this.f42104e;
            this.f42104e = null;
        } else if (o() && this.f42104e == null) {
            return null;
        }
        String[] strArr = this.f42108i;
        return new p233od.a(this.f42107h, eVar2, this.f42104e, this.f42106g, this.f42105f, this.f42101b, this.f42102c, this.f42103d, strArr != null ? p308td.a.e(strArr) : null);
    }

    public p233od.a n() {
        return m(p308td.e.f46865i);
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private class c implements x.a {

        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class a extends AbstractC0476b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // p233od.b.AbstractC0476b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f42104e = strArr;
            }
        }

        /* JADX INFO: renamed from: od.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class C0477b extends AbstractC0476b {
            C0477b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // p233od.b.AbstractC0476b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f42105f = strArr;
            }
        }

        private c() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0477b();
        }

        @Override // nd.x.a
        public void b(f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strD = fVar.d();
            if ("k".equals(strD)) {
                if (obj instanceof Integer) {
                    b.this.f42107h = p233od.a.EnumC0474a.e(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strD)) {
                if (obj instanceof int[]) {
                    b.this.f42100a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strD)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    b.this.f42101b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strD)) {
                if (obj instanceof Integer) {
                    b.this.f42102c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strD) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                b.this.f42103d = str2;
            }
        }

        @Override // nd.x.a
        public x.a c(f fVar, p323ud.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // nd.x.a
        public void d(f fVar, p323ud.b bVar, f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // nd.x.a
        public void e(f fVar, C0659f c0659f) {
            if (c0659f == null) {
                g(0);
            }
        }

        @Override // nd.x.a
        public x.b f(f fVar) {
            String strD = fVar != null ? fVar.d() : null;
            if ("d1".equals(strD)) {
                return h();
            }
            if ("d2".equals(strD)) {
                return i();
            }
            return null;
        }

        @Override // nd.x.a
        public void a() {
        }
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private class d implements x.a {

        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class a extends AbstractC0476b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // p233od.b.AbstractC0476b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f42108i = strArr;
            }
        }

        private d() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        @Override // nd.x.a
        public x.a c(f fVar, p323ud.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // nd.x.a
        public void d(f fVar, p323ud.b bVar, f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // nd.x.a
        public void e(f fVar, C0659f c0659f) {
            if (c0659f == null) {
                g(0);
            }
        }

        @Override // nd.x.a
        public x.b f(f fVar) {
            if ("b".equals(fVar != null ? fVar.d() : null)) {
                return h();
            }
            return null;
        }

        @Override // nd.x.a
        public void a() {
        }

        @Override // nd.x.a
        public void b(f fVar, Object obj) {
        }
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private class e implements x.a {

        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class a extends AbstractC0476b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // p233od.b.AbstractC0476b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f42104e = strArr;
            }
        }

        /* JADX INFO: renamed from: od.b$e$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class C0478b extends AbstractC0476b {
            C0478b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // p233od.b.AbstractC0476b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f42105f = strArr;
            }
        }

        private e() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0478b();
        }

        @Override // nd.x.a
        public void b(f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strD = fVar.d();
            if ("version".equals(strD)) {
                if (obj instanceof int[]) {
                    b.this.f42100a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strD)) {
                b.this.f42101b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // nd.x.a
        public x.a c(f fVar, p323ud.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // nd.x.a
        public void d(f fVar, p323ud.b bVar, f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // nd.x.a
        public void e(f fVar, C0659f c0659f) {
            if (c0659f == null) {
                g(0);
            }
        }

        @Override // nd.x.a
        public x.b f(f fVar) {
            String strD = fVar != null ? fVar.d() : null;
            if ("data".equals(strD) || "filePartClassNames".equals(strD)) {
                return h();
            }
            if ("strings".equals(strD)) {
                return i();
            }
            return null;
        }

        @Override // nd.x.a
        public void a() {
        }
    }

    @Override // nd.x.c
    public void a() {
    }
}
