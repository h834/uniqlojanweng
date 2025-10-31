package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.iu;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BarcodeView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BarcodeView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final iu f11110a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarcodeView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater from = LayoutInflater.from(context);
        int i10 = iu.J;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        iu iuVar = (iu) v.Y(from, R.layout.view_barcode, this, true, null);
        Intrinsics.checkNotNullExpressionValue(iuVar, "inflate(...)");
        this.f11110a = iuVar;
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setGravity(17);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.barcode_image_width);
        iuVar.o0(Integer.valueOf(dimensionPixelSize));
        iuVar.n0(Integer.valueOf((int) (dimensionPixelSize * 0.2d)));
    }

    public final void setCouponId(@NotNull String couponId) {
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        this.f11110a.p0(couponId);
    }

    public final void setName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f11110a.q0(name);
    }
}
