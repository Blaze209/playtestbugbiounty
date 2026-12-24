package com.swmansion.rnscreens.gamma.tabs;

import android.view.Menu;
import android.view.MenuItem;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: TabsHostAppearanceCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/p;", "", "Landroidx/appcompat/view/d;", "context", "Lcom/google/android/material/bottomnavigation/c;", "bottomNavigationView", "", "Lcom/swmansion/rnscreens/gamma/tabs/e;", "tabScreenFragments", "<init>", "(Landroidx/appcompat/view/d;Lcom/google/android/material/bottomnavigation/c;Ljava/util/List;)V", "Lqc/E;", "b", "()V", "Lcom/swmansion/rnscreens/gamma/tabs/m;", "tabsHost", "c", "(Lcom/swmansion/rnscreens/gamma/tabs/m;)V", "Landroid/view/MenuItem;", "menuItem", "Lcom/swmansion/rnscreens/gamma/tabs/a;", "tabScreen", "a", "(Landroid/view/MenuItem;Lcom/swmansion/rnscreens/gamma/tabs/a;)V", "Lcom/google/android/material/bottomnavigation/c;", "Ljava/util/List;", "Lcom/swmansion/rnscreens/gamma/tabs/o;", "Lcom/swmansion/rnscreens/gamma/tabs/o;", "appearanceApplicator", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.google.android.material.bottomnavigation.c bottomNavigationView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<e> tabScreenFragments;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o appearanceApplicator;

    public p(androidx.appcompat.view.d context, com.google.android.material.bottomnavigation.c bottomNavigationView, List<e> tabScreenFragments) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(bottomNavigationView, "bottomNavigationView");
        kotlin.jvm.internal.l.g(tabScreenFragments, "tabScreenFragments");
        this.bottomNavigationView = bottomNavigationView;
        this.tabScreenFragments = tabScreenFragments;
        this.appearanceApplicator = new o(context, bottomNavigationView);
    }

    private final void b() {
        Menu menu = this.bottomNavigationView.getMenu();
        kotlin.jvm.internal.l.f(menu, "getMenu(...)");
        if (menu.size() != this.tabScreenFragments.size()) {
            this.bottomNavigationView.getMenu().clear();
        }
        int i10 = 0;
        for (Object obj : this.tabScreenFragments) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            e eVar = (e) obj;
            Menu menu2 = this.bottomNavigationView.getMenu();
            kotlin.jvm.internal.l.f(menu2, "getMenu(...)");
            MenuItem menuItemB = q.b(menu2, i10, eVar.getTabScreen());
            if (menuItemB.getItemId() != i10) {
                throw new IllegalStateException("[RNScreens] Illegal state: menu items are shuffled");
            }
            a(menuItemB, eVar.getTabScreen());
            i10 = i11;
        }
    }

    public final void a(MenuItem menuItem, a tabScreen) {
        kotlin.jvm.internal.l.g(menuItem, "menuItem");
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        this.appearanceApplicator.d(menuItem, tabScreen);
        this.appearanceApplicator.b(menuItem, tabScreen);
    }

    public final void c(m tabsHost) {
        kotlin.jvm.internal.l.g(tabsHost, "tabsHost");
        this.appearanceApplicator.e(tabsHost);
        b();
        this.appearanceApplicator.c(tabsHost);
    }
}
