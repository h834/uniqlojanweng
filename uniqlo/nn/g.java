package nn;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import jk.w;
import kk.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponListFragment.kt */
/* loaded from: classes2.dex */
public final class g implements RecyclerView.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f24569a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a.b f24570b;

    public g(f fVar, a.b bVar) {
        this.f24569a = fVar;
        this.f24570b = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        f fVar = this.f24569a;
        w wVar = fVar.f24554j0;
        if (wVar != null) {
            wVar.y(this.f24570b);
            ArrayList arrayList = fVar.s0().D.K;
            if (arrayList != null) {
                arrayList.remove(this);
                return;
            }
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
