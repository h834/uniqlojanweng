package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.sx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.j1;
import zr.b0;

/* compiled from: SimilarProductsTableView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SimilarProductsTableView extends ConstraintLayout {
    public a A;
    public SimilarProductHorizontalScrollView.b B;

    @NotNull
    public List<j1> C;
    public SimilarProductHorizontalScrollView.a D;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final sx f11145y;

    /* renamed from: z, reason: collision with root package name */
    public Drawable f11146z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarProductsTableView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater from = LayoutInflater.from(context);
        int i10 = sx.F;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        sx sxVar = (sx) v.Y(from, R.layout.view_similar_products, this, true, null);
        Intrinsics.checkNotNullExpressionValue(sxVar, "inflate(...)");
        this.f11145y = sxVar;
        this.C = b0.f39229a;
    }

    public final SimilarProductHorizontalScrollView.a getOnClickSimilarProductListener() {
        return this.D;
    }

    public final SimilarProductHorizontalScrollView.b getOnScrollListener() {
        return this.B;
    }

    @NotNull
    public final List<j1> getProducts() {
        return this.C;
    }

    public final a getSimilarProductsBackground() {
        return this.A;
    }

    public final Drawable getViewingProductBackground() {
        return this.f11146z;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        super.onMeasure(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        sx sxVar = this.f11145y;
        int measuredWidth = size - sxVar.E.getMeasuredWidth();
        int similarProductsCellsMeasuredWidth = sxVar.D.getSimilarProductsCellsMeasuredWidth();
        TextView textView = sxVar.C;
        Intrinsics.c(textView);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            if (measuredWidth > similarProductsCellsMeasuredWidth) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                measuredWidth = similarProductsCellsMeasuredWidth;
            }
            layoutParams.width = measuredWidth;
            a aVar = this.A;
            if (aVar != null && aVar.f11157d != z10) {
                aVar.f11157d = z10;
                aVar.invalidateSelf();
            }
            textView.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void setBffVersion2(boolean z10) {
        this.f11145y.D.setBffVersion2(z10);
    }

    public final void setOnClickSimilarProductListener(SimilarProductHorizontalScrollView.a aVar) {
        this.D = aVar;
        this.f11145y.D.setOnClickSimilarProductListener(aVar);
    }

    public final void setOnScrollListener(SimilarProductHorizontalScrollView.b bVar) {
        this.B = bVar;
        this.f11145y.D.setOnScrollListener(bVar);
    }

    public final void setProducts(@NotNull List<j1> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.C = value;
        this.f11145y.D.setProducts(value);
        invalidate();
    }

    public final void setSimilarProductsBackground(a aVar) {
        this.A = aVar;
        this.f11145y.C.setBackground(aVar);
    }

    public final void setViewingProductBackground(Drawable drawable) {
        this.f11146z = drawable;
        this.f11145y.E.setBackground(drawable);
    }
}
