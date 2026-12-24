package Sb;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NativeViewGestureHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0007#$%&'()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\r\u001a\u00020\u00062\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00062\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\n\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006*"}, d2 = {"LSb/q;", "LSb/d;", "<init>", "()V", "Lqc/E;", "o0", "", "shouldActivateOnStart", "U0", "(Z)LSb/q;", "disallowInterruption", "T0", "handler", "J0", "(LSb/d;)Z", "I0", "j0", "Landroid/view/MotionEvent;", "event", "sourceEvent", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "g0", "k0", "N", "Z", "value", "O", "S0", "()Z", "LSb/q$d;", "P", "LSb/q$d;", "hook", "Q", "b", "d", "h", "c", "g", "f", "e", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q extends C1069d<q> {

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final a f8121R = new a();

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private boolean shouldActivateOnStart;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private boolean disallowInterruption;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private d hook = f8121R;

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Sb/q$a", "LSb/q$d;", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements d {
        a() {
        }

        @Override // Sb.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // Sb.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // Sb.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // Sb.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // Sb.q.d
        public void e(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean f(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // Sb.q.d
        public void g(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean h(C1069d<?> c1069d) {
            return d.a.g(this, c1069d);
        }
    }

    /* JADX INFO: renamed from: Sb.q$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LSb/q$b;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "event", "", "b", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Sb/q$a", "defaultHook", "LSb/q$a;", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(View view, MotionEvent event) {
            return (view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(event);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"LSb/q$c;", "LSb/q$d;", "LSb/q;", "handler", "Lcom/facebook/react/views/textinput/j;", "editText", "<init>", "(LSb/q;Lcom/facebook/react/views/textinput/j;)V", "Landroid/view/MotionEvent;", "event", "Lqc/E;", "g", "(Landroid/view/MotionEvent;)V", "LSb/d;", "", "h", "(LSb/d;)Ljava/lang/Boolean;", "c", "()Z", "e", "a", "q", "LSb/q;", "u", "Lcom/facebook/react/views/textinput/j;", "", "v", "F", "startX", "w", "startY", "", "x", "I", "touchSlopSquared", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c implements d {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final q handler;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final com.facebook.react.views.textinput.j editText;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private float startX;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private float startY;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private int touchSlopSquared;

        public c(q handler, com.facebook.react.views.textinput.j editText) {
            kotlin.jvm.internal.l.g(handler, "handler");
            kotlin.jvm.internal.l.g(editText, "editText");
            this.handler = handler;
            this.editText = editText;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(editText.getContext());
            this.touchSlopSquared = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
        }

        @Override // Sb.q.d
        public boolean a() {
            return true;
        }

        @Override // Sb.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // Sb.q.d
        public boolean c() {
            return true;
        }

        @Override // Sb.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // Sb.q.d
        public void e(MotionEvent event) {
            kotlin.jvm.internal.l.g(event, "event");
            this.handler.i();
            this.editText.onTouchEvent(event);
            this.startX = event.getX();
            this.startY = event.getY();
        }

        @Override // Sb.q.d
        public Boolean f(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // Sb.q.d
        public void g(MotionEvent event) {
            kotlin.jvm.internal.l.g(event, "event");
            if (((event.getX() - this.startX) * (event.getX() - this.startX)) + ((event.getY() - this.startY) * (event.getY() - this.startY)) < this.touchSlopSquared) {
                this.editText.R();
            }
        }

        @Override // Sb.q.d
        public Boolean h(C1069d<?> handler) {
            kotlin.jvm.internal.l.g(handler, "handler");
            return Boolean.valueOf(handler.getTag() > 0 && !(handler instanceof q));
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J#\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LSb/q$d;", "", "Landroid/view/MotionEvent;", "event", "", "b", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", "view", "d", "(Landroid/view/View;)Z", "Lqc/E;", "g", "(Landroid/view/MotionEvent;)V", "LSb/d;", "handler", "h", "(LSb/d;)Ljava/lang/Boolean;", "c", "()Z", "e", "a", "f", "(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface d {

        /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            public static void a(d dVar, MotionEvent event) {
                kotlin.jvm.internal.l.g(event, "event");
            }

            public static boolean b(d dVar, View view) {
                kotlin.jvm.internal.l.g(view, "view");
                return view.isPressed();
            }

            public static boolean c(d dVar, MotionEvent event) {
                kotlin.jvm.internal.l.g(event, "event");
                return true;
            }

            public static void d(d dVar, MotionEvent event) {
                kotlin.jvm.internal.l.g(event, "event");
            }

            public static Boolean e(d dVar, View view, MotionEvent event) {
                kotlin.jvm.internal.l.g(event, "event");
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(event));
                }
                return null;
            }

            public static boolean f(d dVar) {
                return false;
            }

            public static Boolean g(d dVar, C1069d<?> handler) {
                kotlin.jvm.internal.l.g(handler, "handler");
                return null;
            }

            public static boolean h(d dVar) {
                return false;
            }
        }

        boolean a();

        boolean b(MotionEvent event);

        boolean c();

        boolean d(View view);

        void e(MotionEvent event);

        Boolean f(View view, MotionEvent event);

        void g(MotionEvent event);

        Boolean h(C1069d<?> handler);
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LSb/q$e;", "LSb/q$d;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "event", "", "f", "(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class e implements d {
        @Override // Sb.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // Sb.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // Sb.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // Sb.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // Sb.q.d
        public void e(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean f(View view, MotionEvent event) {
            kotlin.jvm.internal.l.g(event, "event");
            if (view != null) {
                return Boolean.valueOf(view.dispatchTouchEvent(event));
            }
            return null;
        }

        @Override // Sb.q.d
        public void g(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean h(C1069d<?> c1069d) {
            return d.a.g(this, c1069d);
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LSb/q$f;", "LSb/q$d;", "<init>", "()V", "", "a", "()Z", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class f implements d {
        @Override // Sb.q.d
        public boolean a() {
            return true;
        }

        @Override // Sb.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // Sb.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // Sb.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // Sb.q.d
        public void e(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean f(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // Sb.q.d
        public void g(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean h(C1069d<?> c1069d) {
            return d.a.g(this, c1069d);
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LSb/q$g;", "LSb/q$d;", "LSb/q;", "handler", "Lcom/facebook/react/views/swiperefresh/a;", "swipeRefreshLayout", "<init>", "(LSb/q;Lcom/facebook/react/views/swiperefresh/a;)V", "", "c", "()Z", "Landroid/view/MotionEvent;", "event", "Lqc/E;", "e", "(Landroid/view/MotionEvent;)V", "q", "LSb/q;", "u", "Lcom/facebook/react/views/swiperefresh/a;", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class g implements d {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final q handler;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final com.facebook.react.views.swiperefresh.a swipeRefreshLayout;

        public g(q handler, com.facebook.react.views.swiperefresh.a swipeRefreshLayout) {
            kotlin.jvm.internal.l.g(handler, "handler");
            kotlin.jvm.internal.l.g(swipeRefreshLayout, "swipeRefreshLayout");
            this.handler = handler;
            this.swipeRefreshLayout = swipeRefreshLayout;
        }

        @Override // Sb.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // Sb.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // Sb.q.d
        public boolean c() {
            return true;
        }

        @Override // Sb.q.d
        public boolean d(View view) {
            return d.a.b(this, view);
        }

        @Override // Sb.q.d
        public void e(MotionEvent event) {
            ArrayList<C1069d<?>> arrayListS;
            kotlin.jvm.internal.l.g(event, "event");
            View childAt = this.swipeRefreshLayout.getChildAt(0);
            C1069d c1069d = null;
            ScrollView scrollView = childAt instanceof ScrollView ? (ScrollView) childAt : null;
            if (scrollView == null) {
                return;
            }
            i orchestrator = this.handler.getOrchestrator();
            if (orchestrator != null && (arrayListS = orchestrator.s(scrollView)) != null) {
                Iterator<T> it = arrayListS.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    c1069d = (C1069d) it.next();
                } while (!(c1069d instanceof q));
            }
            if (c1069d == null || c1069d.getState() != 4 || scrollView.getScrollY() <= 0) {
                return;
            }
            this.handler.B();
        }

        @Override // Sb.q.d
        public Boolean f(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // Sb.q.d
        public void g(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean h(C1069d<?> c1069d) {
            return d.a.g(this, c1069d);
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LSb/q$h;", "LSb/q$d;", "<init>", "()V", "LSb/d;", "handler", "", "h", "(LSb/d;)Ljava/lang/Boolean;", "Landroid/view/View;", "view", "d", "(Landroid/view/View;)Z", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class h implements d {
        @Override // Sb.q.d
        public boolean a() {
            return d.a.f(this);
        }

        @Override // Sb.q.d
        public boolean b(MotionEvent motionEvent) {
            return d.a.c(this, motionEvent);
        }

        @Override // Sb.q.d
        public boolean c() {
            return d.a.h(this);
        }

        @Override // Sb.q.d
        public boolean d(View view) {
            kotlin.jvm.internal.l.g(view, "view");
            return view instanceof com.facebook.react.views.text.i;
        }

        @Override // Sb.q.d
        public void e(MotionEvent motionEvent) {
            d.a.d(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean f(View view, MotionEvent motionEvent) {
            return d.a.e(this, view, motionEvent);
        }

        @Override // Sb.q.d
        public void g(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean h(C1069d<?> handler) {
            kotlin.jvm.internal.l.g(handler, "handler");
            return Boolean.FALSE;
        }
    }

    public q() {
        E0(true);
    }

    @Override // Sb.C1069d
    public boolean I0(C1069d<?> handler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        return !this.disallowInterruption;
    }

    @Override // Sb.C1069d
    public boolean J0(C1069d<?> handler) {
        kotlin.jvm.internal.l.g(handler, "handler");
        Boolean boolH = this.hook.h(handler);
        if (boolH != null) {
            return boolH.booleanValue();
        }
        if (super.J0(handler)) {
            return true;
        }
        if (handler instanceof q) {
            q qVar = (q) handler;
            if (qVar.getState() == 4 && qVar.disallowInterruption) {
                return false;
            }
        }
        boolean z10 = this.disallowInterruption;
        return !(getState() == 4 && handler.getState() == 4 && !z10) && getState() == 4 && !z10 && (!this.hook.a() || handler.getTag() > 0);
    }

    /* JADX INFO: renamed from: S0, reason: from getter */
    public final boolean getDisallowInterruption() {
        return this.disallowInterruption;
    }

    public final q T0(boolean disallowInterruption) {
        this.disallowInterruption = disallowInterruption;
        return this;
    }

    public final q U0(boolean shouldActivateOnStart) {
        this.shouldActivateOnStart = shouldActivateOnStart;
        return this;
    }

    @Override // Sb.C1069d
    protected void g0() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setAction(3);
        d dVar = this.hook;
        View view = getView();
        kotlin.jvm.internal.l.d(motionEventObtain);
        dVar.f(view, motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // Sb.C1069d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
        View view = getView();
        kotlin.jvm.internal.l.d(view);
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        boolean zC = com.swmansion.gesturehandler.react.a.c(context);
        if ((view instanceof RNGestureHandlerButtonViewManager.a) && zC) {
            return;
        }
        if (event.getActionMasked() == 1) {
            if (getState() != 0 || this.hook.b(event)) {
                this.hook.f(view, event);
                if ((getState() == 0 || getState() == 2) && this.hook.d(view)) {
                    i();
                }
                if (getState() == 0) {
                    o();
                } else {
                    z();
                }
            } else {
                o();
            }
            this.hook.g(event);
            return;
        }
        if (getState() != 0 && getState() != 2) {
            if (getState() == 4) {
                this.hook.f(view, event);
                return;
            }
            return;
        }
        if (this.shouldActivateOnStart) {
            INSTANCE.b(view, event);
            this.hook.f(view, event);
            i();
        } else if (INSTANCE.b(view, event)) {
            this.hook.f(view, event);
            i();
        } else if (this.hook.c()) {
            this.hook.e(event);
        } else {
            if (getState() == 2 || !this.hook.b(event)) {
                return;
            }
            n();
        }
    }

    @Override // Sb.C1069d
    protected void j0() {
        KeyEvent.Callback view = getView();
        if (view instanceof d) {
            this.hook = (d) view;
            return;
        }
        if (view instanceof com.facebook.react.views.textinput.j) {
            this.hook = new c(this, (com.facebook.react.views.textinput.j) view);
            return;
        }
        if (view instanceof com.facebook.react.views.swiperefresh.a) {
            this.hook = new g(this, (com.facebook.react.views.swiperefresh.a) view);
            return;
        }
        if (view instanceof com.facebook.react.views.scroll.f) {
            this.hook = new f();
            return;
        }
        if (view instanceof com.facebook.react.views.scroll.e) {
            this.hook = new f();
        } else if (view instanceof com.facebook.react.views.text.i) {
            this.hook = new h();
        } else if (view instanceof com.facebook.react.views.view.g) {
            this.hook = new e();
        }
    }

    @Override // Sb.C1069d
    protected void k0() {
        this.hook = f8121R;
    }

    @Override // Sb.C1069d
    public void o0() {
        super.o0();
        this.shouldActivateOnStart = false;
        this.disallowInterruption = false;
    }
}
