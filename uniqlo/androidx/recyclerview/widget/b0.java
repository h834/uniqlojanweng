package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ScrollbarHelper.java */
/* loaded from: classes.dex */
public final class b0 {
    public static int a(RecyclerView.a0 a0Var, w wVar, View view, View view2, RecyclerView.n nVar, boolean z10) {
        if (nVar.H() != 0 && a0Var.b() != 0 && view != null && view2 != null) {
            if (!z10) {
                return Math.abs(RecyclerView.n.O(view) - RecyclerView.n.O(view2)) + 1;
            }
            return Math.min(wVar.l(), wVar.b(view2) - wVar.e(view));
        }
        return 0;
    }

    public static int b(RecyclerView.a0 a0Var, w wVar, View view, View view2, RecyclerView.n nVar, boolean z10, boolean z11) {
        int max;
        if (nVar.H() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(RecyclerView.n.O(view), RecyclerView.n.O(view2));
        int max2 = Math.max(RecyclerView.n.O(view), RecyclerView.n.O(view2));
        if (z11) {
            max = Math.max(0, (a0Var.b() - max2) - 1);
        } else {
            max = Math.max(0, min);
        }
        if (!z10) {
            return max;
        }
        return Math.round((max * (Math.abs(wVar.b(view2) - wVar.e(view)) / (Math.abs(RecyclerView.n.O(view) - RecyclerView.n.O(view2)) + 1))) + (wVar.k() - wVar.e(view)));
    }

    public static int c(RecyclerView.a0 a0Var, w wVar, View view, View view2, RecyclerView.n nVar, boolean z10) {
        if (nVar.H() != 0 && a0Var.b() != 0 && view != null && view2 != null) {
            if (!z10) {
                return a0Var.b();
            }
            return (int) (((wVar.b(view2) - wVar.e(view)) / (Math.abs(RecyclerView.n.O(view) - RecyclerView.n.O(view2)) + 1)) * a0Var.b());
        }
        return 0;
    }
}
