package com.swmansion.rnscreens.gamma.tabs;

import android.R;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.C1394l0;
import androidx.core.view.E;
import com.facebook.react.uimanager.C1950e0;
import kotlin.Metadata;

/* JADX INFO: compiled from: TabsHostAppearanceApplicator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/o;", "", "Landroidx/appcompat/view/d;", "context", "Lcom/google/android/material/bottomnavigation/c;", "bottomNavigationView", "<init>", "(Landroidx/appcompat/view/d;Lcom/google/android/material/bottomnavigation/c;)V", "", "attr", "a", "(I)I", "Lcom/swmansion/rnscreens/gamma/tabs/m;", "tabsHost", "Lqc/E;", "e", "(Lcom/swmansion/rnscreens/gamma/tabs/m;)V", "c", "Landroid/view/MenuItem;", "menuItem", "Lcom/swmansion/rnscreens/gamma/tabs/a;", "tabScreen", "d", "(Landroid/view/MenuItem;Lcom/swmansion/rnscreens/gamma/tabs/a;)V", "b", "Landroidx/appcompat/view/d;", "Lcom/google/android/material/bottomnavigation/c;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"PrivateResource"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final androidx.appcompat.view.d context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.google.android.material.bottomnavigation.c bottomNavigationView;

    public o(androidx.appcompat.view.d context, com.google.android.material.bottomnavigation.c bottomNavigationView) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(bottomNavigationView, "bottomNavigationView");
        this.context = context;
        this.bottomNavigationView = bottomNavigationView;
    }

    private final int a(int attr) {
        TypedValue typedValue = new TypedValue();
        this.context.getTheme().resolveAttribute(attr, typedValue, true);
        return typedValue.data;
    }

    public final void b(MenuItem menuItem, a tabScreen) {
        kotlin.jvm.internal.l.g(menuItem, "menuItem");
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        Menu menu = this.bottomNavigationView.getMenu();
        kotlin.jvm.internal.l.f(menu, "getMenu(...)");
        int iV = Yd.l.v(E.a(menu), menuItem);
        String badgeValue = tabScreen.getBadgeValue();
        if (badgeValue == null) {
            p273r8.a aVarD = this.bottomNavigationView.d(iV);
            if (aVarD != null) {
                aVarD.W(false);
                return;
            }
            return;
        }
        Integer numJ = Zd.l.j(badgeValue);
        p273r8.a aVarE = this.bottomNavigationView.e(iV);
        kotlin.jvm.internal.l.f(aVarE, "getOrCreateBadge(...)");
        aVarE.W(true);
        aVarE.e();
        aVarE.d();
        if (numJ != null) {
            aVarE.U(numJ.intValue());
        } else if (!kotlin.jvm.internal.l.c(badgeValue, "")) {
            aVarE.V(badgeValue);
        }
        Integer tabBarItemBadgeTextColor = tabScreen.getTabBarItemBadgeTextColor();
        aVarE.T(tabBarItemBadgeTextColor != null ? tabBarItemBadgeTextColor.intValue() : a(p243p8.b.f42517k));
        Integer tabBarItemBadgeBackgroundColor = tabScreen.getTabBarItemBadgeBackgroundColor();
        aVarE.S(tabBarItemBadgeBackgroundColor != null ? tabBarItemBadgeBackgroundColor.intValue() : a(p243p8.b.f42516j));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    public final void c(m tabsHost) {
        int iIntValue;
        Integer numJ;
        float dimension;
        float dimension2;
        kotlin.jvm.internal.l.g(tabsHost, "tabsHost");
        View childAt = this.bottomNavigationView.getChildAt(0);
        kotlin.jvm.internal.l.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        for (View view : C1394l0.a((ViewGroup) childAt)) {
            TextView textView = (TextView) view.findViewById(p243p8.f.f42639L);
            TextView textView2 = (TextView) view.findViewById(p243p8.f.f42640M);
            boolean zC = kotlin.jvm.internal.l.c(tabsHost.getTabBarItemTitleFontStyle(), "italic");
            if (kotlin.jvm.internal.l.c(tabsHost.getTabBarItemTitleFontWeight(), "bold")) {
                iIntValue = 700;
            } else {
                String tabBarItemTitleFontWeight = tabsHost.getTabBarItemTitleFontWeight();
                iIntValue = (tabBarItemTitleFontWeight == null || (numJ = Zd.l.j(tabBarItemTitleFontWeight)) == null) ? 400 : numJ.intValue();
            }
            p074e6.a aVarC = p074e6.a.INSTANCE.c();
            String tabBarItemTitleFontFamily = tabsHost.getTabBarItemTitleFontFamily();
            if (tabBarItemTitleFontFamily == null) {
                tabBarItemTitleFontFamily = "";
            }
            Typeface typefaceF = aVarC.f(tabBarItemTitleFontFamily, iIntValue, zC, this.context.getAssets());
            Float tabBarItemTitleFontSize = tabsHost.getTabBarItemTitleFontSize();
            if (tabBarItemTitleFontSize == null) {
                dimension = this.context.getResources().getDimension(p243p8.d.f42580h);
            } else {
                if (tabBarItemTitleFontSize.floatValue() <= 0.0f) {
                    tabBarItemTitleFontSize = null;
                }
                if (tabBarItemTitleFontSize != null) {
                    dimension = C1950e0.l(tabBarItemTitleFontSize.floatValue(), 0.0f, 2, null);
                } else {
                    dimension = this.context.getResources().getDimension(p243p8.d.f42580h);
                }
            }
            Float tabBarItemTitleFontSizeActive = tabsHost.getTabBarItemTitleFontSizeActive();
            if (tabBarItemTitleFontSizeActive == null) {
                dimension2 = this.context.getResources().getDimension(p243p8.d.f42580h);
            } else {
                if (tabBarItemTitleFontSizeActive.floatValue() <= 0.0f) {
                    tabBarItemTitleFontSizeActive = null;
                }
                if (tabBarItemTitleFontSizeActive != null) {
                    dimension2 = C1950e0.l(tabBarItemTitleFontSizeActive.floatValue(), 0.0f, 2, null);
                } else {
                    dimension2 = this.context.getResources().getDimension(p243p8.d.f42580h);
                }
            }
            textView2.setTextSize(0, dimension);
            textView2.setTypeface(typefaceF);
            textView.setTextSize(0, dimension2);
            textView.setTypeface(typefaceF);
        }
    }

    public final void d(MenuItem menuItem, a tabScreen) {
        kotlin.jvm.internal.l.g(menuItem, "menuItem");
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        menuItem.setTitle(tabScreen.getTabTitle());
        menuItem.setIcon(tabScreen.getIcon());
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    public final void e(m tabsHost) {
        kotlin.jvm.internal.l.g(tabsHost, "tabsHost");
        int i10 = 0;
        this.bottomNavigationView.setVisibility(0);
        com.google.android.material.bottomnavigation.c cVar = this.bottomNavigationView;
        Integer tabBarBackgroundColor = tabsHost.getTabBarBackgroundColor();
        cVar.setBackgroundColor(tabBarBackgroundColor != null ? tabBarBackgroundColor.intValue() : a(p243p8.b.f42526t));
        int[][] iArr = {new int[]{-16842912}, new int[]{R.attr.state_checked}};
        Integer tabBarItemTitleFontColor = tabsHost.getTabBarItemTitleFontColor();
        int iIntValue = tabBarItemTitleFontColor != null ? tabBarItemTitleFontColor.intValue() : a(p243p8.b.f42520n);
        Integer tabBarItemTitleFontColorActive = tabsHost.getTabBarItemTitleFontColorActive();
        this.bottomNavigationView.setItemTextColor(new ColorStateList(iArr, new int[]{iIntValue, (tabBarItemTitleFontColorActive == null && (tabBarItemTitleFontColorActive = tabsHost.getTabBarItemTitleFontColor()) == null) ? a(p243p8.b.f42523q) : tabBarItemTitleFontColorActive.intValue()}));
        Integer tabBarItemIconColor = tabsHost.getTabBarItemIconColor();
        int iIntValue2 = tabBarItemIconColor != null ? tabBarItemIconColor.intValue() : a(p243p8.b.f42520n);
        Integer tabBarItemIconColorActive = tabsHost.getTabBarItemIconColorActive();
        this.bottomNavigationView.setItemIconTintList(new ColorStateList(iArr, new int[]{iIntValue2, (tabBarItemIconColorActive == null && (tabBarItemIconColorActive = tabsHost.getTabBarItemIconColor()) == null) ? a(p243p8.b.f42518l) : tabBarItemIconColorActive.intValue()}));
        String tabBarItemLabelVisibilityMode = tabsHost.getTabBarItemLabelVisibilityMode();
        if (tabBarItemLabelVisibilityMode == null) {
            i10 = -1;
        } else {
            int iHashCode = tabBarItemLabelVisibilityMode.hashCode();
            if (iHashCode != -63201645) {
                if (iHashCode != 1191572123) {
                    if (iHashCode == 1648599514 && tabBarItemLabelVisibilityMode.equals("unlabeled")) {
                        i10 = 2;
                    } else {
                        i10 = -1;
                    }
                } else if (!tabBarItemLabelVisibilityMode.equals("selected")) {
                    i10 = -1;
                }
            } else if (tabBarItemLabelVisibilityMode.equals("labeled")) {
                i10 = 1;
            } else {
                i10 = -1;
            }
        }
        this.bottomNavigationView.setLabelVisibilityMode(i10);
        Integer tabBarItemRippleColor = tabsHost.getTabBarItemRippleColor();
        this.bottomNavigationView.setItemRippleColor(ColorStateList.valueOf(tabBarItemRippleColor != null ? tabBarItemRippleColor.intValue() : a(p243p8.b.f42473A)));
        Integer tabBarItemActiveIndicatorColor = tabsHost.getTabBarItemActiveIndicatorColor();
        int iIntValue3 = tabBarItemActiveIndicatorColor != null ? tabBarItemActiveIndicatorColor.intValue() : a(p243p8.b.f42524r);
        this.bottomNavigationView.setItemActiveIndicatorEnabled(tabsHost.u());
        this.bottomNavigationView.setItemActiveIndicatorColor(ColorStateList.valueOf(iIntValue3));
    }
}
