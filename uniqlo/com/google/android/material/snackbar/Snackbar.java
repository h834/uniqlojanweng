package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.h;
import com.uniqlo.sg.catalogue.R;

/* loaded from: classes2.dex */
public final class Snackbar extends BaseTransientBottomBar<Snackbar> {
    public static final int[] D = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};
    public final AccessibilityManager B;
    public boolean C;

    /* loaded from: classes2.dex */
    public static final class SnackbarLayout extends BaseTransientBottomBar.f {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.f, android.widget.FrameLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.f, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.f, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.f, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.f, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.f, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.f, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }
    }

    /* loaded from: classes2.dex */
    public static class a extends BaseTransientBottomBar.d<Snackbar> {
        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.d
        public final /* bridge */ /* synthetic */ void b(Snackbar snackbar) {
        }
    }

    public Snackbar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull SnackbarContentLayout snackbarContentLayout, @NonNull SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.B = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    @NonNull
    public static Snackbar h(@NonNull View view, int i10, int i11) {
        return i(view, view.getResources().getText(i10), i11);
    }

    @NonNull
    public static Snackbar i(@NonNull View view, @NonNull CharSequence charSequence, int i10) {
        ViewGroup viewGroup;
        int i11;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (view instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) view;
                break;
            }
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    viewGroup = (ViewGroup) view;
                    break;
                }
                viewGroup2 = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
            }
            if (view == null) {
                viewGroup = viewGroup2;
                break;
            }
        }
        if (viewGroup != null) {
            Context context = viewGroup.getContext();
            LayoutInflater from = LayoutInflater.from(context);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(D);
            int resourceId = obtainStyledAttributes.getResourceId(0, -1);
            boolean z10 = true;
            int resourceId2 = obtainStyledAttributes.getResourceId(1, -1);
            obtainStyledAttributes.recycle();
            if (resourceId == -1 || resourceId2 == -1) {
                z10 = false;
            }
            if (z10) {
                i11 = R.layout.mtrl_layout_snackbar_include;
            } else {
                i11 = R.layout.design_layout_snackbar_include;
            }
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) from.inflate(i11, viewGroup, false);
            Snackbar snackbar = new Snackbar(context, viewGroup, snackbarContentLayout, snackbarContentLayout);
            ((SnackbarContentLayout) snackbar.f9442i.getChildAt(0)).getMessageView().setText(charSequence);
            snackbar.f9444k = i10;
            return snackbar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public final void a() {
        b(3);
    }

    public final int g() {
        int i10;
        int recommendedTimeoutMillis;
        int i11 = this.f9444k;
        if (i11 == -2) {
            return -2;
        }
        int i12 = Build.VERSION.SDK_INT;
        AccessibilityManager accessibilityManager = this.B;
        if (i12 >= 29) {
            if (this.C) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(i11, i10 | 1 | 2);
            return recommendedTimeoutMillis;
        }
        if (this.C && accessibilityManager.isTouchExplorationEnabled()) {
            return -2;
        }
        return i11;
    }

    @NonNull
    public final void j(int i10, View.OnClickListener onClickListener) {
        k(this.h.getText(i10), onClickListener);
    }

    @NonNull
    public final void k(CharSequence charSequence, View.OnClickListener onClickListener) {
        int i10 = 0;
        Button actionView = ((SnackbarContentLayout) this.f9442i.getChildAt(0)).getActionView();
        if (!TextUtils.isEmpty(charSequence)) {
            this.C = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new gd.h(i10, this, onClickListener));
            return;
        }
        actionView.setVisibility(8);
        actionView.setOnClickListener(null);
        this.C = false;
    }

    public final void l() {
        boolean z10;
        h b9 = h.b();
        int g4 = g();
        BaseTransientBottomBar.c cVar = this.u;
        synchronized (b9.f9482a) {
            if (b9.c(cVar)) {
                h.c cVar2 = b9.f9484c;
                cVar2.f9488b = g4;
                b9.f9483b.removeCallbacksAndMessages(cVar2);
                b9.d(b9.f9484c);
                return;
            }
            h.c cVar3 = b9.f9485d;
            boolean z11 = false;
            if (cVar3 != null) {
                if (cVar != null && cVar3.f9487a.get() == cVar) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    z11 = true;
                }
            }
            if (z11) {
                b9.f9485d.f9488b = g4;
            } else {
                b9.f9485d = new h.c(g4, cVar);
            }
            h.c cVar4 = b9.f9484c;
            if (cVar4 == null || !b9.a(cVar4, 4)) {
                b9.f9484c = null;
                h.c cVar5 = b9.f9485d;
                if (cVar5 != null) {
                    b9.f9484c = cVar5;
                    b9.f9485d = null;
                    h.b bVar = cVar5.f9487a.get();
                    if (bVar != null) {
                        bVar.b();
                    } else {
                        b9.f9484c = null;
                    }
                }
            }
        }
    }
}
