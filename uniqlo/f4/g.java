package f4;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.v;
import androidx.media3.common.w;
import bp.k;
import co.a;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import d2.y;
import fo.k3;
import fo.v2;
import ij.w0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import p9.c0;
import p9.e1;
import p9.h0;
import s9.z;
import zr.b0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13508a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13509b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f13508a = i10;
        this.f13509b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List list;
        List list2;
        wm.i iVar;
        wm.i iVar2;
        int i10 = this.f13508a;
        Object obj = this.f13509b;
        switch (i10) {
            case 0:
                androidx.media3.ui.c cVar = androidx.media3.ui.c.this;
                androidx.media3.common.p pVar = cVar.f5343p0;
                if (pVar != null && pVar.H(29)) {
                    w S = cVar.f5343p0.S();
                    androidx.media3.common.p pVar2 = cVar.f5343p0;
                    int i11 = y.f11361a;
                    pVar2.J(S.a().b(1).g(1).a());
                    cVar.f5331f.f5374e[1] = cVar.getResources().getString(R.string.exo_track_selection_auto);
                    cVar.f5348s.dismiss();
                    return;
                }
                return;
            case 1:
                c0.a this$0 = (c0.a) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f27231d.u.c(y9.g.f36739a);
                return;
            case 2:
                h0 this$02 = (h0) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f27261e.y(e1.BANK);
                return;
            case 3:
                r9.f this$03 = (r9.f) obj;
                int i12 = r9.f.f29514m0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                v s10 = this$03.s();
                if (s10 != null) {
                    s10.onBackPressed();
                    return;
                }
                return;
            case 4:
                s9.c this$04 = (s9.c) obj;
                int i13 = s9.c.f30579z0;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("uniqloapp://coupons"));
                this$04.q0(intent);
                this$04.u0(false, false);
                return;
            case 5:
                z this$05 = (z) obj;
                int i14 = z.f30635z0;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.u0(false, false);
                return;
            case 6:
            default:
                k.c this$06 = (k.c) obj;
                int i15 = k.c.f6918e;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                vm.f fVar = this$06.f6919d;
                tr.a<wm.e> aVar = fVar.f33515v;
                aVar.c(vm.a.a(fVar.f33513s, aVar.F()));
                return;
            case 7:
                ((jd.k) obj).u();
                return;
            case 8:
                Snackbar snackbar = (Snackbar) obj;
                Intrinsics.checkNotNullParameter(snackbar, "$snackbar");
                snackbar.b(3);
                return;
            case 9:
                sj.g this$07 = (sj.g) obj;
                int i16 = sj.g.f30858w0;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.u0(false, false);
                return;
            case 10:
                w0 viewBinding = (w0) obj;
                int i17 = kn.c.f21486e;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                int visibility = viewBinding.G.getVisibility();
                ConstraintLayout consumptionTax = viewBinding.D;
                ConstraintLayout shippingCost = viewBinding.F;
                ConstraintLayout totalPrice = viewBinding.G;
                if (visibility == 0) {
                    Intrinsics.checkNotNullExpressionValue(totalPrice, "totalPrice");
                    s0.g(totalPrice);
                    Intrinsics.checkNotNullExpressionValue(shippingCost, "shippingCost");
                    s0.g(shippingCost);
                    Intrinsics.checkNotNullExpressionValue(consumptionTax, "consumptionTax");
                    s0.g(consumptionTax);
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(totalPrice, "totalPrice");
                s0.i(totalPrice);
                Intrinsics.checkNotNullExpressionValue(shippingCost, "shippingCost");
                s0.i(shippingCost);
                Intrinsics.checkNotNullExpressionValue(consumptionTax, "consumptionTax");
                s0.i(consumptionTax);
                return;
            case 11:
                HomeActivity this$08 = (HomeActivity) obj;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                rk.i iVar3 = this$08.f10917z;
                if (iVar3 != null) {
                    iVar3.f29764d.c();
                    hj.a.b(this$08.u(), "Update", "Click", "RestartButton", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                    hj.j.t(this$08.w(), "update_dialog", "click_button", "restart", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    return;
                }
                Intrinsics.k("flexibleUpdateViewModel");
                throw null;
            case 12:
                co.a this$09 = (co.a) obj;
                a.C0093a c0093a = co.a.f7568z0;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                this$09.s0();
                return;
            case 13:
                v2 this$010 = (v2) obj;
                v2.a aVar2 = v2.A0;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                Dialog dialog = this$010.f3505q0;
                if (dialog != null) {
                    dialog.cancel();
                    return;
                }
                return;
            case 14:
                k3 this$011 = (k3) obj;
                int i18 = k3.h;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                wm.e F = this$011.f14146e.f33515v.F();
                vm.f fVar2 = this$011.f14146e;
                wm.e a10 = vm.a.a(fVar2.f33513s, F);
                wm.i iVar4 = a10.f34814b;
                if (F == null || (iVar2 = F.f34814b) == null || (list = iVar2.f34823c) == null) {
                    list = b0.f39229a;
                }
                if (F == null || (iVar = F.f34814b) == null || (list2 = iVar.f34824d) == null) {
                    list2 = b0.f39229a;
                }
                fVar2.f33515v.c(wm.e.b(a10, wm.i.a(iVar4, null, null, list, list2, 3), 1));
                return;
        }
    }
}
