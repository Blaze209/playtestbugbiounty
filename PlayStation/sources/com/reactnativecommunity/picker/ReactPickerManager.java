package com.reactnativecommunity.picker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1979t0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.yoga.p;
import com.facebook.yoga.q;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ReactPickerManager extends BaseViewManager<j, l> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BLUR_PICKER = 2;
    private static final ReadableArray EMPTY_ARRAY = Arguments.createArray();
    private static final int FOCUS_PICKER = 1;
    private static final int SET_NATIVE_SELECTED = 3;

    private static class a implements j.c, j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f29712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final EventDispatcher f29713b;

        public a(j jVar, EventDispatcher eventDispatcher) {
            this.f29712a = jVar;
            this.f29713b = eventDispatcher;
        }

        @Override // com.reactnativecommunity.picker.j.c
        public void a(int i10) {
            this.f29713b.c(new d(this.f29712a.getId(), i10));
        }

        @Override // com.reactnativecommunity.picker.j.b
        public void b() {
            this.f29713b.c(new com.reactnativecommunity.picker.b(this.f29712a.getId()));
        }

        @Override // com.reactnativecommunity.picker.j.b
        public void c() {
            this.f29713b.c(new c(this.f29712a.getId()));
        }
    }

    private static class b extends BaseAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final LayoutInflater f29714q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f29715u = 1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Integer f29716v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private ReadableArray f29717w;

        public b(Context context, ReadableArray readableArray) {
            this.f29717w = readableArray;
            this.f29714q = (LayoutInflater) p009a6.a.c(context.getSystemService("layout_inflater"));
        }

        private View b(int i10, View view, ViewGroup viewGroup, boolean z10) {
            Integer num;
            ReadableMap item = getItem(i10);
            ReadableMap map = item.hasKey("style") ? item.getMap("style") : null;
            if (view == null) {
                view = this.f29714q.inflate(z10 ? g.f29722a : g.f29723b, viewGroup, false);
            }
            boolean z11 = item.hasKey("enabled") ? item.getBoolean("enabled") : true;
            view.setEnabled(z11);
            view.setClickable(!z11);
            TextView textView = (TextView) view;
            textView.setText(item.getString("label"));
            textView.setMaxLines(this.f29715u);
            if (map != null) {
                if (!map.hasKey("backgroundColor") || map.isNull("backgroundColor")) {
                    view.setBackgroundColor(0);
                } else {
                    view.setBackgroundColor(map.getInt("backgroundColor"));
                }
                if (map.hasKey("color") && !map.isNull("color")) {
                    textView.setTextColor(map.getInt("color"));
                }
                if (map.hasKey("fontSize") && !map.isNull("fontSize") && map.getDouble("fontSize") > 0.1d) {
                    textView.setTextSize((float) map.getDouble("fontSize"));
                }
                if (map.hasKey("fontFamily") && !map.isNull("fontFamily") && map.getString("fontFamily").length() > 0) {
                    String str = "fonts/" + map.getString("fontFamily") + ".ttf";
                    try {
                        view.getContext().getAssets().open(str);
                        textView.setTypeface(Typeface.createFromAsset(view.getContext().getAssets(), str));
                    } catch (IOException unused) {
                        textView.setTypeface(Typeface.create(map.getString("fontFamily"), 0));
                    }
                }
            }
            if (!z10 && (num = this.f29716v) != null) {
                textView.setTextColor(num.intValue());
            } else if (item.hasKey("color") && !item.isNull("color")) {
                textView.setTextColor(item.getInt("color"));
            }
            if (item.hasKey("contentDescription") && !item.isNull("contentDescription")) {
                textView.setContentDescription(item.getString("contentDescription"));
            }
            if (item.hasKey("fontFamily") && !item.isNull("fontFamily")) {
                textView.setTypeface(Typeface.create(item.getString("fontFamily"), 0));
            }
            if (com.facebook.react.modules.i18nmanager.a.f().i(view.getContext())) {
                view.setLayoutDirection(1);
                view.setTextDirection(4);
            } else {
                view.setLayoutDirection(0);
                view.setTextDirection(3);
            }
            return view;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReadableMap getItem(int i10) {
            ReadableArray readableArray = this.f29717w;
            if (readableArray == null) {
                return null;
            }
            return readableArray.getMap(i10);
        }

        public void c(ReadableArray readableArray) {
            this.f29717w = readableArray;
            notifyDataSetChanged();
        }

        public void d(int i10) {
            this.f29715u = i10;
            notifyDataSetChanged();
        }

        public void e(Integer num) {
            this.f29716v = num;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            ReadableArray readableArray = this.f29717w;
            if (readableArray == null) {
                return 0;
            }
            return readableArray.size();
        }

        @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            return b(i10, view, viewGroup, true);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return b(i10, view, viewGroup, false);
        }
    }

    public void blur(j jVar) {
        jVar.clearFocus();
    }

    public void focus(j jVar) {
        jVar.performClick();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return p058d6.d.f("focus", 1, "blur", 2, "setNativeSelected", 3);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return p058d6.d.a().b("topSelect", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onSelect", "captured", "onSelectCapture"))).b("topFocus", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onFocus", "captured", "onFocusCapture"))).b("topBlur", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onBlur", "captured", "onBlurCapture"))).a();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends l> getShadowNodeClass() {
        return l.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f10, p pVar, float f11, p pVar2, float[] fArr) {
        int iApplyDimension;
        j jVar = new j(context);
        b bVar = new b(context, readableMap2.getArray("items"));
        int i10 = readableMap2.getInt("numberOfLines");
        if (i10 > 0) {
            bVar.d(i10);
        }
        int i11 = readableMap2.getInt("selected");
        if (i11 < 0 || i11 >= bVar.getCount()) {
            iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, Resources.getSystem().getDisplayMetrics());
        } else {
            View dropDownView = "dropdown".equals(readableMap2.getString("mode")) ? bVar.getDropDownView(i11, null, jVar) : bVar.getView(i11, null, jVar);
            jVar.h(dropDownView, View.MeasureSpec.makeMeasureSpec(jVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            iApplyDimension = dropDownView.getMeasuredHeight();
        }
        return q.a(0.0f, C1950e0.f(iApplyDimension));
    }

    @F6.a(customType = "Color", name = "color")
    public void setColor(j jVar, Integer num) {
        jVar.setPrimaryColor(num);
        b bVar = (b) jVar.getAdapter();
        if (bVar != null) {
            bVar.e(num);
        }
    }

    @F6.a(name = "dropdownIconColor")
    public void setDropdownIconColor(j jVar, int i10) {
        jVar.setDropdownIconColor(i10);
    }

    @F6.a(name = "dropdownIconRippleColor")
    public void setDropdownIconRippleColor(j jVar, int i10) {
        jVar.setDropdownIconRippleColor(i10);
    }

    @F6.a(defaultBoolean = true, name = "enabled")
    public void setEnabled(j jVar, boolean z10) {
        jVar.setEnabled(z10);
    }

    @F6.a(name = "items")
    public void setItems(j jVar, ReadableArray readableArray) {
        b bVar = (b) jVar.getAdapter();
        if (bVar != null) {
            bVar.c(readableArray);
            return;
        }
        b bVar2 = new b(jVar.getContext(), readableArray);
        bVar2.e(jVar.getPrimaryColor());
        jVar.setAdapter((SpinnerAdapter) bVar2);
    }

    public void setNativeSelected(j jVar, int i10) {
        jVar.setStagedSelection(i10);
    }

    @F6.a(defaultInt = 1, name = "numberOfLines")
    public void setNumberOfLines(j jVar, int i10) {
        b bVar = (b) jVar.getAdapter();
        if (bVar != null) {
            bVar.d(i10);
            return;
        }
        b bVar2 = new b(jVar.getContext(), EMPTY_ARRAY);
        bVar2.e(jVar.getPrimaryColor());
        bVar2.d(i10);
        jVar.setAdapter((SpinnerAdapter) bVar2);
    }

    @F6.a(name = "prompt")
    public void setPrompt(j jVar, String str) {
        jVar.setPrompt(str);
    }

    @F6.a(name = "selected")
    public void setSelected(j jVar, int i10) {
        jVar.setStagedSelection(i10);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(j jVar, Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(D0 d10, j jVar) {
        EventDispatcher eventDispatcherC = J0.c(d10, jVar.getId());
        if (eventDispatcherC == null) {
            return;
        }
        a aVar = new a(jVar, eventDispatcherC);
        jVar.setOnSelectListener(aVar);
        jVar.setOnFocusListener(aVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public l createShadowNodeInstance() {
        return new l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(j jVar) {
        super.onAfterUpdateTransaction(jVar);
        jVar.j();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @F6.a(name = "backgroundColor")
    public void setBackgroundColor(j jVar, int i10) {
        jVar.setBackgroundColor(i10);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(j jVar, C1979t0 c1979t0, C0 c10) {
        jVar.setStateWrapper(c10);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(j jVar, int i10, ReadableArray readableArray) {
        Map<String, Integer> commandsMap = getCommandsMap();
        if (commandsMap == null) {
            return;
        }
        for (Map.Entry<String, Integer> entry : commandsMap.entrySet()) {
            if (i10 == entry.getValue().intValue()) {
                receiveCommand(jVar, entry.getKey(), readableArray);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(j jVar, String str, ReadableArray readableArray) {
        p009a6.a.c(jVar);
        str.hashCode();
        switch (str) {
            case "blur":
                blur(jVar);
                break;
            case "focus":
                focus(jVar);
                break;
            case "setNativeSelected":
                p009a6.a.c(readableArray);
                setNativeSelected(jVar, readableArray.getInt(0));
                break;
        }
    }
}
