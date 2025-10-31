package ko;

import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import ij.gw;
import ko.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ProductListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class u extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t.e f21749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gw f21750b;

    public u(t.e eVar, gw gwVar) {
        this.f21749a = eVar;
        this.f21750b = gwVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        m1 m1Var = this.f21749a.f21739d;
        RecyclerView.n layoutManager = this.f21750b.F.getLayoutManager();
        if (layoutManager != null) {
            parcelable = layoutManager.q0();
        } else {
            parcelable = null;
        }
        m1Var.F0 = parcelable;
    }
}
