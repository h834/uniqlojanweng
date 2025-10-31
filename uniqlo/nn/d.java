package nn;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import ij.u1;
import lj.s0;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u1 f24545a;

    public d(View view, u1 u1Var) {
        this.f24545a = u1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        u1 u1Var = this.f24545a;
        TextView textView = u1Var.D;
        int measuredWidth = textView.getMeasuredWidth();
        ViewGroup.MarginLayoutParams c10 = s0.c(textView);
        int i11 = 0;
        if (c10 != null) {
            i10 = c10.getMarginStart();
        } else {
            i10 = 0;
        }
        int i12 = measuredWidth + i10;
        View view = u1Var.F;
        int measuredWidth2 = view.getMeasuredWidth();
        ViewGroup.MarginLayoutParams c11 = s0.c(view);
        if (c11 != null) {
            i11 = c11.getMarginStart();
        }
        u1Var.q0(Integer.valueOf(u1Var.f15082e.getMeasuredWidth() - (i12 + (measuredWidth2 + i11))));
    }
}
