package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import p252q2.c;

/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Context f20114f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ArrayAdapter f20115g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Spinner f20116h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f20117i0;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f44766c);
    }

    private void Q() {
        this.f20115g0.clear();
        if (J() != null) {
            for (CharSequence charSequence : J()) {
                this.f20115g0.add(charSequence.toString());
            }
        }
    }

    protected ArrayAdapter P() {
        return new ArrayAdapter(this.f20114f0, R.layout.simple_spinner_dropdown_item);
    }

    @Override // androidx.preference.Preference
    protected void v() {
        super.v();
        this.f20115g0.notifyDataSetChanged();
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected void x() {
        this.f20116h0.performClick();
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20117i0 = new a();
        this.f20114f0 = context;
        this.f20115g0 = P();
        Q();
    }

    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (i10 >= 0) {
                String string = DropDownPreference.this.L()[i10].toString();
                if (string.equals(DropDownPreference.this.M()) || !DropDownPreference.this.b(string)) {
                    return;
                }
                DropDownPreference.this.O(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}
