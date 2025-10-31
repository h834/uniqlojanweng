package no;

import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import ij.gw;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ProductListAdapter.kt */
/* loaded from: classes2.dex */
public final class g extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f24610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gw f24611b;

    public g(h hVar, gw gwVar) {
        this.f24610a = hVar;
        this.f24611b = gwVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        m1 m1Var = this.f24610a.f24613x;
        RecyclerView.n layoutManager = this.f24611b.F.getLayoutManager();
        if (layoutManager != null) {
            parcelable = layoutManager.q0();
        } else {
            parcelable = null;
        }
        m1Var.F0 = parcelable;
    }
}
