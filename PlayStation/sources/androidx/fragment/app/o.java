package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
/* JADX INFO: loaded from: classes.dex */
class o implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final q f16963q;

    o(q qVar) {
        this.f16963q = qVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        v vVarU;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f16963q);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.c.f6901a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(P0.c.f6902b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(P0.c.f6903c, -1);
        String string = typedArrayObtainStyledAttributes.getString(P0.c.f6904d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !m.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        i iVarH0 = resourceId != -1 ? this.f16963q.h0(resourceId) : null;
        if (iVarH0 == null && string != null) {
            iVarH0 = this.f16963q.i0(string);
        }
        if (iVarH0 == null && id2 != -1) {
            iVarH0 = this.f16963q.h0(id2);
        }
        if (iVarH0 == null) {
            iVarH0 = this.f16963q.t0().a(context.getClassLoader(), attributeValue);
            iVarH0.f16867H = true;
            iVarH0.f16876Q = resourceId != 0 ? resourceId : id2;
            iVarH0.f16877R = id2;
            iVarH0.f16878S = string;
            iVarH0.f16868I = true;
            q qVar = this.f16963q;
            iVarH0.f16872M = qVar;
            iVarH0.f16873N = qVar.v0();
            iVarH0.X0(this.f16963q.v0().l(), attributeSet, iVarH0.f16907u);
            vVarU = this.f16963q.h(iVarH0);
            if (q.I0(2)) {
                Log.v("FragmentManager", "Fragment " + iVarH0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (iVarH0.f16868I) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            iVarH0.f16868I = true;
            q qVar2 = this.f16963q;
            iVarH0.f16872M = qVar2;
            iVarH0.f16873N = qVar2.v0();
            iVarH0.X0(this.f16963q.v0().l(), attributeSet, iVarH0.f16907u);
            vVarU = this.f16963q.u(iVarH0);
            if (q.I0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + iVarH0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        R0.c.g(iVarH0, viewGroup);
        iVarH0.f16886a0 = viewGroup;
        vVarU.m();
        vVarU.j();
        View view2 = iVarH0.f16887b0;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (iVarH0.f16887b0.getTag() == null) {
            iVarH0.f16887b0.setTag(string);
        }
        iVarH0.f16887b0.addOnAttachStateChangeListener(new a(vVarU));
        return iVarH0.f16887b0;
    }

    /* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ v f16964q;

        a(v vVar) {
            this.f16964q = vVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            i iVarK = this.f16964q.k();
            this.f16964q.m();
            F.r((ViewGroup) iVarK.f16887b0.getParent(), o.this.f16963q).n();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
