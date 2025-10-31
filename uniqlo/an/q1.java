package an;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snackbars.kt */
/* loaded from: classes2.dex */
public final class q1 {
    public static void a(@NotNull Snackbar snackbar, int i10) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(snackbar, "snackbar");
        BaseTransientBottomBar.f fVar = snackbar.f9442i;
        Intrinsics.checkNotNullExpressionValue(fVar, "getView(...)");
        ViewGroup.LayoutParams layoutParams2 = fVar.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.f) {
            ViewGroup.LayoutParams layoutParams3 = fVar.getLayoutParams();
            Intrinsics.d(layoutParams3, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.f fVar2 = (CoordinatorLayout.f) layoutParams3;
            fVar2.setMargins(((ViewGroup.MarginLayoutParams) fVar2).leftMargin, ((ViewGroup.MarginLayoutParams) fVar2).topMargin, ((ViewGroup.MarginLayoutParams) fVar2).rightMargin, ((ViewGroup.MarginLayoutParams) fVar2).bottomMargin + ((int) lj.k.b(Double.valueOf(88.0d))) + i10);
            layoutParams = fVar2;
        } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams4 = fVar.getLayoutParams();
            Intrinsics.d(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
            layoutParams5.setMargins(layoutParams5.leftMargin, layoutParams5.topMargin, layoutParams5.rightMargin, layoutParams5.bottomMargin + ((int) lj.k.b(Double.valueOf(108.0d))) + i10);
            layoutParams = layoutParams5;
        } else if (layoutParams2 instanceof ConstraintLayout.b) {
            ViewGroup.LayoutParams layoutParams6 = fVar.getLayoutParams();
            Intrinsics.d(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams6;
            bVar.setMargins(((ViewGroup.MarginLayoutParams) bVar).leftMargin, ((ViewGroup.MarginLayoutParams) bVar).topMargin, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin + ((int) lj.k.b(Double.valueOf(108.0d))) + i10);
            layoutParams = bVar;
        } else {
            ViewGroup.LayoutParams layoutParams7 = fVar.getLayoutParams();
            Intrinsics.d(layoutParams7, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams = layoutParams7;
        }
        fVar.setLayoutParams(layoutParams);
    }
}
