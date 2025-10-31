package sn;

import android.view.View;
import com.uniqlo.ja.catalogue.view.widget.cmsER.LinkERWidget;
import com.uniqlo.sg.catalogue.R;
import ek.n0;
import gk.y;
import ij.qg;
import ij.wp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import rk.u0;
import sn.q;
import zl.m1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31266a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31267b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31268c;

    public /* synthetic */ p(int i10, Object obj, Object obj2) {
        this.f31266a = i10;
        this.f31267b = obj;
        this.f31268c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f31266a;
        Object obj = this.f31268c;
        Object obj2 = this.f31267b;
        switch (i10) {
            case 0:
                q this$0 = (q) obj2;
                wp viewBinding = (wp) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                u0 u0Var = this$0.f31272g;
                if (u0Var.f29834d0) {
                    u0Var.f29834d0 = false;
                    Function0<Unit> function0 = this$0.f31275k;
                    if (function0 == null) {
                        q.b bVar = this$0.f31278n;
                        if (bVar != null) {
                            bVar.cancel();
                        }
                    } else {
                        function0.invoke();
                    }
                    wp wpVar = this$0.f31279o;
                    if (wpVar != null) {
                        wpVar.D.setProgress(100);
                        viewBinding.E.setImageResource(R.drawable.ic_play);
                        return;
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
                u0Var.f29834d0 = true;
                Function0<Unit> function02 = this$0.f31276l;
                if (function02 == null) {
                    this$0.A();
                } else {
                    function02.invoke();
                }
                viewBinding.E.setImageResource(R.drawable.ic_pause);
                return;
            case 1:
                ql.i viewModel = (ql.i) obj2;
                ao.g this$02 = (ao.g) obj;
                int i11 = ao.g.f6109f;
                Intrinsics.checkNotNullParameter(viewModel, "$viewModel");
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                String str = this$02.f6111e.f6124m;
                hj.j.t(viewModel.f28544q, "message_box", "click_button", "return_order_button", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                if (str != null) {
                    viewModel.f28550x.c(str);
                    return;
                }
                return;
            case 2:
                qg viewBinding2 = (qg) obj2;
                zo.s this$03 = (zo.s) obj;
                int i12 = zo.s.f39209f;
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                viewBinding2.G.toggle();
                pm.s sVar = this$03.f39210d;
                sVar.getClass();
                y item = this$03.f39211e;
                Intrinsics.checkNotNullParameter(item, "item");
                sVar.f27720w.s(item);
                sVar.A.c(pm.r.PREFECTURE);
                sVar.y();
                sVar.x();
                return;
            default:
                m1 productListViewModel = (m1) obj2;
                int i13 = LinkERWidget.f11161z;
                Intrinsics.checkNotNullParameter(productListViewModel, "$productListViewModel");
                productListViewModel.N(((n0) obj).f13141i);
                return;
        }
    }
}
