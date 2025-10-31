package l9;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingAdapters.kt */
/* loaded from: classes.dex */
public final class c {
    public static final void a(@NotNull final View view, boolean z10, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Animation animation = view.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        int i10 = 0;
        if (num == null) {
            if (!z10) {
                if (!z10) {
                    i10 = 8;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            view.setVisibility(i10);
            return;
        }
        if (z10) {
            view.setVisibility(0);
            ViewPropertyAnimator animate = view.animate();
            if (num2 != null) {
                animate.setStartDelay(num2.intValue());
            }
            animate.alpha(1.0f).setDuration(num.intValue()).start();
            return;
        }
        view.animate().alpha(0.0f).setDuration(num.intValue()).withEndAction(new Runnable() { // from class: l9.b
            @Override // java.lang.Runnable
            public final void run() {
                View this_setVisibleForBinding = view;
                Intrinsics.checkNotNullParameter(this_setVisibleForBinding, "$this_setVisibleForBinding");
                this_setVisibleForBinding.setVisibility(8);
            }
        }).start();
    }
}
