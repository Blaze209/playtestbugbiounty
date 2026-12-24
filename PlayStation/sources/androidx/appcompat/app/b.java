package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;

/* JADX INFO: compiled from: AlertDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends p implements DialogInterface {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final AlertController f13767y;

    /* JADX INFO: compiled from: AlertDialog.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f13768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13769b;

        public a(Context context) {
            this(context, b.m(context, 0));
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13749w = listAdapter;
            bVar.f13750x = onClickListener;
            return this;
        }

        public a b(View view) {
            this.f13768a.f13733g = view;
            return this;
        }

        public a c(Drawable drawable) {
            this.f13768a.f13730d = drawable;
            return this;
        }

        public b create() {
            b bVar = new b(this.f13768a.f13727a, this.f13769b);
            this.f13768a.a(bVar.f13767y);
            bVar.setCancelable(this.f13768a.f13744r);
            if (this.f13768a.f13744r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f13768a.f13745s);
            bVar.setOnDismissListener(this.f13768a.f13746t);
            DialogInterface.OnKeyListener onKeyListener = this.f13768a.f13747u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public a d(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13748v = charSequenceArr;
            bVar.f13750x = onClickListener;
            return this;
        }

        public a e(CharSequence charSequence) {
            this.f13768a.f13734h = charSequence;
            return this;
        }

        public a f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13738l = charSequence;
            bVar.f13740n = onClickListener;
            return this;
        }

        public a g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13741o = charSequence;
            bVar.f13743q = onClickListener;
            return this;
        }

        public Context getContext() {
            return this.f13768a.f13727a;
        }

        public a h(DialogInterface.OnKeyListener onKeyListener) {
            this.f13768a.f13747u = onKeyListener;
            return this;
        }

        public a i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13735i = charSequence;
            bVar.f13737k = onClickListener;
            return this;
        }

        public a j(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13749w = listAdapter;
            bVar.f13750x = onClickListener;
            bVar.f13720I = i10;
            bVar.f13719H = true;
            return this;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13738l = bVar.f13727a.getText(i10);
            this.f13768a.f13740n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f13768a;
            bVar.f13735i = bVar.f13727a.getText(i10);
            this.f13768a.f13737k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f13768a.f13732f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f13768a;
            bVar.f13752z = view;
            bVar.f13751y = 0;
            bVar.f13716E = false;
            return this;
        }

        public a(Context context, int i10) {
            this.f13768a = new AlertController.b(new ContextThemeWrapper(context, b.m(context, i10)));
            this.f13769b = i10;
        }
    }

    protected b(Context context, int i10) {
        super(context, m(context, i10));
        this.f13767y = new AlertController(getContext(), this, getWindow());
    }

    static int m(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p067e.a.f31262o, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView l() {
        return this.f13767y.d();
    }

    @Override // androidx.appcompat.app.p, p002a.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f13767y.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f13767y.f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f13767y.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f13767y.p(charSequence);
    }
}
