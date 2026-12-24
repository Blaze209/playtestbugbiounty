package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p145j0.k;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private List<Preference> f20156U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f20157V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f20158W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f20159X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private int f20160Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    final k<String, Long> f20161Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final Handler f20162a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final Runnable f20163b0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.f20161Z.clear();
            }
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20157V = true;
        this.f20158W = 0;
        this.f20159X = false;
        this.f20160Y = Integer.MAX_VALUE;
        this.f20161Z = new k<>();
        this.f20162a0 = new Handler();
        this.f20163b0 = new a();
        this.f20156U = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44844Y0, i10, i11);
        int i12 = f.f44849a1;
        this.f20157V = androidx.core.content.res.k.b(typedArrayObtainStyledAttributes, i12, i12, true);
        if (typedArrayObtainStyledAttributes.hasValue(f.f44846Z0)) {
            int i13 = f.f44846Z0;
            K(androidx.core.content.res.k.d(typedArrayObtainStyledAttributes, i13, i13, Integer.MAX_VALUE));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public Preference I(int i10) {
        return this.f20156U.get(i10);
    }

    public int J() {
        return this.f20156U.size();
    }

    public void K(int i10) {
        if (i10 != Integer.MAX_VALUE && !t()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.f20160Y = i10;
    }

    @Override // androidx.preference.Preference
    public void w(boolean z10) {
        super.w(z10);
        int iJ = J();
        for (int i10 = 0; i10 < iJ; i10++) {
            I(i10).A(this, z10);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
