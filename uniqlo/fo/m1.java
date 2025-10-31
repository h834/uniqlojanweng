package fo;

import androidx.viewpager.widget.ViewPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductHelper.kt */
/* loaded from: classes2.dex */
public final class m1 extends ms.j implements Function1<xl.e0, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wl.i1 f14157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager f14158b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(wl.i1 i1Var, ViewPager viewPager) {
        super(1);
        this.f14157a = i1Var;
        this.f14158b = viewPager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(xl.e0 e0Var) {
        v1 v1Var;
        xl.e0 it = e0Var;
        Intrinsics.checkNotNullParameter(it, "it");
        wl.i1 i1Var = this.f14157a;
        i1Var.J3 = false;
        i1Var.I(it, false);
        i1Var.S1();
        ViewPager viewPager = this.f14158b;
        viewPager.setCurrentItem(1);
        c5.a adapter = viewPager.getAdapter();
        if (adapter instanceof v1) {
            v1Var = (v1) adapter;
        } else {
            v1Var = null;
        }
        if (v1Var != null) {
            v1Var.f14373n = true;
        }
        return Unit.f21786a;
    }
}
