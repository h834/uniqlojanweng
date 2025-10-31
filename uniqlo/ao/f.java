package ao;

import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaEnhancementERWidget;
import ek.t;
import ij.a3;
import ij.ch;
import ij.ne;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import qo.h0;
import um.z;
import zl.m1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6106a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6107b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6108c;

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f6106a = i10;
        this.f6107b = obj;
        this.f6108c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f6106a;
        Object obj = this.f6108c;
        Object obj2 = this.f6107b;
        switch (i10) {
            case 0:
                ql.i viewModel = (ql.i) obj2;
                g this$0 = (g) obj;
                Intrinsics.checkNotNullParameter(viewModel, "$viewModel");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String webLink = this$0.f6111e.f6119g;
                viewModel.getClass();
                Intrinsics.checkNotNullParameter(webLink, "webLink");
                hj.j.t(viewModel.f28544q, "message_box", "click_message", "", null, null, null, null, null, null, null, null, null, null, null, null, null, ll.c.ORDER_STATUS.getDeliveryIdType(), null, null, 917496);
                viewModel.f28548v.c(webLink);
                return;
            case 1:
                a3 viewBinding = (a3) obj2;
                h0 this$02 = (h0) obj;
                int i11 = h0.f28680g;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                viewBinding.C.toggle();
                this$02.f28681d.F(this$02.f28682e);
                return;
            case 2:
                ne binding = (ne) obj2;
                yo.g this$03 = (yo.g) obj;
                int i12 = yo.g.h;
                Intrinsics.checkNotNullParameter(binding, "$binding");
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                ExpandableLayout expandableLayout = binding.D;
                if (this$03.f37639g) {
                    expandableLayout.b(false);
                } else {
                    expandableLayout.post(new yo.f(expandableLayout, 0));
                }
                binding.n0(Boolean.valueOf(!this$03.f37639g));
                this$03.f37639g = !this$03.f37639g;
                return;
            case 3:
                ap.f this$04 = (ap.f) obj2;
                ch viewBinding2 = (ch) obj;
                int i13 = ap.f.f6161e;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                z zVar = this$04.f6162d;
                boolean z10 = !viewBinding2.C.isChecked();
                hj.j.t(zVar.f32756s, "store_inventory", "click_inventory_filter", "store_selector", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                zVar.J.s(z10);
                zVar.A(false);
                AppCompatCheckBox appCompatCheckBox = viewBinding2.C;
                viewBinding2.n0(Boolean.valueOf(!appCompatCheckBox.isChecked()));
                vt.a.f33658a.a("StoreSelectionFilterCell : " + appCompatCheckBox.isChecked(), new Object[0]);
                return;
            default:
                m1 productListViewModel = (m1) obj2;
                t destination = (t) obj;
                int i14 = MediaEnhancementERWidget.f11170z;
                Intrinsics.checkNotNullParameter(productListViewModel, "$productListViewModel");
                Intrinsics.checkNotNullParameter(destination, "$destination");
                productListViewModel.N(destination);
                return;
        }
    }
}
