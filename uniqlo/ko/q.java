package ko;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ij.y0;
import ko.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class q extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t.a f21712a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f21713b;

    public q(t.a aVar, y0 y0Var) {
        this.f21712a = aVar;
        this.f21713b = y0Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(int i10, @NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i10 != 0) {
            return;
        }
        t.a aVar = this.f21712a;
        if (aVar.f21729f.f38526a.isEmpty()) {
            return;
        }
        RecyclerView recyclerView2 = this.f21713b.D;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
        aVar.getClass();
        RecyclerView.n layoutManager = recyclerView2.getLayoutManager();
        Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int Z0 = ((LinearLayoutManager) layoutManager).Z0();
        if (Z0 == -1) {
            return;
        }
        Integer invoke = aVar.f21731i.invoke(aVar.f21729f);
        if (invoke == null || invoke.intValue() != Z0) {
            t.a.y(aVar, aVar.f21729f.f38526a.get(Z0));
            aVar.h.invoke(aVar.f21729f, Integer.valueOf(Z0));
        }
    }
}
