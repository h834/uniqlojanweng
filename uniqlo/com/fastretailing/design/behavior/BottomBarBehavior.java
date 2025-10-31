package com.fastretailing.design.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomBarBehavior.kt */
@Metadata
/* loaded from: classes.dex */
public class BottomBarBehavior extends CoordinatorLayout.c<LinearLayout> {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8174a;

    /* renamed from: b, reason: collision with root package name */
    public Snackbar.SnackbarLayout f8175b;

    @Keep
    public BottomBarBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean f(CoordinatorLayout parent, LinearLayout linearLayout, View dependency) {
        LinearLayout child = linearLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        return dependency instanceof Snackbar.SnackbarLayout;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout parent, LinearLayout linearLayout, View dependency) {
        int i10;
        LinearLayout view = linearLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(view, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        boolean z10 = false;
        if (!(dependency instanceof Snackbar.SnackbarLayout)) {
            return false;
        }
        if (!this.f8174a) {
            this.f8174a = true;
            this.f8175b = (Snackbar.SnackbarLayout) dependency;
            Intrinsics.checkNotNullParameter(view, "view");
            Snackbar.SnackbarLayout snackbarLayout = this.f8175b;
            if (snackbarLayout != null) {
                int height = (int) (view.getHeight() - view.getTranslationY());
                View childAt = view.getChildAt(0);
                if (childAt != null) {
                    i10 = childAt.getHeight();
                } else {
                    i10 = 0;
                }
                int paddingStart = snackbarLayout.getPaddingStart();
                int paddingTop = snackbarLayout.getPaddingTop();
                int paddingEnd = snackbarLayout.getPaddingEnd();
                int i11 = height + i10;
                if (snackbarLayout.getResources().getConfiguration().getLayoutDirection() == 1) {
                    z10 = true;
                }
                if (z10) {
                    snackbarLayout.setPadding(paddingEnd, paddingTop, paddingStart, i11);
                } else {
                    snackbarLayout.setPadding(paddingStart, paddingTop, paddingEnd, i11);
                }
                snackbarLayout.requestLayout();
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void i(CoordinatorLayout parent, LinearLayout linearLayout, View dependency) {
        LinearLayout child = linearLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if (dependency instanceof Snackbar.SnackbarLayout) {
            this.f8174a = false;
            this.f8175b = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Keep
    public BottomBarBehavior(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
