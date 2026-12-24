package p167k7;

import X3.i;
import Z3.v;
import android.graphics.drawable.Drawable;
import p137i7.g;
import p179l4.e;
import p212n7.l;

/* JADX INFO: compiled from: FrameDrawableTranscoder.java */
/* JADX INFO: loaded from: classes2.dex */
class d implements e<com.github.penfeizhou.animation.decode.b, Drawable> {

    /* JADX INFO: compiled from: FrameDrawableTranscoder.java */
    class a extends p134i4.b<Drawable> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p010a7.a f38126u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Drawable drawable, p010a7.a aVar) {
            super(drawable);
            this.f38126u = aVar;
        }

        @Override // Z3.v
        public int a() {
            return this.f38126u.d();
        }

        @Override // Z3.v
        public Class<Drawable> b() {
            return Drawable.class;
        }

        @Override // p134i4.b, Z3.r
        public void initialize() {
            super.initialize();
        }

        @Override // Z3.v
        public void recycle() {
            this.f38126u.stop();
        }
    }

    /* JADX INFO: compiled from: FrameDrawableTranscoder.java */
    class b extends p134i4.b<Drawable> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p197m7.a f38128u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Drawable drawable, p197m7.a aVar) {
            super(drawable);
            this.f38128u = aVar;
        }

        @Override // Z3.v
        public int a() {
            return this.f38128u.d();
        }

        @Override // Z3.v
        public Class<Drawable> b() {
            return Drawable.class;
        }

        @Override // p134i4.b, Z3.r
        public void initialize() {
            super.initialize();
        }

        @Override // Z3.v
        public void recycle() {
            this.f38128u.stop();
        }
    }

    /* JADX INFO: compiled from: FrameDrawableTranscoder.java */
    class c extends p134i4.b<Drawable> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p122h7.a f38130u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Drawable drawable, p122h7.a aVar) {
            super(drawable);
            this.f38130u = aVar;
        }

        @Override // Z3.v
        public int a() {
            return this.f38130u.d();
        }

        @Override // Z3.v
        public Class<Drawable> b() {
            return Drawable.class;
        }

        @Override // p134i4.b, Z3.r
        public void initialize() {
            super.initialize();
        }

        @Override // Z3.v
        public void recycle() {
            this.f38130u.stop();
        }
    }

    /* JADX INFO: renamed from: k7.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrameDrawableTranscoder.java */
    class C0430d extends p134i4.b<Drawable> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p059d7.a f38132u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0430d(Drawable drawable, p059d7.a aVar) {
            super(drawable);
            this.f38132u = aVar;
        }

        @Override // Z3.v
        public int a() {
            return this.f38132u.d();
        }

        @Override // Z3.v
        public Class<Drawable> b() {
            return Drawable.class;
        }

        @Override // p134i4.b, Z3.r
        public void initialize() {
            super.initialize();
        }

        @Override // Z3.v
        public void recycle() {
            this.f38132u.stop();
        }
    }

    d() {
    }

    @Override // p179l4.e
    public v<Drawable> a(v<com.github.penfeizhou.animation.decode.b> vVar, i iVar) {
        com.github.penfeizhou.animation.decode.b bVar = vVar.get();
        boolean zBooleanValue = ((Boolean) iVar.c(p167k7.a.f38119d)).booleanValue();
        if (bVar instanceof p027b7.b) {
            p010a7.a aVar = new p010a7.a((p027b7.b) bVar);
            aVar.h(false);
            aVar.i(zBooleanValue);
            return new a(aVar, aVar);
        }
        if (bVar instanceof l) {
            p197m7.a aVar2 = new p197m7.a((l) bVar);
            aVar2.h(false);
            aVar2.i(zBooleanValue);
            return new b(aVar2, aVar2);
        }
        if (bVar instanceof g) {
            p122h7.a aVar3 = new p122h7.a((g) bVar);
            aVar3.h(false);
            aVar3.i(zBooleanValue);
            return new c(aVar3, aVar3);
        }
        if (!(bVar instanceof p075e7.a)) {
            return null;
        }
        p059d7.a aVar4 = new p059d7.a((p075e7.a) bVar);
        aVar4.h(false);
        aVar4.i(zBooleanValue);
        return new C0430d(aVar4, aVar4);
    }
}
