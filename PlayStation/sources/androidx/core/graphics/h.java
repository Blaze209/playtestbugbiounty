package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: TypefaceCompatApi21Impl.java */
/* JADX INFO: loaded from: classes.dex */
class h extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f16234b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Constructor<?> f16235c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f16236d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f16237e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f16238f = false;

    h() {
    }

    private static boolean g(Object obj, String str, int i10, boolean z10) {
        i();
        try {
            return ((Boolean) f16236d.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Typeface h(Object obj) {
        i();
        try {
            Object objNewInstance = Array.newInstance(f16234b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f16237e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static void i() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f16238f) {
            return;
        }
        f16238f = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f16235c = constructor;
        f16234b = cls;
        f16236d = method2;
        f16237e = method;
    }

    private static Object j() {
        i();
        try {
            return f16235c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // androidx.core.graphics.l
    public Typeface a(Context context, androidx.core.content.res.e.c cVar, Resources resources, int i10) {
        Object objJ = j();
        for (androidx.core.content.res.e.d dVar : cVar.a()) {
            File fileD = m.d(context);
            if (fileD == null) {
                return null;
            }
            try {
                if (!m.b(fileD, resources, dVar.b())) {
                    return null;
                }
                if (!g(objJ, fileD.getPath(), dVar.e(), dVar.f())) {
                    return null;
                }
                fileD.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileD.delete();
            }
        }
        return h(objJ);
    }
}
