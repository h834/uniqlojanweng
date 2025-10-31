package y4;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ViewUtilsApi29.java */
/* loaded from: classes.dex */
public final class k0 extends j0 {
    @Override // y4.j0, y4.q
    public final void b(@NonNull View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // y4.g0
    public final float c(@NonNull View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // y4.g0
    public final void d(@NonNull View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // y4.h0
    public final void e(@NonNull View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // y4.h0
    public final void f(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // y4.h0
    public final void g(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // y4.i0
    public final void h(@NonNull View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }
}
