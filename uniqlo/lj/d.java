package lj;

import com.google.android.material.tabs.TabLayout;
import ij.rm;
import kl.g;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.b;

/* compiled from: BindingAdapters.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function1<TabLayout.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.d f22508a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(mj.j jVar) {
        super(1);
        this.f22508a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(TabLayout.g gVar) {
        boolean z10;
        String str;
        TabLayout.g it = gVar;
        Intrinsics.checkNotNullParameter(it, "it");
        kl.g gVar2 = ((rm) ((mj.j) this.f22508a).f23237a).I;
        if (gVar2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && it != null) {
            int i10 = it.f9524e;
            gVar2.getClass();
            ll.e.Companion.getClass();
            ll.e eVar = ll.e.FOR_YOU;
            if (i10 != eVar.getPosition()) {
                eVar = ll.e.WHATS_NEW;
                if (i10 != eVar.getPosition()) {
                    eVar = ll.e.ORDER_STATUS;
                }
            }
            hj.a.b(gVar2.f21447r, "MessageBox", "Click", eVar.getLabel(), 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            int i11 = g.a.f21453a[eVar.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        str = "order_status";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = "tab_for_you";
                }
            } else {
                str = "tab_whats_new";
            }
            hj.j.t(gVar2.f21448s, "message_box", "click_tab", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
        return Unit.f21786a;
    }
}
