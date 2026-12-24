package androidx.p018lifecycle;

import android.app.Application;
import app.notifee.core.event.NotificationEvent;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ViewModelProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0005\u0014\u0017\u001b\u001e\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\u000fJ(\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0087\u0002¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u0017\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0097\u0002¢\u0006\u0004\b\u0017\u0010\u0018J0\u0010\u001b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0097\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001d¨\u0006 "}, d2 = {"Landroidx/lifecycle/Q;", "", "LU0/d;", "impl", "<init>", "(LU0/d;)V", "Landroidx/lifecycle/S;", "store", "Landroidx/lifecycle/Q$c;", "factory", "LU0/a;", "defaultCreationExtras", "(Landroidx/lifecycle/S;Landroidx/lifecycle/Q$c;LU0/a;)V", "Landroidx/lifecycle/T;", "owner", "(Landroidx/lifecycle/T;Landroidx/lifecycle/Q$c;)V", "Landroidx/lifecycle/P;", "T", "LMc/d;", "modelClass", "a", "(LMc/d;)Landroidx/lifecycle/P;", "Ljava/lang/Class;", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/P;", "", "key", "c", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/P;", "LU0/d;", "d", "e", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public class Q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U0.a.b<String> f17173c = V0.d.a.f9671a;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final U0.d impl;

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Landroidx/lifecycle/Q$c;", "", "Landroidx/lifecycle/P;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/P;", "LU0/a;", "extras", "c", "(Ljava/lang/Class;LU0/a;)Landroidx/lifecycle/P;", "LMc/d;", "b", "(LMc/d;LU0/a;)Landroidx/lifecycle/P;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = Companion.f17180a;

        /* JADX INFO: renamed from: androidx.lifecycle.Q$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/Q$c$a;", "", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f17180a = new Companion();

            private Companion() {
            }
        }

        default <T extends P> T a(Class<T> modelClass) {
            l.g(modelClass, "modelClass");
            return (T) V0.d.f9670a.c();
        }

        default <T extends P> T b(Mc.d<T> modelClass, U0.a extras) {
            l.g(modelClass, "modelClass");
            l.g(extras, "extras");
            return (T) c(Ec.a.b(modelClass), extras);
        }

        default <T extends P> T c(Class<T> modelClass, U0.a extras) {
            l.g(modelClass, "modelClass");
            l.g(extras, "extras");
            return (T) a(modelClass);
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/lifecycle/Q$d;", "Landroidx/lifecycle/Q$c;", "<init>", "()V", "Landroidx/lifecycle/P;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/P;", "LU0/a;", "extras", "c", "(Ljava/lang/Class;LU0/a;)Landroidx/lifecycle/P;", "LMc/d;", "b", "(LMc/d;LU0/a;)Landroidx/lifecycle/P;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static class d implements c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static d f17182c;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final U0.a.b<String> f17183d = V0.d.a.f9671a;

        /* JADX INFO: renamed from: androidx.lifecycle.Q$d$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/Q$d$a;", "", "<init>", "()V", "Landroidx/lifecycle/Q$d;", "a", "()Landroidx/lifecycle/Q$d;", "getInstance$annotations", "instance", "LU0/a$b;", "", "VIEW_MODEL_KEY", "LU0/a$b;", "_instance", "Landroidx/lifecycle/Q$d;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a() {
                if (d.f17182c == null) {
                    d.f17182c = new d();
                }
                d dVar = d.f17182c;
                l.d(dVar);
                return dVar;
            }

            private Companion() {
            }
        }

        @Override // androidx.lifecycle.Q.c
        public <T extends P> T a(Class<T> modelClass) {
            l.g(modelClass, "modelClass");
            return (T) V0.a.f9665a.a(modelClass);
        }

        @Override // androidx.lifecycle.Q.c
        public <T extends P> T b(Mc.d<T> modelClass, U0.a extras) {
            l.g(modelClass, "modelClass");
            l.g(extras, "extras");
            return (T) c(Ec.a.b(modelClass), extras);
        }

        @Override // androidx.lifecycle.Q.c
        public <T extends P> T c(Class<T> modelClass, U0.a extras) {
            l.g(modelClass, "modelClass");
            l.g(extras, "extras");
            return (T) a(modelClass);
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/Q$e;", "", "<init>", "()V", "Landroidx/lifecycle/P;", "viewModel", "Lqc/E;", "d", "(Landroidx/lifecycle/P;)V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static class e {
        public void d(P viewModel) {
            l.g(viewModel, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Q(S store, c factory) {
        this(store, factory, null, 4, null);
        l.g(store, "store");
        l.g(factory, "factory");
    }

    public final <T extends P> T a(Mc.d<T> modelClass) {
        l.g(modelClass, "modelClass");
        return (T) U0.d.b(this.impl, modelClass, null, 2, null);
    }

    public <T extends P> T b(Class<T> modelClass) {
        l.g(modelClass, "modelClass");
        return (T) a(Ec.a.e(modelClass));
    }

    public <T extends P> T c(String key, Class<T> modelClass) {
        l.g(key, "key");
        l.g(modelClass, "modelClass");
        return (T) this.impl.a(Ec.a.e(modelClass), key);
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/lifecycle/Q$a;", "Landroidx/lifecycle/Q$d;", "Landroid/app/Application;", "application", "", "unused", "<init>", "(Landroid/app/Application;I)V", "()V", "(Landroid/app/Application;)V", "Landroidx/lifecycle/P;", "T", "Ljava/lang/Class;", "modelClass", "app", "h", "(Ljava/lang/Class;Landroid/app/Application;)Landroidx/lifecycle/P;", "LU0/a;", "extras", "c", "(Ljava/lang/Class;LU0/a;)Landroidx/lifecycle/P;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/P;", "e", "Landroid/app/Application;", "f", "b", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static class a extends d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static a f17176g;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Application application;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final U0.a.b<Application> f17177h = new C0225a();

        /* JADX INFO: renamed from: androidx.lifecycle.Q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/Q$a$a", "LU0/a$b;", "Landroid/app/Application;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class C0225a implements U0.a.b<Application> {
            C0225a() {
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.Q$a$b, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/lifecycle/Q$a$b;", "", "<init>", "()V", "Landroid/app/Application;", "application", "Landroidx/lifecycle/Q$a;", "a", "(Landroid/app/Application;)Landroidx/lifecycle/Q$a;", "LU0/a$b;", "APPLICATION_KEY", "LU0/a$b;", "_instance", "Landroidx/lifecycle/Q$a;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(Application application) {
                l.g(application, "application");
                if (a.f17176g == null) {
                    a.f17176g = new a(application);
                }
                a aVar = a.f17176g;
                l.d(aVar);
                return aVar;
            }

            private Companion() {
            }
        }

        private a(Application application, int i10) {
            this.application = application;
        }

        private final <T extends P> T h(Class<T> modelClass, Application app2) {
            if (!C1431a.class.isAssignableFrom(modelClass)) {
                return (T) super.a(modelClass);
            }
            try {
                T tNewInstance = modelClass.getConstructor(Application.class).newInstance(app2);
                l.f(tNewInstance, "{\n                try {\n…          }\n            }");
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e13);
            }
        }

        @Override // androidx.lifecycle.Q.d, androidx.lifecycle.Q.c
        public <T extends P> T a(Class<T> modelClass) {
            l.g(modelClass, "modelClass");
            Application application = this.application;
            if (application != null) {
                return (T) h(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.Q.d, androidx.lifecycle.Q.c
        public <T extends P> T c(Class<T> modelClass, U0.a extras) {
            l.g(modelClass, "modelClass");
            l.g(extras, "extras");
            if (this.application != null) {
                return (T) a(modelClass);
            }
            Application application = (Application) extras.a(f17177h);
            if (application != null) {
                return (T) h(modelClass, application);
            }
            if (C1431a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.a(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            l.g(application, "application");
        }
    }

    private Q(U0.d dVar) {
        this.impl = dVar;
    }

    public /* synthetic */ Q(S s10, c cVar, U0.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(s10, cVar, (i10 & 4) != 0 ? U0.a.C0131a.f9353b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Q(S store, c factory, U0.a defaultCreationExtras) {
        this(new U0.d(store, factory, defaultCreationExtras));
        l.g(store, "store");
        l.g(factory, "factory");
        l.g(defaultCreationExtras, "defaultCreationExtras");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Q(T owner, c factory) {
        this(owner.o(), factory, V0.d.f9670a.a(owner));
        l.g(owner, "owner");
        l.g(factory, "factory");
    }
}
