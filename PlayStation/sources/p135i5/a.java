package p135i5;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: GestureDetector.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    InterfaceC0417a f36989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f36990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f36991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f36992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f36993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f36994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f36995g;

    /* JADX INFO: renamed from: i5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GestureDetector.java */
    public interface InterfaceC0417a {
        boolean d();
    }

    public a(Context context) {
        this.f36990b = ViewConfiguration.get(context).getScaledTouchSlop();
        a();
    }

    public static a c(Context context) {
        return new a(context);
    }

    public void a() {
        this.f36989a = null;
        e();
    }

    public boolean b() {
        return this.f36991c;
    }

    public boolean d(MotionEvent motionEvent) {
        InterfaceC0417a interfaceC0417a;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f36991c = true;
            this.f36992d = true;
            this.f36993e = motionEvent.getEventTime();
            this.f36994f = motionEvent.getX();
            this.f36995g = motionEvent.getY();
        } else if (action == 1) {
            this.f36991c = false;
            if (Math.abs(motionEvent.getX() - this.f36994f) > this.f36990b || Math.abs(motionEvent.getY() - this.f36995g) > this.f36990b) {
                this.f36992d = false;
            }
            if (this.f36992d && motionEvent.getEventTime() - this.f36993e <= ViewConfiguration.getLongPressTimeout() && (interfaceC0417a = this.f36989a) != null) {
                interfaceC0417a.d();
            }
            this.f36992d = false;
        } else if (action != 2) {
            if (action == 3) {
                this.f36991c = false;
                this.f36992d = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f36994f) > this.f36990b || Math.abs(motionEvent.getY() - this.f36995g) > this.f36990b) {
            this.f36992d = false;
        }
        return true;
    }

    public void e() {
        this.f36991c = false;
        this.f36992d = false;
    }

    public void f(InterfaceC0417a interfaceC0417a) {
        this.f36989a = interfaceC0417a;
    }
}
