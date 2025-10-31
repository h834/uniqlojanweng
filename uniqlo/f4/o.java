package f4;

import an.o1;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.b0;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import com.uniqlo.sg.catalogue.R;
import em.e;
import em.g;
import fo.g2;
import fo.t0;
import ko.p0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import nn.a;
import p9.h0;
import po.g;
import qo.x0;
import s9.z;
import wl.i1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13526a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13527b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f13526a = i10;
        this.f13527b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        em.i iVar;
        boolean z10;
        String str;
        String str2;
        boolean z11;
        boolean z12;
        int i10 = this.f13526a;
        int i11 = 1;
        boolean z13 = false;
        g2 g2Var = null;
        Object obj = this.f13527b;
        switch (i10) {
            case 0:
                q.a((q) obj, view);
                return;
            case 1:
                e9.a this$0 = (e9.a) obj;
                int i12 = e9.a.f12623v0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.s0();
                b0.a(new Bundle(0), this$0, "negative_listener");
                return;
            case 2:
                h0 this$02 = (h0) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                n9.a aVar = this$02.f27260d;
                if (aVar != null) {
                    this$02.f27261e.B(aVar);
                    return;
                }
                return;
            case 3:
                z this$03 = (z) obj;
                int i13 = z.f30635z0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.u0(false, false);
                return;
            case 4:
                Snackbar snackbar = (Snackbar) obj;
                Intrinsics.checkNotNullParameter(snackbar, "$snackbar");
                snackbar.b(3);
                return;
            case 5:
                jd.s sVar = (jd.s) obj;
                EditText editText = sVar.f17985f;
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    EditText editText2 = sVar.f17985f;
                    if (editText2 == null || !(editText2.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        i11 = 0;
                    }
                    if (i11 != 0) {
                        sVar.f17985f.setTransformationMethod(null);
                    } else {
                        sVar.f17985f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        sVar.f17985f.setSelection(selectionEnd);
                    }
                    sVar.q();
                    return;
                }
                return;
            case 6:
                nn.a this$04 = (nn.a) obj;
                a.C0330a c0330a = nn.a.E0;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                b.a aVar2 = new b.a(this$04.g0(), R.style.CustomDialog);
                aVar2.b(R.string.text_make_coupon_redeemed);
                aVar2.a(R.string.text_redeem_confirmation);
                aVar2.setPositiveButton(R.string.text_ok, new o9.e(this$04, 2)).setNegativeButton(R.string.text_cancel, new jn.c(i11)).create().show();
                return;
            case 7:
                DeepLinkActivity this$05 = (DeepLinkActivity) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                rk.i iVar2 = this$05.f10869q;
                if (iVar2 != null) {
                    iVar2.f29764d.c();
                    hj.a.b(this$05.t(), "Update", "Click", "RestartButton", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                    hj.j.t(this$05.u(), "update_dialog", "click_button", "restart", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    return;
                }
                Intrinsics.k("flexibleUpdateViewModel");
                throw null;
            case 8:
                wn.a this$06 = (wn.a) obj;
                ts.h<Object>[] hVarArr = wn.a.f34825r0;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.y0();
                this$06.w0().d(this$06.v0());
                return;
            case 9:
                ql.i viewModel = (ql.i) obj;
                int i14 = ao.g.f6109f;
                Intrinsics.checkNotNullParameter(viewModel, "$viewModel");
                hj.j.t(viewModel.f28544q, "message_box", "click_button", "open_membership_button", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                viewModel.f28552z.c("uniqloapp://membership");
                return;
            case 10:
                t0 this$07 = (t0) obj;
                int i15 = t0.f14230b1;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.H0().j();
                i1 i1Var = this$07.A0;
                if (i1Var != null) {
                    i1Var.B.L1();
                    return;
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            case 11:
                p0 this$08 = (p0) obj;
                p0.a aVar3 = p0.f21704w0;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                Fragment fragment = this$08.D;
                if (fragment instanceof g2) {
                    g2Var = (g2) fragment;
                }
                if (g2Var != null) {
                    g2Var.t0();
                    return;
                }
                return;
            case 12:
                g.b this$09 = (g.b) obj;
                int i16 = g.b.h;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                if (kotlin.text.n.j(this$09.f27775d.h(), "feature", false)) {
                    iVar = em.i.FEATURE;
                } else {
                    iVar = em.i.NEWCATEGORY;
                }
                em.i iVar3 = iVar;
                com.fastretailing.data.product.entity.local.d dVar = this$09.f27775d;
                String h = dVar.h();
                if (h != null && h.equals("feature")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                String title = "";
                dm.q qVar = this$09.f27778g;
                if (!z10) {
                    String h10 = dVar.h();
                    if (h10 != null && h10.equals("custom")) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        String h11 = dVar.h();
                        if (h11 != null && h11.equals("keyword")) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            tr.b<String> bVar = qVar.A;
                            String g4 = dVar.g();
                            if (g4 == null) {
                                g4 = "";
                            }
                            bVar.c(g4);
                            im.e eVar = im.e.Keyword;
                            String g10 = dVar.g();
                            if (g10 != null) {
                                title = g10;
                            }
                            this$09.f27776e.Z(eVar, title, false);
                            lj.a.a(this$09.f27777f);
                            return;
                        }
                        String h12 = dVar.h();
                        if (h12 != null && h12.equals("l3")) {
                            z13 = true;
                        }
                        if (z13) {
                            qVar.B(new e.a(dVar.f(), dVar.e(), dVar.b(), dVar.a(), dVar.d(), dVar.c(), zr.b0.f39229a, null, null), true);
                            return;
                        }
                        return;
                    }
                }
                String g11 = dVar.g();
                if (g11 == null) {
                    str = "";
                } else {
                    str = g11;
                }
                String i17 = dVar.i();
                if (i17 == null) {
                    str2 = "";
                } else {
                    str2 = i17;
                }
                qVar.F(new em.g(iVar3, str, str2, 0L, (g.a) null, (g.a) null, (g.a) null, 0, 497));
                String url = dVar.i();
                if (url != null) {
                    String g12 = dVar.g();
                    if (g12 != null) {
                        title = g12;
                    }
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(title, "title");
                    qVar.f12081y.c(new Pair<>(url, title));
                    return;
                }
                return;
            case 13:
                x0 this$010 = (x0) obj;
                int i18 = x0.f28780l;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                this$010.f28781i.f12113i0.c(o1.f1589a);
                return;
            default:
                wo.a this$011 = (wo.a) obj;
                int i19 = wo.a.f34839g;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                this$011.f34842f.f27644i.s(this$011.f34841e);
                return;
        }
    }
}
