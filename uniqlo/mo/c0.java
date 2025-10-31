package mo;

import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import ij.gw;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlpAdapter.kt */
/* loaded from: classes2.dex */
public final class c0 extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f23359a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gw f23360b;

    public c0(e0 e0Var, gw gwVar) {
        this.f23359a = e0Var;
        this.f23360b = gwVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        zl.c cVar = this.f23359a.f23367x;
        RecyclerView.n layoutManager = this.f23360b.F.getLayoutManager();
        if (layoutManager != null) {
            parcelable = layoutManager.q0();
        } else {
            parcelable = null;
        }
        cVar.F0 = parcelable;
    }
}
