package X3;

import Z3.v;
import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MultiTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T> implements m<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<? extends m<T>> f10683b;

    @SafeVarargs
    public g(m<T>... mVarArr) {
        if (mVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f10683b = Arrays.asList(mVarArr);
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        Iterator<? extends m<T>> it = this.f10683b.iterator();
        while (it.hasNext()) {
            it.next().a(messageDigest);
        }
    }

    @Override // X3.m
    public v<T> b(Context context, v<T> vVar, int i10, int i11) {
        Iterator<? extends m<T>> it = this.f10683b.iterator();
        v<T> vVar2 = vVar;
        while (it.hasNext()) {
            v<T> vVarB = it.next().b(context, vVar2, i10, i11);
            if (vVar2 != null && !vVar2.equals(vVar) && !vVar2.equals(vVarB)) {
                vVar2.recycle();
            }
            vVar2 = vVarB;
        }
        return vVar2;
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f10683b.equals(((g) obj).f10683b);
        }
        return false;
    }

    @Override // X3.f
    public int hashCode() {
        return this.f10683b.hashCode();
    }
}
