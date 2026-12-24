package W9;

import V9.C1146j;
import X9.r;
import android.annotation.SuppressLint;
import android.media.MediaActionSound;
import java.io.File;
import java.net.URI;
import kotlin.Metadata;
import p017ae.InterfaceC1317l;
import p262qc.o;
import p262qc.p;
import p354x.X;
import p354x.Y;

/* JADX INFO: compiled from: ImageCapture+takePicture.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LW9/e;", "Lx/X$f;", "Lqc/E;", "b", "()V", "Lx/X$h;", "outputFileResults", "c", "(Lx/X$h;)V", "Lx/Y;", "exception", "d", "(Lx/Y;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 176)
public final class e implements X.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f10316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MediaActionSound f10317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1146j.b f10318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ InterfaceC1317l<PhotoFileInfo> f10319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ File f10320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ X.g f10321f;

    /* JADX WARN: Multi-variable type inference failed */
    public e(boolean z10, MediaActionSound mediaActionSound, C1146j.b bVar, InterfaceC1317l<? super PhotoFileInfo> interfaceC1317l, File file, X.g gVar) {
        this.f10316a = z10;
        this.f10317b = mediaActionSound;
        this.f10318c = bVar;
        this.f10319d = interfaceC1317l;
        this.f10320e = file;
        this.f10321f = gVar;
    }

    @Override // x.X.f
    public void b() {
        MediaActionSound mediaActionSound;
        super.b();
        if (this.f10316a && (mediaActionSound = this.f10317b) != null) {
            mediaActionSound.play(0);
        }
        this.f10318c.i(r.PHOTO);
    }

    @Override // x.X.f
    @SuppressLint({"RestrictedApi"})
    public void c(X.h outputFileResults) {
        kotlin.jvm.internal.l.g(outputFileResults, "outputFileResults");
        if (this.f10319d.c()) {
            URI uri = this.f10320e.toURI();
            kotlin.jvm.internal.l.f(uri, "toURI(...)");
            X.d dVarD = this.f10321f.d();
            kotlin.jvm.internal.l.f(dVarD, "getMetadata(...)");
            this.f10319d.resumeWith(o.b(new PhotoFileInfo(uri, dVarD)));
        }
    }

    @Override // x.X.f
    public void d(Y exception) {
        kotlin.jvm.internal.l.g(exception, "exception");
        if (this.f10319d.c()) {
            InterfaceC1317l<PhotoFileInfo> interfaceC1317l = this.f10319d;
            o.Companion companion = o.INSTANCE;
            interfaceC1317l.resumeWith(o.b(p.a(exception)));
        }
    }
}
