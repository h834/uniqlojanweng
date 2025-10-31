package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.c;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;

/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {
    public boolean A;
    public final int B;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f2305q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f2306r;

    /* renamed from: s, reason: collision with root package name */
    public View f2307s;

    /* renamed from: t, reason: collision with root package name */
    public View f2308t;
    public View u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f2309v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f2310w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f2311x;

    /* renamed from: y, reason: collision with root package name */
    public final int f2312y;

    /* renamed from: z, reason: collision with root package name */
    public final int f2313z;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m.a f2314a;

        public a(m.a aVar) {
            this.f2314a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f2314a.c();
        }
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        Drawable drawable;
        int resourceId;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mp.t.D, R.attr.actionModeStyle, 0);
        if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = j.a.a(context, resourceId);
        } else {
            drawable = obtainStyledAttributes.getDrawable(0);
        }
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        e0.d.q(this, drawable);
        this.f2312y = obtainStyledAttributes.getResourceId(5, 0);
        this.f2313z = obtainStyledAttributes.getResourceId(4, 0);
        this.f2495e = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.B = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public final void f(m.a aVar) {
        View view = this.f2307s;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.B, (ViewGroup) this, false);
            this.f2307s = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f2307s);
        }
        View findViewById = this.f2307s.findViewById(R.id.action_mode_close_button);
        this.f2308t = findViewById;
        findViewById.setOnClickListener(new a(aVar));
        androidx.appcompat.view.menu.f e10 = aVar.e();
        c cVar = this.f2494d;
        if (cVar != null) {
            cVar.b();
            c.a aVar2 = cVar.B;
            if (aVar2 != null && aVar2.b()) {
                aVar2.f2272j.dismiss();
            }
        }
        c cVar2 = new c(getContext());
        this.f2494d = cVar2;
        cVar2.f2529t = true;
        cVar2.u = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        e10.b(this.f2494d, this.f2492b);
        c cVar3 = this.f2494d;
        androidx.appcompat.view.menu.k kVar = cVar3.f2172p;
        if (kVar == null) {
            androidx.appcompat.view.menu.k kVar2 = (androidx.appcompat.view.menu.k) cVar3.f2168d.inflate(cVar3.f2170f, (ViewGroup) this, false);
            cVar3.f2172p = kVar2;
            kVar2.b(cVar3.f2167c);
            cVar3.h();
        }
        androidx.appcompat.view.menu.k kVar3 = cVar3.f2172p;
        if (kVar != kVar3) {
            ((ActionMenuView) kVar3).setPresenter(cVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) kVar3;
        this.f2493c = actionMenuView;
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        e0.d.q(actionMenuView, null);
        addView(this.f2493c, layoutParams);
    }

    public final void g() {
        int i10;
        if (this.f2309v == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2309v = linearLayout;
            this.f2310w = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f2311x = (TextView) this.f2309v.findViewById(R.id.action_bar_subtitle);
            int i11 = this.f2312y;
            if (i11 != 0) {
                this.f2310w.setTextAppearance(getContext(), i11);
            }
            int i12 = this.f2313z;
            if (i12 != 0) {
                this.f2311x.setTextAppearance(getContext(), i12);
            }
        }
        this.f2310w.setText(this.f2305q);
        this.f2311x.setText(this.f2306r);
        boolean z10 = !TextUtils.isEmpty(this.f2305q);
        boolean z11 = !TextUtils.isEmpty(this.f2306r);
        TextView textView = this.f2311x;
        int i13 = 0;
        if (z11) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        LinearLayout linearLayout2 = this.f2309v;
        if (!z10 && !z11) {
            i13 = 8;
        }
        linearLayout2.setVisibility(i13);
        if (this.f2309v.getParent() == null) {
            addView(this.f2309v);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f2306r;
    }

    public CharSequence getTitle() {
        return this.f2305q;
    }

    public final void h() {
        removeAllViews();
        this.u = null;
        this.f2493c = null;
        this.f2494d = null;
        View view = this.f2308t;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f2494d;
        if (cVar != null) {
            cVar.b();
            c.a aVar = this.f2494d.B;
            if (aVar != null && aVar.b()) {
                aVar.f2272j.dismiss();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingLeft;
        int paddingRight;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean a10 = g1.a(this);
        if (a10) {
            paddingLeft = (i12 - i10) - getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f2307s;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2307s.getLayoutParams();
            if (a10) {
                i14 = marginLayoutParams.rightMargin;
            } else {
                i14 = marginLayoutParams.leftMargin;
            }
            if (a10) {
                i15 = marginLayoutParams.leftMargin;
            } else {
                i15 = marginLayoutParams.rightMargin;
            }
            if (a10) {
                i16 = paddingLeft - i14;
            } else {
                i16 = paddingLeft + i14;
            }
            int d5 = androidx.appcompat.widget.a.d(i16, paddingTop, paddingTop2, this.f2307s, a10) + i16;
            if (a10) {
                i17 = d5 - i15;
            } else {
                i17 = d5 + i15;
            }
            paddingLeft = i17;
        }
        LinearLayout linearLayout = this.f2309v;
        if (linearLayout != null && this.u == null && linearLayout.getVisibility() != 8) {
            paddingLeft += androidx.appcompat.widget.a.d(paddingLeft, paddingTop, paddingTop2, this.f2309v, a10);
        }
        View view2 = this.u;
        if (view2 != null) {
            androidx.appcompat.widget.a.d(paddingLeft, paddingTop, paddingTop2, view2, a10);
        }
        if (a10) {
            paddingRight = getPaddingLeft();
        } else {
            paddingRight = (i12 - i10) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.f2493c;
        if (actionMenuView != null) {
            androidx.appcompat.widget.a.d(paddingRight, paddingTop, paddingTop2, actionMenuView, !a10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean z10;
        int i13;
        int i14 = 1073741824;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            if (View.MeasureSpec.getMode(i11) != 0) {
                int size = View.MeasureSpec.getSize(i10);
                int i15 = this.f2495e;
                if (i15 <= 0) {
                    i15 = View.MeasureSpec.getSize(i11);
                }
                int paddingBottom = getPaddingBottom() + getPaddingTop();
                int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
                int i16 = i15 - paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, Integer.MIN_VALUE);
                View view = this.f2307s;
                if (view != null) {
                    int c10 = androidx.appcompat.widget.a.c(view, paddingLeft, makeMeasureSpec);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2307s.getLayoutParams();
                    paddingLeft = c10 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                }
                ActionMenuView actionMenuView = this.f2493c;
                if (actionMenuView != null && actionMenuView.getParent() == this) {
                    paddingLeft = androidx.appcompat.widget.a.c(this.f2493c, paddingLeft, makeMeasureSpec);
                }
                LinearLayout linearLayout = this.f2309v;
                if (linearLayout != null && this.u == null) {
                    if (this.A) {
                        this.f2309v.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                        int measuredWidth = this.f2309v.getMeasuredWidth();
                        if (measuredWidth <= paddingLeft) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            paddingLeft -= measuredWidth;
                        }
                        LinearLayout linearLayout2 = this.f2309v;
                        if (z10) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        linearLayout2.setVisibility(i13);
                    } else {
                        paddingLeft = androidx.appcompat.widget.a.c(linearLayout, paddingLeft, makeMeasureSpec);
                    }
                }
                View view2 = this.u;
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    int i17 = layoutParams.width;
                    if (i17 != -2) {
                        i12 = 1073741824;
                    } else {
                        i12 = Integer.MIN_VALUE;
                    }
                    if (i17 >= 0) {
                        paddingLeft = Math.min(i17, paddingLeft);
                    }
                    int i18 = layoutParams.height;
                    if (i18 == -2) {
                        i14 = Integer.MIN_VALUE;
                    }
                    if (i18 >= 0) {
                        i16 = Math.min(i18, i16);
                    }
                    this.u.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i12), View.MeasureSpec.makeMeasureSpec(i16, i14));
                }
                if (this.f2495e <= 0) {
                    int childCount = getChildCount();
                    int i19 = 0;
                    for (int i20 = 0; i20 < childCount; i20++) {
                        int measuredHeight = getChildAt(i20).getMeasuredHeight() + paddingBottom;
                        if (measuredHeight > i19) {
                            i19 = measuredHeight;
                        }
                    }
                    setMeasuredDimension(size, i19);
                    return;
                }
                setMeasuredDimension(size, i15);
                return;
            }
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i10) {
        this.f2495e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.u;
        if (view2 != null) {
            removeView(view2);
        }
        this.u = view;
        if (view != null && (linearLayout = this.f2309v) != null) {
            removeView(linearLayout);
            this.f2309v = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2306r = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f2305q = charSequence;
        g();
        v0.e0.n(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.A) {
            requestLayout();
        }
        this.A = z10;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
