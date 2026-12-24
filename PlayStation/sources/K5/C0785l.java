package K5;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: K5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskStorageCacheFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0785l implements InterfaceC0790q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC0786m f4693a;

    public C0785l(InterfaceC0786m interfaceC0786m) {
        this.f4693a = interfaceC0786m;
    }

    private static G4.g b(G4.d dVar, G4.f fVar) {
        return c(dVar, fVar, Executors.newSingleThreadExecutor());
    }

    private static G4.g c(G4.d dVar, G4.f fVar, Executor executor) {
        return new G4.g(fVar, dVar.h(), new G4.g.c(dVar.k(), dVar.j(), dVar.f()), dVar.e(), dVar.d(), dVar.g(), executor, dVar.i());
    }

    @Override // K5.InterfaceC0790q
    public G4.k a(G4.d dVar) {
        return b(dVar, this.f4693a.a(dVar));
    }
}
