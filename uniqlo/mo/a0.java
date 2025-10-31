package mo;

import com.google.android.material.tabs.TabLayout;
import ek.o1;
import ek.p1;
import ij.ws;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PLPGenderTab.kt */
/* loaded from: classes2.dex */
public final class a0 extends ms.j implements Function1<TabLayout.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f23351a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ws f23352b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ws wsVar, b0 b0Var) {
        super(1);
        this.f23351a = b0Var;
        this.f23352b = wsVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(TabLayout.g gVar) {
        ek.o oVar;
        TabLayout.g it = gVar;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = it.f9524e;
        b0 b0Var = this.f23351a;
        Integer num = b0Var.f23356d.f13179c;
        p1 p1Var = b0Var.f23356d;
        if (num == null || i10 != num.intValue()) {
            List<ek.o> list = p1Var.f13178b;
            if (list != null) {
                oVar = list.get(it.f9524e);
            } else {
                oVar = null;
            }
            Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.TabChildrenLayoutData");
            b0Var.f23357e.N(((o1) oVar).f13172i);
        }
        Integer num2 = p1Var.f13179c;
        if (num2 != null) {
            TabLayout.g g4 = this.f23352b.C.g(num2.intValue());
            if (g4 != null) {
                g4.a();
            }
        }
        return Unit.f21786a;
    }
}
