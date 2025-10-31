package ko;

import android.view.View;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import h2.x0;
import ko.j;
import ko.t;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f21584b;

    public /* synthetic */ i(j jVar, int i10) {
        this.f21583a = i10;
        this.f21584b = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, androidx.recyclerview.widget.RecyclerView$d0] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, androidx.recyclerview.widget.RecyclerView$d0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        zl.c cVar;
        h1.o<ek.n0> oVar;
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = this.f21583a;
        j this$0 = this.f21584b;
        switch (i14) {
            case 0:
                j.b bVar = j.f21586h1;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.D() && this$0.W.f3764d.isAtLeast(k.b.STARTED)) {
                    SwipeRefreshLayout swipeRefreshPLPTemplateLayout = this$0.t0().N;
                    Intrinsics.checkNotNullExpressionValue(swipeRefreshPLPTemplateLayout, "swipeRefreshPLPTemplateLayout");
                    int i15 = 1;
                    if (swipeRefreshPLPTemplateLayout.getVisibility() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        RecyclerView.f adapter = this$0.t0().F.getAdapter();
                        if (adapter != null) {
                            i12 = adapter.m();
                        } else {
                            i12 = 0;
                        }
                        for (int i16 = 0; i16 < i12; i16++) {
                            RecyclerView.f adapter2 = this$0.t0().F.getAdapter();
                            Intrinsics.d(adapter2, "null cannot be cast to non-null type com.xwray.groupie.GroupAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                            gp.i I = ((gp.e) adapter2).I(i16);
                            Intrinsics.checkNotNullExpressionValue(I, "getItem(...)");
                            if (I instanceof t.e) {
                                RecyclerView.f adapter3 = this$0.t0().F.getAdapter();
                                Intrinsics.d(adapter3, "null cannot be cast to non-null type com.xwray.groupie.GroupAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                                int H = ((gp.e) adapter3).H(I);
                                if (H != -1) {
                                    ms.y yVar = new ms.y();
                                    ?? G = this$0.t0().F.G(H);
                                    yVar.f23716a = G;
                                    if (G == 0) {
                                        this$0.t0().F.e0(H);
                                        this$0.t0().F.post(new x0(yVar, H, 2, this$0));
                                    } else {
                                        View view = G.f5531a;
                                        if (view != null) {
                                            i13 = view.getBottom();
                                        } else {
                                            i13 = 0;
                                        }
                                        this$0.A0(i13);
                                    }
                                }
                            }
                        }
                        return;
                    }
                    RecyclerView.f adapter4 = this$0.t0().E.getAdapter();
                    if (adapter4 != null) {
                        i10 = adapter4.m();
                    } else {
                        i10 = 0;
                    }
                    for (int i17 = 0; i17 < i10; i17++) {
                        RecyclerView.f adapter5 = this$0.t0().E.getAdapter();
                        Intrinsics.d(adapter5, "null cannot be cast to non-null type com.xwray.groupie.GroupAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                        gp.i I2 = ((gp.e) adapter5).I(i17);
                        Intrinsics.checkNotNullExpressionValue(I2, "getItem(...)");
                        if (I2 instanceof t.e) {
                            RecyclerView.f adapter6 = this$0.t0().E.getAdapter();
                            Intrinsics.d(adapter6, "null cannot be cast to non-null type com.xwray.groupie.GroupAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                            int H2 = ((gp.e) adapter6).H(I2);
                            if (H2 != -1) {
                                ms.y yVar2 = new ms.y();
                                ?? G2 = this$0.t0().E.G(H2);
                                yVar2.f23716a = G2;
                                if (G2 == 0) {
                                    this$0.t0().E.e0(H2);
                                    this$0.t0().E.post(new pm.k0(yVar2, H2, i15, this$0));
                                } else {
                                    View view2 = G2.f5531a;
                                    if (view2 != null) {
                                        i11 = view2.getBottom();
                                    } else {
                                        i11 = 0;
                                    }
                                    this$0.A0(i11);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                mo.e0 e0Var = this$0.Z0;
                if (e0Var != null) {
                    e0Var.B.s();
                }
                zl.c cVar2 = this$0.f21607s0;
                if (cVar2 != null && (oVar = cVar2.f38766j1) != null) {
                    Intrinsics.checkNotNullParameter(oVar, "<this>");
                    ek.n0 n0Var = oVar.f15070b;
                    if (n0Var != null) {
                        str = n0Var.f13140f;
                        cVar = this$0.f21607s0;
                        if (cVar == null) {
                            if (str == null) {
                                str = "";
                            }
                            cVar.d0(str);
                            return;
                        }
                        return;
                    }
                }
                str = null;
                cVar = this$0.f21607s0;
                if (cVar == null) {
                }
                break;
        }
    }
}
