package lo;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import ek.g1;
import ek.o;
import gp.h;
import gp.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mo.f0;
import mo.h0;
import mo.r;
import ms.j;
import xl.a0;
import xl.b0;
import zr.q;

/* compiled from: PLPBottomSheet.kt */
/* loaded from: classes2.dex */
public final class c extends j implements Function1<a0, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f22712a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f22713b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f0 f0Var, o oVar) {
        super(1);
        this.f22712a = f0Var;
        this.f22713b = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(a0 a0Var) {
        CmsContentVariantType cmsContentVariantType;
        i rVar;
        a0 item = a0Var;
        Intrinsics.checkNotNullParameter(item, "item");
        List<b0> list = item.f35804a;
        g1 g1Var = (g1) this.f22713b;
        f0 f0Var = this.f22712a;
        gp.e<h> eVar = f0Var.f23376i;
        eVar.F();
        if (list != null) {
            List<b0> list2 = list;
            ArrayList arrayList = new ArrayList(q.i(list2));
            for (b0 b0Var : list2) {
                if (g1Var != null) {
                    cmsContentVariantType = g1Var.f13072d;
                } else {
                    cmsContentVariantType = null;
                }
                if (cmsContentVariantType == CmsContentVariantType.SETUP) {
                    if (list.size() == 1) {
                        rVar = new r(b0Var, f0Var.f23372d, f0Var.f23373e, f0Var.f23375g, true);
                    } else {
                        rVar = new h0(b0Var, f0Var.f23372d, f0Var.f23373e, f0Var.f23375g);
                    }
                } else {
                    rVar = new r(b0Var, f0Var.f23372d, f0Var.f23373e, f0Var.f23375g, false);
                }
                arrayList.add(rVar);
            }
            eVar.E(arrayList);
        }
        return Unit.f21786a;
    }
}
