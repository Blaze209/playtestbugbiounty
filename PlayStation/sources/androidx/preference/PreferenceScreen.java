package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.res.k;
import p252q2.c;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f20165c0;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, k.a(context, c.f44769f, R.attr.preferenceScreenStyle));
        this.f20165c0 = true;
    }

    @Override // androidx.preference.Preference
    protected void x() {
        if (j() == null && h() == null && J() != 0) {
            o();
            throw null;
        }
    }
}
