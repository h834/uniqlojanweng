package s9;

import am.e;
import an.o1;
import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import fo.g2;
import fo.t0;
import fo.t2;
import fo.v2;
import ij.ct;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import qo.x0;
import wl.i1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30577a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30578b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f30577a = i10;
        this.f30578b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d2, code lost:
    
        if (r1 == true) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        Object[] objArr;
        int i10 = this.f30577a;
        boolean z10 = true;
        g2 g2Var = null;
        g2 g2Var2 = null;
        String str4 = null;
        g2 g2Var3 = null;
        Object obj = this.f30578b;
        switch (i10) {
            case 0:
                c this$0 = (c) obj;
                int i11 = c.f30579z0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.u0(false, false);
                return;
            case 1:
                sj.g this$02 = (sj.g) obj;
                int i12 = sj.g.f30858w0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                sj.f fVar = this$02.f30859v0;
                if (fVar != null) {
                    dr.p l10 = fVar.f30851s.b().o(fVar.u).k(fVar.f30852t).l();
                    cr.f fVar2 = new cr.f(new o7.b(fVar, 6));
                    l10.b(fVar2);
                    Intrinsics.checkNotNullExpressionValue(fVar2, "subscribe(...)");
                    or.a.a(fVar2, fVar.f29715i);
                    return;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 2:
                t0 this$03 = (t0) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Fragment fragment = this$03.D;
                if (fragment instanceof g2) {
                    g2Var3 = (g2) fragment;
                }
                if (g2Var3 != null) {
                    g2Var3.t0();
                    return;
                }
                return;
            case 3:
                v2 this$04 = (v2) obj;
                v2.a aVar = v2.A0;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Bundle bundle = this$04.f3302i;
                if (bundle != null) {
                    str = bundle.getString("campaignUrl");
                } else {
                    str = null;
                }
                if (str != null) {
                    if (str.length() > 0) {
                        objArr = true;
                        break;
                    } else {
                        objArr = false;
                        break;
                    }
                }
                z10 = false;
                if (z10) {
                    Dialog dialog = this$04.f3505q0;
                    if (dialog != null) {
                        dialog.cancel();
                    }
                    hj.j jVar = this$04.f14374v0;
                    if (jVar != null) {
                        Bundle bundle2 = this$04.f3302i;
                        if (bundle2 != null) {
                            str2 = bundle2.getString("campaignName");
                        } else {
                            str2 = null;
                        }
                        hj.j.t(jVar, "store_infomation_promotion_banner", "click_banner", str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                        Bundle bundle3 = this$04.f3302i;
                        if (bundle3 != null) {
                            str3 = bundle3.getString("campaignUrl");
                        } else {
                            str3 = null;
                        }
                        Uri parse = Uri.parse(str3);
                        if (Intrinsics.a(parse.getScheme(), "uniqloapp")) {
                            fn.a aVar2 = this$04.f14375w0;
                            if (aVar2 != null) {
                                androidx.fragment.app.v f02 = this$04.f0();
                                Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                                an.a0 a0Var = this$04.f14376x0;
                                if (a0Var != null) {
                                    k7.b bVar = this$04.f14377y0;
                                    if (bVar != null) {
                                        new an.m(new t2(aVar2, f02, a0Var, bVar)).a(parse);
                                        return;
                                    } else {
                                        Intrinsics.k("endPoint");
                                        throw null;
                                    }
                                }
                                Intrinsics.k("featureFlagsConfiguration");
                                throw null;
                            }
                            Intrinsics.k("navigator");
                            throw null;
                        }
                        fn.a aVar3 = this$04.f14375w0;
                        if (aVar3 != null) {
                            Bundle bundle4 = this$04.f3302i;
                            if (bundle4 != null) {
                                str4 = bundle4.getString("campaignUrl");
                            }
                            Uri parse2 = Uri.parse(str4);
                            Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
                            aVar3.U(parse2, "");
                            return;
                        }
                        Intrinsics.k("navigator");
                        throw null;
                    }
                    Intrinsics.k("firebaseAnalyticsManager");
                    throw null;
                }
                return;
            case 4:
                go.a this$05 = (go.a) obj;
                int i13 = go.a.A0;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                i1 i1Var = this$05.f14939z0;
                if (i1Var != null) {
                    i1Var.A3.c(o1.f1589a);
                    this$05.s0();
                    return;
                }
                Intrinsics.k("productViewModel");
                throw null;
            case 5:
                ct viewBinding = (ct) obj;
                int i14 = mo.x.f23457k;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                ViewPager2 viewPager2 = viewBinding.I;
                viewPager2.c(viewPager2.getCurrentItem() + 1, true);
                return;
            case 6:
                x0 this$06 = (x0) obj;
                int i15 = x0.f28780l;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.f28781i.G(e.c.STORE_AND_ONLINE);
                return;
            case 7:
                wo.c this$07 = (wo.c) obj;
                int i16 = wo.c.f34847f;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.f34849e.f27646q.s(this$07.f34848d);
                return;
            case 8:
                zo.u this$08 = (zo.u) obj;
                int i17 = zo.u.h;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                if (this$08.f39213d.f27700t.f15069b) {
                    ExpandableLayout expandableLayout = this$08.z().H;
                    if (expandableLayout.a()) {
                        expandableLayout.b(false);
                        this$08.y(false);
                    } else {
                        this$08.y(true);
                        expandableLayout.post(new yo.e(expandableLayout, 2));
                    }
                    pm.s sVar = this$08.f39214e;
                    sVar.E.s(false);
                    sVar.C.c(o1.f1589a);
                    return;
                }
                return;
            case 9:
                bp.m this$09 = (bp.m) obj;
                int i18 = bp.m.f6924v0;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                Fragment fragment2 = this$09.D;
                if (fragment2 instanceof g2) {
                    g2Var2 = (g2) fragment2;
                }
                if (g2Var2 != null) {
                    g2Var2.t0();
                    return;
                }
                return;
            default:
                dp.b this$010 = (dp.b) obj;
                LinkedHashMap linkedHashMap = dp.b.O0;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                Fragment fragment3 = this$010.D;
                if (fragment3 instanceof g2) {
                    g2Var = (g2) fragment3;
                }
                if (g2Var != null) {
                    g2Var.t0();
                    return;
                }
                return;
        }
    }
}
