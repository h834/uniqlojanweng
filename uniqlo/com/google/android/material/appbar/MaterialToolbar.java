package com.google.android.material.appbar;

import ac.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.Toolbar;
import com.uniqlo.sg.catalogue.R;
import ed.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;
import xc.k;
import xc.l;

/* loaded from: classes2.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: k0, reason: collision with root package name */
    public static final ImageView.ScaleType[] f8968k0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: f0, reason: collision with root package name */
    public Integer f8969f0;
    public boolean g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f8970h0;

    /* renamed from: i0, reason: collision with root package name */
    public ImageView.ScaleType f8971i0;

    /* renamed from: j0, reason: collision with root package name */
    public Boolean f8972j0;

    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, R.attr.toolbarStyle, 2132018509), attributeSet, 0);
        ColorStateList a10;
        Context context2 = getContext();
        TypedArray d5 = k.d(context2, attributeSet, g.J, R.attr.toolbarStyle, 2132018509, new int[0]);
        if (d5.hasValue(2)) {
            setNavigationIconTint(d5.getColor(2, -1));
        }
        this.g0 = d5.getBoolean(4, false);
        this.f8970h0 = d5.getBoolean(3, false);
        int i10 = d5.getInt(1, -1);
        if (i10 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f8968k0;
            if (i10 < scaleTypeArr.length) {
                this.f8971i0 = scaleTypeArr[i10];
            }
        }
        if (d5.hasValue(0)) {
            this.f8972j0 = Boolean.valueOf(d5.getBoolean(0, false));
        }
        d5.recycle();
        Drawable background = getBackground();
        if (background == null) {
            a10 = ColorStateList.valueOf(0);
        } else {
            a10 = tc.a.a(background);
        }
        if (a10 != null) {
            ed.g gVar = new ed.g();
            gVar.k(a10);
            gVar.i(context2);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            gVar.j(e0.i.i(this));
            e0.d.q(this, gVar);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f8971i0;
    }

    public Integer getNavigationIconTint() {
        return this.f8969f0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void k(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof f;
        if (z10) {
            ((f) menu).w();
        }
        super.k(i10);
        if (z10) {
            ((f) menu).v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.c(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = 0;
        ImageView imageView2 = null;
        if (this.g0 || this.f8970h0) {
            ArrayList b9 = l.b(this, getTitle());
            boolean isEmpty = b9.isEmpty();
            l.a aVar = l.f35322a;
            if (isEmpty) {
                textView = null;
            } else {
                textView = (TextView) Collections.min(b9, aVar);
            }
            ArrayList b10 = l.b(this, getSubtitle());
            if (b10.isEmpty()) {
                textView2 = null;
            } else {
                textView2 = (TextView) Collections.max(b10, aVar);
            }
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i15 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i16 = 0; i16 < getChildCount(); i16++) {
                    View childAt = getChildAt(i16);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i15 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i15 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.g0 && textView != null) {
                    t(textView, pair);
                }
                if (this.f8970h0 && textView2 != null) {
                    t(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i14 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i14);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i14++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f8972j0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f8971i0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.b(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f8972j0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f8972j0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f8971i0 != scaleType) {
            this.f8971i0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f8969f0 != null) {
            drawable = drawable.mutate();
            a.b.g(drawable, this.f8969f0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i10) {
        this.f8969f0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f8970h0 != z10) {
            this.f8970h0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.g0 != z10) {
            this.g0 = z10;
            requestLayout();
        }
    }

    public final void t(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i10 += max;
            i11 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i10, textView.getTop(), i11, textView.getBottom());
    }
}
