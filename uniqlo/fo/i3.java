package fo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.b;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInventoryPurchaseRestrictionDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class i3 extends androidx.fragment.app.n implements ie0 {

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f14102v0;

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14102v0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_store_inventory_purchase_restriction_title);
        Context g0 = g0();
        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
        aVar.f2134a.f2115f = ag.x.h(g0.getString(R.string.text_store_inventory_purchase_restriction_instruction_01), "\n", g0.getString(R.string.text_store_inventory_purchase_restriction_instruction_02));
        androidx.appcompat.app.b create = aVar.setPositiveButton(R.string.text_ok, null).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
