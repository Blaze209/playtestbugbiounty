package p165k5;

import L4.n;
import T4.f;
import android.net.Uri;
import p057d5.b;

/* JADX INFO: compiled from: SimpleDraweeView.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class e extends d {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static n<? extends b> f38114B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private b f38115A;

    public static void g(n<? extends b> nVar) {
        f38114B = nVar;
    }

    public b getControllerBuilder() {
        return this.f38115A;
    }

    public void h(int i10, Object obj) {
        i(f.g(i10), obj);
    }

    public void i(Uri uri, Object obj) {
        setController(this.f38115A.C(obj).c(uri).a(getController()).b());
    }

    public void j(String str, Object obj) {
        i(str != null ? Uri.parse(str) : null, obj);
    }

    public void setActualImageResource(int i10) {
        h(i10, null);
    }

    public void setImageRequest(U5.b bVar) {
        setController(this.f38115A.E(bVar).a(getController()).b());
    }

    @Override // p165k5.c, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
    }

    @Override // p165k5.c, android.widget.ImageView
    public void setImageURI(Uri uri) {
        i(uri, null);
    }

    public void setImageURI(String str) {
        j(str, null);
    }
}
