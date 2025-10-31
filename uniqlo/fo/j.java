package fo;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.b;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FindInStoreUnavailableDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class j extends androidx.fragment.app.n {
    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_check_storeinventory);
        aVar.a(R.string.text_find_in_store_unavailable_product_description01);
        androidx.appcompat.app.b create = aVar.setPositiveButton(R.string.text_ok, null).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
