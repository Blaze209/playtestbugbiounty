package com.swmansion.rnscreens;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import kotlin.Metadata;

/* JADX INFO: compiled from: SearchViewFormatter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0005R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u0004\u0018\u00010#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010$R\u001c\u0010*\u001a\n '*\u0004\u0018\u00010&0&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001c\u0010-\u001a\n '*\u0004\u0018\u00010+0+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010,R\u001c\u0010.\u001a\n '*\u0004\u0018\u00010+0+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010,¨\u0006/"}, d2 = {"Lcom/swmansion/rnscreens/n0;", "", "Landroidx/appcompat/widget/SearchView;", "searchView", "<init>", "(Landroidx/appcompat/widget/SearchView;)V", "", "textColor", "Lqc/E;", "h", "(Ljava/lang/Integer;)V", "tintColor", "i", "headerIconColor", "e", "hintTextColor", "f", "", "placeholder", "", "shouldShowHintSearchIcon", "g", "(Ljava/lang/String;Z)V", "a", "Landroidx/appcompat/widget/SearchView;", "getSearchView", "()Landroidx/appcompat/widget/SearchView;", "setSearchView", "b", "Ljava/lang/Integer;", "defaultTextColor", "Landroid/graphics/drawable/Drawable;", "c", "Landroid/graphics/drawable/Drawable;", "defaultTintBackground", "Landroid/widget/EditText;", "()Landroid/widget/EditText;", "searchEditText", "Landroid/view/View;", "kotlin.jvm.PlatformType", "d", "()Landroid/view/View;", "searchTextPlate", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "searchIcon", "searchCloseIcon", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SearchView searchView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Integer defaultTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Drawable defaultTintBackground;

    public n0(SearchView searchView) {
        kotlin.jvm.internal.l.g(searchView, "searchView");
        this.searchView = searchView;
    }

    private final ImageView a() {
        return (ImageView) this.searchView.findViewById(p067e.f.f31379y);
    }

    private final EditText b() {
        View viewFindViewById = this.searchView.findViewById(p067e.f.f31342D);
        if (viewFindViewById instanceof EditText) {
            return (EditText) viewFindViewById;
        }
        return null;
    }

    private final ImageView c() {
        return (ImageView) this.searchView.findViewById(p067e.f.f31378x);
    }

    private final View d() {
        return this.searchView.findViewById(p067e.f.f31341C);
    }

    public final void e(Integer headerIconColor) {
        if (headerIconColor != null) {
            int iIntValue = headerIconColor.intValue();
            c().setColorFilter(iIntValue);
            a().setColorFilter(iIntValue);
        }
    }

    public final void f(Integer hintTextColor) {
        if (hintTextColor != null) {
            int iIntValue = hintTextColor.intValue();
            EditText editTextB = b();
            if (editTextB != null) {
                editTextB.setHintTextColor(iIntValue);
            }
        }
    }

    public final void g(String placeholder, boolean shouldShowHintSearchIcon) {
        kotlin.jvm.internal.l.g(placeholder, "placeholder");
        if (shouldShowHintSearchIcon) {
            this.searchView.setQueryHint(placeholder);
            return;
        }
        EditText editTextB = b();
        if (editTextB != null) {
            editTextB.setHint(placeholder);
        }
    }

    public final void h(Integer textColor) {
        EditText editTextB;
        ColorStateList textColors;
        Integer num = this.defaultTextColor;
        if (textColor == null) {
            if (num == null || (editTextB = b()) == null) {
                return;
            }
            editTextB.setTextColor(num.intValue());
            return;
        }
        if (num == null) {
            EditText editTextB2 = b();
            this.defaultTextColor = (editTextB2 == null || (textColors = editTextB2.getTextColors()) == null) ? null : Integer.valueOf(textColors.getDefaultColor());
        }
        EditText editTextB3 = b();
        if (editTextB3 != null) {
            editTextB3.setTextColor(textColor.intValue());
        }
    }

    public final void i(Integer tintColor) {
        Drawable drawable = this.defaultTintBackground;
        if (tintColor != null) {
            if (drawable == null) {
                this.defaultTintBackground = d().getBackground();
            }
            d().setBackgroundColor(tintColor.intValue());
        } else if (drawable != null) {
            d().setBackground(drawable);
        }
    }
}
