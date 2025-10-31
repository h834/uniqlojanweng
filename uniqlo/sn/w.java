package sn;

import androidx.fragment.app.Fragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class w extends e5.b {

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final List<Fragment> f31298l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w(@NotNull List<? extends Fragment> fragments, @NotNull Fragment fragment) {
        super(fragment.t(), fragment.W);
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f31298l = fragments;
    }

    @Override // e5.b
    @NotNull
    public final Fragment E(int i10) {
        return this.f31298l.get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return this.f31298l.size();
    }
}
