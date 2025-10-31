package go;

import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.ti;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackInStockInfoDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c extends gn.a<ti> {
    @Override // gn.a
    public final ti B0(LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ti.C;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        ti tiVar = (ti) v.Y(inflater, R.layout.dialog_back_in_stock_info, null, false, null);
        Intrinsics.checkNotNullExpressionValue(tiVar, "inflate(...)");
        return tiVar;
    }
}
