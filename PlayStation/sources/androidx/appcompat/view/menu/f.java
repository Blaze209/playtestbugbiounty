package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: MenuDialogHelper.java */
/* JADX INFO: loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, j.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f14168q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.appcompat.app.b f14169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    c f14170v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private j.a f14171w;

    public f(e eVar) {
        this.f14168q = eVar;
    }

    public void a() {
        androidx.appcompat.app.b bVar = this.f14169u;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public void b(IBinder iBinder) {
        e eVar = this.f14168q;
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(eVar.w());
        c cVar = new c(aVar.getContext(), p067e.g.f31390j);
        this.f14170v = cVar;
        cVar.h(this);
        this.f14168q.b(this.f14170v);
        aVar.a(this.f14170v.a(), this);
        View viewA = eVar.A();
        if (viewA != null) {
            aVar.b(viewA);
        } else {
            aVar.c(eVar.y()).setTitle(eVar.z());
        }
        aVar.h(this);
        androidx.appcompat.app.b bVarCreate = aVar.create();
        this.f14169u = bVarCreate;
        bVarCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f14169u.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f14169u.show();
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void c(e eVar, boolean z10) {
        if (z10 || eVar == this.f14168q) {
            a();
        }
        j.a aVar = this.f14171w;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean d(e eVar) {
        j.a aVar = this.f14171w;
        if (aVar != null) {
            return aVar.d(eVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f14168q.O((g) this.f14170v.a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f14170v.c(this.f14168q, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f14169u.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f14169u.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f14168q.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f14168q.performShortcut(i10, keyEvent, 0);
    }
}
