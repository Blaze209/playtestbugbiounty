package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: ParcelFileDescriptorBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class w implements k<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f33888a;

    public w(n nVar) {
        this.f33888a = nVar;
    }

    @Override // X3.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, i iVar) {
        return this.f33888a.d(parcelFileDescriptor, i10, i11, iVar);
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, i iVar) {
        return this.f33888a.o(parcelFileDescriptor);
    }
}
