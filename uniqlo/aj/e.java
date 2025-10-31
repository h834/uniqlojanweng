package aj;

import ag.x;
import an.b1;
import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import co.a;
import com.fastretailing.uqpay.screens.onboarding.OnboardingActivity;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.widget.cmsER.LinkERWidget;
import ek.n0;
import gk.a0;
import gk.b0;
import ij.g3;
import ij.og;
import ij.sg;
import ij.w2;
import kotlin.jvm.internal.Intrinsics;
import lj.i0;
import lj.s0;
import qo.d0;
import qo.e0;
import qo.v0;
import zl.m1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1025a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1026b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1027c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f1025a = i10;
        this.f1026b = obj;
        this.f1027c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j10;
        HomeActivity homeActivity;
        Fragment fragment;
        wi.a a10;
        int i10 = this.f1025a;
        boolean z10 = true;
        Object obj = this.f1027c;
        Object obj2 = this.f1026b;
        switch (i10) {
            case 0:
                x.k(obj2);
                h this$0 = (h) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.f1032b.G) {
                    this$0.j();
                    return;
                }
                return;
            case 1:
                View this_onClickConfirmVibration = (View) obj2;
                Intrinsics.checkNotNullParameter(this_onClickConfirmVibration, "$this_onClickConfirmVibration");
                s0.a(this_onClickConfirmVibration);
                ((View.OnClickListener) obj).onClick(this_onClickConfirmVibration);
                return;
            case 2:
                co.a this$02 = (co.a) obj;
                a.C0093a c0093a = co.a.f7568z0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                if (Intrinsics.a((String) obj2, "MEMBERSHIP")) {
                    v s10 = this$02.s();
                    if (s10 instanceof HomeActivity) {
                        homeActivity = (HomeActivity) s10;
                    } else {
                        homeActivity = null;
                    }
                    if (homeActivity != null) {
                        homeActivity.C(b1.f1312c);
                        fn.a aVar = this$02.f7571x0;
                        if (aVar != null) {
                            wi.a a11 = aVar.a();
                            if (a11 != null) {
                                fragment = a11.f();
                            } else {
                                fragment = null;
                            }
                            if (!(fragment instanceof vn.b) && (a10 = aVar.a()) != null) {
                                a10.n(new vn.b(), a10.f34271d);
                            }
                        } else {
                            Intrinsics.k("navigator");
                            throw null;
                        }
                    }
                } else {
                    int i11 = OnboardingActivity.f8285c;
                    Context context = this$02.g0();
                    Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent(context, (Class<?>) OnboardingActivity.class);
                    intent.putExtra("isLandingPage", true);
                    this$02.q0(intent);
                }
                this$02.s0();
                tl.j jVar = this$02.f7572y0;
                if (jVar != null) {
                    hj.j jVar2 = jVar.f31744t;
                    String str = jVar.S;
                    if (str != null) {
                        Long g4 = kotlin.text.m.g(str);
                        if (g4 != null) {
                            j10 = g4.longValue();
                        } else {
                            j10 = 0;
                        }
                        hj.j.t(jVar2, "personal_check_out", "uniqlo_pay_registration", "in_pco_modal_dialog", null, null, null, Long.valueOf(j10), null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
                        return;
                    }
                    Intrinsics.k("storeId");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 3:
                e0 this$03 = (e0) obj2;
                w2 viewBinding = (w2) obj;
                int i12 = e0.h;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                if (!this$03.f28655g) {
                    this$03.f28655g = true;
                    ImageView checkTick = viewBinding.F;
                    Intrinsics.checkNotNullExpressionValue(checkTick, "checkTick");
                    if (checkTick.getVisibility() != 0) {
                        z10 = false;
                    }
                    ImageView checkTick2 = viewBinding.F;
                    if (z10) {
                        Intrinsics.checkNotNullExpressionValue(checkTick2, "checkTick");
                        int width = checkTick2.getWidth() / 2;
                        int height = checkTick2.getHeight() / 2;
                        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(checkTick2, width, height, (float) Math.hypot(width, height), 0.0f);
                        createCircularReveal.addListener(new d0(checkTick2));
                        createCircularReveal.start();
                    } else {
                        Intrinsics.checkNotNullExpressionValue(checkTick2, "checkTick");
                        int width2 = checkTick2.getWidth() / 2;
                        int height2 = checkTick2.getHeight() / 2;
                        Animator createCircularReveal2 = ViewAnimationUtils.createCircularReveal(checkTick2, width2, height2, 0.0f, (float) Math.hypot(width2, height2));
                        s0.i(checkTick2);
                        createCircularReveal2.start();
                    }
                    this$03.f28654f.E(this$03.f28652d);
                    this$03.f28655g = false;
                    return;
                }
                return;
            case 4:
                g3 viewBinding2 = (g3) obj2;
                v0 this$04 = (v0) obj;
                int i13 = v0.f28767g;
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                h1.n nVar = viewBinding2.E;
                if (nVar != null) {
                    nVar.s(!this$04.f28769e.f15069b);
                }
                this$04.f28770f.H(this$04.f28768d);
                return;
            case 5:
                og viewBinding3 = (og) obj2;
                zo.r this$05 = (zo.r) obj;
                int i14 = zo.r.f39206f;
                Intrinsics.checkNotNullParameter(viewBinding3, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                viewBinding3.C.toggle();
                pm.s sVar = this$05.f39207d;
                sVar.getClass();
                a0 item = this$05.f39208e;
                Intrinsics.checkNotNullParameter(item, "item");
                i0.b(item, sVar.f27719v);
                sVar.A.c(pm.r.PARKING_LOT);
                sVar.y();
                sVar.x();
                return;
            case 6:
                sg viewBinding4 = (sg) obj2;
                zo.v this$06 = (zo.v) obj;
                int i15 = zo.v.f39217f;
                Intrinsics.checkNotNullParameter(viewBinding4, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                viewBinding4.C.toggle();
                pm.s sVar2 = this$06.f39218d;
                sVar2.getClass();
                b0 item2 = this$06.f39219e;
                Intrinsics.checkNotNullParameter(item2, "item");
                sVar2.f27721x.s(item2);
                sVar2.A.c(pm.r.STORE_SIZE);
                sVar2.y();
                sVar2.x();
                return;
            default:
                m1 productListViewModel = (m1) obj2;
                int i16 = LinkERWidget.f11161z;
                Intrinsics.checkNotNullParameter(productListViewModel, "$productListViewModel");
                productListViewModel.N(((n0) obj).f13141i);
                return;
        }
    }
}
