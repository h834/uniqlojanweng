package f4;

import ag.x;
import am.e;
import an.o1;
import android.os.Build;
import android.view.View;
import androidx.media3.ui.c;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.snackbar.Snackbar;
import fo.v;
import ij.ct;
import in.l;
import kotlin.jvm.internal.Intrinsics;
import qo.x0;
import wl.i1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13503b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f13502a = i10;
        this.f13503b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f13502a;
        int i11 = 1;
        boolean z10 = true;
        Object obj = this.f13503b;
        switch (i10) {
            case 0:
                androidx.media3.ui.c.a((androidx.media3.ui.c) obj);
                return;
            case 1:
                c.f fVar = (c.f) obj;
                int i12 = c.f.f5369y;
                int c10 = fVar.c();
                androidx.media3.ui.c cVar = androidx.media3.ui.c.this;
                View view2 = cVar.H;
                if (c10 == 0) {
                    view2.getClass();
                    cVar.f(cVar.f5334i, view2);
                    return;
                } else if (c10 == 1) {
                    view2.getClass();
                    cVar.f(cVar.f5344q, view2);
                    return;
                } else {
                    cVar.f5348s.dismiss();
                    return;
                }
            case 2:
                p9.c this$0 = (p9.c) obj;
                int i13 = p9.c.f27218k0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f0().onBackPressed();
                return;
            case 3:
                r9.s this$02 = (r9.s) obj;
                int i14 = r9.s.f29554k0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f0().onBackPressed();
                return;
            case 4:
                s9.c this$03 = (s9.c) obj;
                int i15 = s9.c.f30579z0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.u0(false, false);
                return;
            case 5:
                com.google.android.material.datepicker.r rVar = (com.google.android.material.datepicker.r) obj;
                rVar.V0.setEnabled(rVar.A0().M());
                rVar.T0.toggle();
                if (rVar.I0 == 1) {
                    i11 = 0;
                }
                rVar.I0 = i11;
                rVar.F0(rVar.T0);
                rVar.E0();
                return;
            case 6:
                in.l this$04 = (in.l) obj;
                l.a aVar = in.l.f17127l0;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                uj.i u02 = this$04.u0();
                vt.a.f33658a.a(x.f("openNotificationSetting : ", Build.VERSION.SDK_INT), new Object[0]);
                u02.f32651t.c(o1.f1589a);
                return;
            case 7:
                Snackbar snackbar = (Snackbar) obj;
                Intrinsics.checkNotNullParameter(snackbar, "$snackbar");
                snackbar.b(3);
                return;
            case 8:
                co.c this$05 = (co.c) obj;
                int i16 = co.c.f7577x0;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.u0(false, false);
                return;
            case 9:
                v this$06 = (v) obj;
                int i17 = v.f14357i;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                gp.b bVar = this$06.f14361g;
                Intrinsics.c(bVar);
                bVar.s();
                h1.n nVar = this$06.h;
                gp.b bVar2 = this$06.f14361g;
                Intrinsics.c(bVar2);
                lj.g.c(nVar, bVar2.f14952b);
                Intrinsics.checkNotNullParameter(nVar, "<this>");
                if (nVar.f15069b) {
                    i1 i1Var = this$06.f14359e;
                    i1Var.getClass();
                    String accordionEvent = this$06.f14360f;
                    Intrinsics.checkNotNullParameter(accordionEvent, "accordionEvent");
                    int hashCode = accordionEvent.hashCode();
                    h1.o<String> oVar = i1Var.R1;
                    if (hashCode != -49975104) {
                        if (hashCode != 1682129470) {
                            if (hashCode == 1913178768 && accordionEvent.equals("accordion_overview")) {
                                hj.j jVar = i1Var.I;
                                String str = oVar.f15070b;
                                hj.j.t(jVar, "product_detail", "click_overview", str, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                                return;
                            }
                            return;
                        }
                        if (accordionEvent.equals("accordion_material")) {
                            hj.j jVar2 = i1Var.I;
                            String str2 = oVar.f15070b;
                            hj.j.t(jVar2, "product_detail", "click_detail", str2, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                            return;
                        }
                        return;
                    }
                    if (accordionEvent.equals("accordion_limited_offer")) {
                        hj.j jVar3 = i1Var.I;
                        String str3 = oVar.f15070b;
                        hj.j.t(jVar3, "product_detail", "click_relimited", str3, null, null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                go.a this$07 = (go.a) obj;
                int i18 = go.a.A0;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.s0();
                return;
            case 11:
                mo.a this$08 = (mo.a) obj;
                int i19 = mo.a.f23347g;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                gp.b bVar3 = this$08.f23349e;
                if (bVar3 != null) {
                    bVar3.s();
                }
                h1.n nVar2 = this$08.f23350f;
                gp.b bVar4 = this$08.f23349e;
                if (bVar4 == null || !bVar4.f14952b) {
                    z10 = false;
                }
                lj.g.c(nVar2, z10);
                return;
            case 12:
                ct viewBinding = (ct) obj;
                int i20 = mo.x.f23457k;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                ViewPager2 viewPager2 = viewBinding.I;
                viewPager2.c(viewPager2.getCurrentItem() - 1, true);
                return;
            case 13:
                com.uniqlo.ja.catalogue.view.mobile.productsearch.a this$09 = (com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj;
                int i21 = com.uniqlo.ja.catalogue.view.mobile.productsearch.a.D0;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                this$09.z0();
                return;
            case 14:
                x0 this$010 = (x0) obj;
                int i22 = x0.f28780l;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                this$010.f28781i.G(e.c.ONLINE_ONLY);
                return;
            case 15:
                wo.d this$011 = (wo.d) obj;
                int i23 = wo.d.f34850f;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                this$011.f34852e.f27645p.s(this$011.f34851d);
                return;
            default:
                cp.b this$012 = (cp.b) obj;
                int i24 = cp.b.h;
                Intrinsics.checkNotNullParameter(this$012, "this$0");
                gp.b bVar5 = this$012.f11190f;
                if (bVar5 != null) {
                    bVar5.s();
                    this$012.y();
                    this$012.z();
                    gp.b bVar6 = this$012.f11190f;
                    if (bVar6 != null) {
                        if (bVar6.f14952b) {
                            vm.d dVar = this$012.f11188d;
                            dVar.getClass();
                            wm.f filterType = this$012.f11189e;
                            Intrinsics.checkNotNullParameter(filterType, "filterType");
                            dVar.f33508d.c(filterType);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("expandableGroup");
                    throw null;
                }
                Intrinsics.k("expandableGroup");
                throw null;
        }
    }
}
