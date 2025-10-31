package com.fastretailing.design.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.e0;
import v0.o;
import v0.p0;

/* compiled from: SmoothAppBarLayoutBehavior.kt */
@Metadata
/* loaded from: classes.dex */
public final class SmoothAppBarLayoutBehavior extends AppBarLayout.Behavior {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmoothAppBarLayoutBehavior(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: I */
    public final void o(@NotNull CoordinatorLayout coordinatorLayout, @NotNull AppBarLayout child, @NotNull View target, int i10, int i11, @NotNull int[] consumed, int i12) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        super.o(coordinatorLayout, child, target, i10, i11, consumed, i12);
        N(i11, child, target, i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(int i10, AppBarLayout appBarLayout, View view, int i11) {
        if (i11 == 1) {
            int x10 = x();
            if ((i10 < 0 && x10 == 0) || (i10 > 0 && x10 == (-appBarLayout.getTotalScrollRange()))) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (view instanceof o) {
                    ((o) view).a(1);
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void p(CoordinatorLayout coordinatorLayout, View view, View target, int i10, int i11) {
        AppBarLayout child = (AppBarLayout) view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        N(i10, child, target, i11);
    }
}
