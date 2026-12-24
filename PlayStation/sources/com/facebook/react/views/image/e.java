package com.facebook.react.views.image;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: MultiPostprocessor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0011B\u0017\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/facebook/react/views/image/e;", "LU5/d;", "", "postprocessors", "<init>", "(Ljava/util/List;)V", "", "getName", "()Ljava/lang/String;", "LF4/d;", "c", "()LF4/d;", "Landroid/graphics/Bitmap;", "sourceBitmap", "LH5/d;", "bitmapFactory", "LP4/a;", "a", "(Landroid/graphics/Bitmap;LH5/d;)LP4/a;", "Ljava/util/List;", "b", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements U5.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<U5.d> postprocessors;

    /* JADX INFO: renamed from: com.facebook.react.views.image.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MultiPostprocessor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/views/image/e$a;", "", "<init>", "()V", "", "LU5/d;", "postprocessors", "a", "(Ljava/util/List;)LU5/d;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U5.d a(List<? extends U5.d> postprocessors) {
            l.g(postprocessors, "postprocessors");
            int size = postprocessors.size();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (size != 0) {
                return size != 1 ? new e(postprocessors, defaultConstructorMarker) : postprocessors.get(0);
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ e(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @Override // U5.d
    public P4.a<Bitmap> a(Bitmap sourceBitmap, H5.d bitmapFactory) {
        Bitmap bitmapM0;
        l.g(sourceBitmap, "sourceBitmap");
        l.g(bitmapFactory, "bitmapFactory");
        P4.a<Bitmap> aVarA = null;
        try {
            P4.a<Bitmap> aVarClone = null;
            for (U5.d dVar : this.postprocessors) {
                if (aVarClone == null || (bitmapM0 = aVarClone.m0()) == null) {
                    bitmapM0 = sourceBitmap;
                }
                aVarA = dVar.a(bitmapM0, bitmapFactory);
                P4.a.i0(aVarClone);
                aVarClone = aVarA.clone();
            }
            if (aVarA != null) {
                P4.a<Bitmap> aVarClone2 = aVarA.clone();
                l.f(aVarClone2, "clone(...)");
                P4.a.i0(aVarA);
                return aVarClone2;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + this.postprocessors.size()).toString());
        } catch (Throwable th) {
            P4.a.i0(null);
            throw th;
        }
    }

    @Override // U5.d
    public F4.d c() {
        List<U5.d> list = this.postprocessors;
        ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((U5.d) it.next()).c());
        }
        return new F4.f(arrayList);
    }

    @Override // U5.d
    public String getName() {
        return "MultiPostProcessor (" + C3181o.p0(this.postprocessors, ",", null, null, 0, null, null, 62, null) + ")";
    }

    private e(List<? extends U5.d> list) {
        this.postprocessors = new LinkedList(list);
    }
}
