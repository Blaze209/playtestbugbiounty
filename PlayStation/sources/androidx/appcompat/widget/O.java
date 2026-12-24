package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DrawableUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f14416a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f14417b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f14418c = new Rect();

    /* JADX INFO: compiled from: DrawableUtils.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final boolean f14419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Method f14420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Field f14421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Field f14422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Field f14423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Field f14424f;

        /* JADX WARN: Code duplicated, block: B:25:0x004c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z10;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", new Class[0]);
                try {
                    field = cls.getField("left");
                    try {
                        field2 = cls.getField("top");
                        try {
                            field3 = cls.getField("right");
                            try {
                                field4 = cls.getField("bottom");
                                z10 = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z10 = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f14420b = method;
                            f14421c = field;
                            f14422d = field2;
                            f14423e = field3;
                            f14424f = field4;
                            f14419a = true;
                            return;
                        }
                        f14420b = null;
                        f14421c = null;
                        f14422d = null;
                        f14423e = null;
                        f14424f = null;
                        f14419a = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f14420b = method;
                            f14421c = field;
                            f14422d = field2;
                            f14423e = field3;
                            f14424f = field4;
                            f14419a = true;
                            return;
                        }
                        f14420b = null;
                        f14421c = null;
                        f14422d = null;
                        f14423e = null;
                        f14424f = null;
                        f14419a = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f14420b = method;
                            f14421c = field;
                            f14422d = field2;
                            f14423e = field3;
                            f14424f = field4;
                            f14419a = true;
                            return;
                        }
                        f14420b = null;
                        f14421c = null;
                        f14422d = null;
                        f14423e = null;
                        f14424f = null;
                        f14419a = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f14420b = method;
                        f14421c = field;
                        f14422d = field2;
                        f14423e = field3;
                        f14424f = field4;
                        f14419a = true;
                        return;
                    }
                    f14420b = null;
                    f14421c = null;
                    f14422d = null;
                    f14423e = null;
                    f14424f = null;
                    f14419a = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f14420b = method;
                        f14421c = field;
                        f14422d = field2;
                        f14423e = field3;
                        f14424f = field4;
                        f14419a = true;
                        return;
                    }
                    f14420b = null;
                    f14421c = null;
                    f14422d = null;
                    f14423e = null;
                    f14424f = null;
                    f14419a = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f14420b = method;
                        f14421c = field;
                        f14422d = field2;
                        f14423e = field3;
                        f14424f = field4;
                        f14419a = true;
                        return;
                    }
                    f14420b = null;
                    f14421c = null;
                    f14422d = null;
                    f14423e = null;
                    f14424f = null;
                    f14419a = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z10) {
                f14420b = method;
                f14421c = field;
                f14422d = field2;
                f14423e = field3;
                f14424f = field4;
                f14419a = true;
                return;
            }
            f14420b = null;
            f14421c = null;
            f14422d = null;
            f14423e = null;
            f14424f = null;
            f14419a = false;
        }

        static Rect a(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f14419a) {
                try {
                    Object objInvoke = f14420b.invoke(drawable, new Object[0]);
                    if (objInvoke != null) {
                        return new Rect(f14421c.getInt(objInvoke), f14422d.getInt(objInvoke), f14423e.getInt(objInvoke), f14424f.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return O.f14418c;
        }
    }

    /* JADX INFO: compiled from: DrawableUtils.java */
    static class b {
        static Insets a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    @Deprecated
    public static boolean a(Drawable drawable) {
        return true;
    }

    static void b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        c(drawable);
    }

    private static void c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f14416a);
        } else {
            drawable.setState(f14417b);
        }
        drawable.setState(state);
    }

    public static Rect d(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return a.a(androidx.core.graphics.drawable.a.q(drawable));
        }
        Insets insetsA = b.a(drawable);
        return new Rect(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
    }

    public static PorterDuff.Mode e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
