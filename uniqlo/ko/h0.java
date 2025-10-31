package ko;

import com.google.android.material.tabs.TabLayout;
import ko.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RankingListTabFragment.kt */
/* loaded from: classes2.dex */
public final class h0 extends ms.j implements Function1<TabLayout.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f21582a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(f0 f0Var) {
        super(1);
        this.f21582a = f0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(TabLayout.g gVar) {
        TabLayout.g it = gVar;
        Intrinsics.checkNotNullParameter(it, "it");
        f0.a aVar = f0.E0;
        this.f21582a.z0().C.setExpanded(true);
        return Unit.f21786a;
    }
}
