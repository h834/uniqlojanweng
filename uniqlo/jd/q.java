package jd;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.m0;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Locale;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;

/* compiled from: MaterialAutoCompleteTextView.java */
/* loaded from: classes2.dex */
public final class q extends androidx.appcompat.widget.d {

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final m0 f17973e;

    /* renamed from: f, reason: collision with root package name */
    public final AccessibilityManager f17974f;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public final Rect f17975i;

    /* renamed from: p, reason: collision with root package name */
    public final int f17976p;

    /* renamed from: q, reason: collision with root package name */
    public final float f17977q;

    /* renamed from: r, reason: collision with root package name */
    public ColorStateList f17978r;

    /* renamed from: s, reason: collision with root package name */
    public int f17979s;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f17980t;

    /* compiled from: MaterialAutoCompleteTextView.java */
    /* loaded from: classes2.dex */
    public class a<T> extends ArrayAdapter<String> {

        /* renamed from: a, reason: collision with root package name */
        public ColorStateList f17981a;

        /* renamed from: b, reason: collision with root package name */
        public ColorStateList f17982b;

        public a(@NonNull Context context, int i10, @NonNull String[] strArr) {
            super(context, i10, strArr);
            b();
        }

        public final void b() {
            boolean z10;
            ColorStateList colorStateList;
            boolean z11;
            boolean z12;
            q qVar = q.this;
            ColorStateList colorStateList2 = qVar.f17980t;
            if (colorStateList2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            ColorStateList colorStateList3 = null;
            if (!z10) {
                colorStateList = null;
            } else {
                int[] iArr = {R.attr.state_pressed};
                colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
            }
            this.f17982b = colorStateList;
            if (qVar.f17979s != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (qVar.f17980t != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    int[] iArr2 = {R.attr.state_hovered, -16842919};
                    int[] iArr3 = {R.attr.state_selected, -16842919};
                    colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{m0.a.b(qVar.f17980t.getColorForState(iArr3, 0), qVar.f17979s), m0.a.b(qVar.f17980t.getColorForState(iArr2, 0), qVar.f17979s), qVar.f17979s});
                }
            }
            this.f17981a = colorStateList3;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            boolean z10;
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                q qVar = q.this;
                Drawable drawable = null;
                if (qVar.getText().toString().contentEquals(textView.getText())) {
                    if (qVar.f17979s != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        ColorDrawable colorDrawable = new ColorDrawable(qVar.f17979s);
                        if (this.f17982b != null) {
                            a.b.h(colorDrawable, this.f17981a);
                            drawable = new RippleDrawable(this.f17982b, colorDrawable, null);
                        } else {
                            drawable = colorDrawable;
                        }
                    }
                }
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.q(textView, drawable);
            }
            return view2;
        }
    }

    public q(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.autoCompleteTextViewStyle, 0), attributeSet, 0);
        this.f17975i = new Rect();
        Context context2 = getContext();
        TypedArray d5 = xc.k.d(context2, attributeSet, ac.g.f467z, com.uniqlo.sg.catalogue.R.attr.autoCompleteTextViewStyle, 2132018148, new int[0]);
        if (d5.hasValue(0) && d5.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f17976p = d5.getResourceId(3, com.uniqlo.sg.catalogue.R.layout.mtrl_auto_complete_simple_item);
        this.f17977q = d5.getDimensionPixelOffset(1, com.uniqlo.sg.catalogue.R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (d5.hasValue(2)) {
            this.f17978r = ColorStateList.valueOf(d5.getColor(2, 0));
        }
        this.f17979s = d5.getColor(4, 0);
        this.f17980t = bd.c.a(context2, d5, 5);
        this.f17974f = (AccessibilityManager) context2.getSystemService("accessibility");
        m0 m0Var = new m0(context2, null, com.uniqlo.sg.catalogue.R.attr.listPopupWindowStyle, 0);
        this.f17973e = m0Var;
        m0Var.G = true;
        androidx.appcompat.widget.p pVar = m0Var.H;
        pVar.setFocusable(true);
        m0Var.f2648w = this;
        pVar.setInputMethodMode(2);
        m0Var.p(getAdapter());
        m0Var.f2649x = new p(this);
        if (d5.hasValue(6)) {
            setSimpleItems(d5.getResourceId(6, 0));
        }
        d5.recycle();
    }

    public static void a(q qVar, Object obj) {
        qVar.setText(qVar.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        boolean z10;
        AccessibilityManager accessibilityManager = this.f17974f;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f17973e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f17978r;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout b9 = b();
        if (b9 != null && b9.M) {
            return b9.getHint();
        }
        return super.getHint();
    }

    public float getPopupElevation() {
        return this.f17977q;
    }

    public int getSimpleItemSelectedColor() {
        return this.f17979s;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f17980t;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        String str;
        super.onAttachedToWindow();
        TextInputLayout b9 = b();
        if (b9 != null && b9.M && super.getHint() == null) {
            String str2 = Build.MANUFACTURER;
            if (str2 == null) {
                str = "";
            } else {
                str = str2.toLowerCase(Locale.ENGLISH);
            }
            if (str.equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17973e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int selectedItemPosition;
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout b9 = b();
            int i12 = 0;
            if (adapter != null && b9 != null) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                m0 m0Var = this.f17973e;
                if (!m0Var.a()) {
                    selectedItemPosition = -1;
                } else {
                    selectedItemPosition = m0Var.f2637c.getSelectedItemPosition();
                }
                int min = Math.min(adapter.getCount(), Math.max(0, selectedItemPosition) + 15);
                View view = null;
                int i13 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i12) {
                        view = null;
                        i12 = itemViewType;
                    }
                    view = adapter.getView(max, view, b9);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i13 = Math.max(i13, view.getMeasuredWidth());
                }
                Drawable h = m0Var.h();
                if (h != null) {
                    Rect rect = this.f17975i;
                    h.getPadding(rect);
                    i13 += rect.left + rect.right;
                }
                i12 = b9.getEndIconView().getMeasuredWidth() + i13;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i12), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        boolean z11;
        AccessibilityManager accessibilityManager = this.f17974f;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t7) {
        super.setAdapter(t7);
        this.f17973e.p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        m0 m0Var = this.f17973e;
        if (m0Var != null) {
            m0Var.k(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f17978r = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof ed.g) {
            ((ed.g) dropDownBackground).k(this.f17978r);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f17973e.f2650y = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        TextInputLayout b9 = b();
        if (b9 != null) {
            b9.s();
        }
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f17979s = i10;
        if (getAdapter() instanceof a) {
            ((a) getAdapter()).b();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f17980t = colorStateList;
        if (getAdapter() instanceof a) {
            ((a) getAdapter()).b();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        boolean z10;
        AccessibilityManager accessibilityManager = this.f17974f;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f17973e.b();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new a(getContext(), this.f17976p, strArr));
    }
}
