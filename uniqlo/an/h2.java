package an;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewUtils.kt */
/* loaded from: classes2.dex */
public final class h2 {
    public static final void a(@NotNull ViewGroup view, @NotNull String ratio) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        ViewParent parent = view.getParent();
        Intrinsics.d(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.c(constraintLayout);
        cVar.g(view.getId()).f2880d.f2930y = ratio;
        constraintLayout.setConstraintSet(cVar);
    }

    public static void b(View disappearedView, View appearedView) {
        boolean z10;
        Intrinsics.checkNotNullParameter(disappearedView, "disappearedView");
        Intrinsics.checkNotNullParameter(appearedView, "appearedView");
        boolean z11 = true;
        if (disappearedView.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (appearedView.getVisibility() != 0) {
                z11 = false;
            }
            if (z11) {
                return;
            }
        }
        lj.s0.h(disappearedView);
        appearedView.setAlpha(0.0f);
        appearedView.setVisibility(0);
        appearedView.animate().alpha(1.0f).setDuration(1000L);
    }
}
