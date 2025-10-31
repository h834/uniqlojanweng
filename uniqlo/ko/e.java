package ko;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import ij.jt;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListBottomSheet.kt */
@Metadata
/* loaded from: classes2.dex */
public final class e extends com.google.android.material.bottomsheet.c implements ie0 {
    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = jt.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        String str = null;
        jt jtVar = (jt) h1.v.Y(inflater, R.layout.product_bottom_sheet, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(jtVar, "inflate(...)");
        ImageView image = jtVar.C;
        Intrinsics.checkNotNullExpressionValue(image, "image");
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            str = bundle2.getString("imageUrl");
        }
        String str2 = str;
        if (str2 != null) {
            lj.z.d(image, str2, null, null, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 4062);
            View view = jtVar.f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
