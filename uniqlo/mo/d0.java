package mo;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlpAdapter.kt */
/* loaded from: classes2.dex */
public final class d0 extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f23363a;

    public d0(e0 e0Var) {
        this.f23363a = e0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0045, code lost:
    
        if (((androidx.recyclerview.widget.GridLayoutManager) r8).a1() == (r7.m() - 1)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        if (r3 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        r7.f23367x.c0(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        if (r0 == (r7.m() - 1)) goto L18;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i10, @NotNull RecyclerView recyclerView) {
        int O;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i10 == 2) {
            e0 e0Var = this.f23363a;
            if (!e0Var.f23367x.K0.f15069b) {
                RecyclerView.n layoutManager = recyclerView.getLayoutManager();
                Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                boolean z10 = true;
                View c12 = gridLayoutManager.c1(gridLayoutManager.H() - 1, -1, true, false);
                if (c12 == null) {
                    O = -1;
                } else {
                    O = RecyclerView.n.O(c12);
                }
                if (O == -1) {
                    RecyclerView.n layoutManager2 = recyclerView.getLayoutManager();
                    Intrinsics.d(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                }
            }
        }
    }
}
