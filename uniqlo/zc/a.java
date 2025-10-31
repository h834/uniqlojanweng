package zc;

import ac.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.c1;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;
import w0.f;

/* compiled from: NavigationBarItemView.java */
/* loaded from: classes2.dex */
public abstract class a extends FrameLayout implements k.a {

    /* renamed from: a, reason: collision with root package name */
    public ColorStateList f38276a;

    /* renamed from: b, reason: collision with root package name */
    public Drawable f38277b;

    /* renamed from: c, reason: collision with root package name */
    public int f38278c;

    /* renamed from: d, reason: collision with root package name */
    public int f38279d;

    /* renamed from: e, reason: collision with root package name */
    public int f38280e;

    /* renamed from: f, reason: collision with root package name */
    public int f38281f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f38282i;

    /* renamed from: p, reason: collision with root package name */
    public int f38283p;

    /* renamed from: q, reason: collision with root package name */
    public int f38284q;

    /* renamed from: r, reason: collision with root package name */
    public h f38285r;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f38286s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f38287t;
    public Drawable u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f38288v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f38289w;

    /* renamed from: x, reason: collision with root package name */
    public gc.a f38290x;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f38274y = {R.attr.state_checked};

    /* renamed from: z, reason: collision with root package name */
    public static final b f38275z = new b();
    public static final c A = new c();

    /* compiled from: NavigationBarItemView.java */
    /* renamed from: zc.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0547a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f38291a;

        public RunnableC0547a(int i10) {
            this.f38291a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.e(this.f38291a);
        }
    }

    /* compiled from: NavigationBarItemView.java */
    /* loaded from: classes2.dex */
    public static class b {
    }

    /* compiled from: NavigationBarItemView.java */
    /* loaded from: classes2.dex */
    public static class c extends b {
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(TextView textView, int i10) {
        int complexToDimensionPixelSize;
        textView.setTextAppearance(i10);
        Context context = textView.getContext();
        if (i10 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, g.R);
            TypedValue typedValue = new TypedValue();
            boolean value = obtainStyledAttributes.getValue(0, typedValue);
            obtainStyledAttributes.recycle();
            if (value) {
                if (typedValue.getComplexUnit() == 2) {
                    complexToDimensionPixelSize = Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density);
                } else {
                    complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
                }
                if (complexToDimensionPixelSize == 0) {
                    textView.setTextSize(0, complexToDimensionPixelSize);
                    return;
                }
                return;
            }
        }
        complexToDimensionPixelSize = 0;
        if (complexToDimensionPixelSize == 0) {
        }
    }

    private View getIconOrContainer() {
        return null;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < indexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof a) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        int minimumWidth;
        gc.a aVar = this.f38290x;
        if (aVar == null) {
            minimumWidth = 0;
        } else {
            minimumWidth = aVar.getMinimumWidth() - this.f38290x.f14709e.f14718b.E.intValue();
        }
        Math.max(minimumWidth, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).leftMargin);
        throw null;
    }

    public final void a() {
        h hVar = this.f38285r;
        if (hVar != null) {
            setChecked(hVar.isChecked());
        }
    }

    public final void b() {
        Drawable drawable = this.f38277b;
        if (this.f38276a != null) {
            getActiveIndicatorDrawable();
            if (this.f38288v) {
                getActiveIndicatorDrawable();
            }
            if (drawable == null) {
                drawable = new RippleDrawable(cd.a.a(this.f38276a), null, null);
            }
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.q(this, drawable);
        setDefaultFocusHighlightEnabled(true);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(@NonNull h hVar) {
        CharSequence charSequence;
        int i10;
        this.f38285r = hVar;
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setIcon(hVar.getIcon());
        setTitle(hVar.f2243e);
        setId(hVar.f2239a);
        if (!TextUtils.isEmpty(hVar.f2254q)) {
            setContentDescription(hVar.f2254q);
        }
        if (!TextUtils.isEmpty(hVar.f2255r)) {
            charSequence = hVar.f2255r;
        } else {
            charSequence = hVar.f2243e;
        }
        c1.a(this, charSequence);
        if (hVar.isVisible()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        setVisibility(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public Drawable getActiveIndicatorDrawable() {
        return null;
    }

    public gc.a getBadge() {
        return this.f38290x;
    }

    public int getItemBackgroundResId() {
        return com.uniqlo.sg.catalogue.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f38285r;
    }

    public int getItemDefaultMarginResId() {
        return com.uniqlo.sg.catalogue.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f38283p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        throw null;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    @NonNull
    public final int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        h hVar = this.f38285r;
        if (hVar != null && hVar.isCheckable() && this.f38285r.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f38274y);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        gc.a aVar = this.f38290x;
        if (aVar != null && aVar.isVisible()) {
            h hVar = this.f38285r;
            CharSequence charSequence = hVar.f2243e;
            if (!TextUtils.isEmpty(hVar.f2254q)) {
                charSequence = this.f38285r.f2254q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f38290x.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) f.c.a(0, 1, getItemVisiblePosition(), 1, isSelected()).f33724a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) f.a.f33712e.f33719a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.uniqlo.sg.catalogue.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new RunnableC0547a(i10));
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f38288v = z10;
        b();
    }

    public void setActiveIndicatorHeight(int i10) {
        e(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.f38280e != i10) {
            this.f38280e = i10;
            a();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        e(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f38289w = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        e(getWidth());
    }

    public void setBadge(@NonNull gc.a aVar) {
        gc.a aVar2 = this.f38290x;
        if (aVar2 == aVar) {
            return;
        }
        if (aVar2 != null) {
        }
        this.f38290x = aVar;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    public void setChecked(boolean z10) {
        throw null;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        throw null;
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f38287t) {
            return;
        }
        this.f38287t = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            Drawable mutate = drawable.mutate();
            this.u = mutate;
            ColorStateList colorStateList = this.f38286s;
            if (colorStateList != null) {
                a.b.h(mutate, colorStateList);
            }
        }
        throw null;
    }

    public void setIconSize(int i10) {
        throw null;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f38286s = colorStateList;
        if (this.f38285r != null && (drawable = this.u) != null) {
            a.b.h(drawable, colorStateList);
            this.u.invalidateSelf();
        }
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : j0.a.getDrawable(getContext(), i10));
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f38279d != i10) {
            this.f38279d = i10;
            a();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f38278c != i10) {
            this.f38278c = i10;
            a();
        }
    }

    public void setItemPosition(int i10) {
        this.f38283p = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f38276a = colorStateList;
        b();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f38281f != i10) {
            this.f38281f = i10;
            if (this.f38289w) {
            }
            getWidth();
            a();
        }
    }

    public void setShifting(boolean z10) {
        if (this.f38282i != z10) {
            this.f38282i = z10;
            a();
        }
    }

    public void setTextAppearanceActive(int i10) {
        this.f38284q = i10;
        d(null, i10);
        throw null;
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.f38284q);
        throw null;
    }

    public void setTextAppearanceInactive(int i10) {
        d(null, i10);
        throw null;
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
        } else {
            throw null;
        }
    }

    public void setTitle(CharSequence charSequence) {
        throw null;
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f38277b = drawable;
        b();
    }

    public final void e(int i10) {
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
    }
}
