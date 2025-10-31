package com.fastretailing.design.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import os.b;

/* compiled from: AutoFitRecyclerView.kt */
@Metadata
/* loaded from: classes.dex */
public class AutoFitRecyclerView extends RecyclerView {
    public final int L0;
    public Integer M0;
    public boolean N0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoFitRecyclerView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.columnWidth}, 0, 0);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            i10 = obtainStyledAttributes.getDimensionPixelSize(0, -1);
            obtainStyledAttributes.recycle();
        }
        this.L0 = i10;
        getContext();
        setLayoutManager(new GridLayoutManager(1));
    }

    public final Integer getFixedColumnNumber() {
        return this.M0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int measuredWidth;
        int max;
        super.onMeasure(i10, i11);
        int i12 = this.L0;
        if (i12 > 0) {
            if (this.N0) {
                measuredWidth = b.a(getMeasuredWidth() / i12);
            } else {
                measuredWidth = getMeasuredWidth() / i12;
            }
            Integer num = this.M0;
            if (num != null) {
                max = num.intValue();
            } else {
                max = Math.max(1, measuredWidth);
            }
            RecyclerView.n layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                ((GridLayoutManager) layoutManager).B1(max);
            }
        }
    }

    public final void setFixedColumnNumber(Integer num) {
        this.M0 = num;
    }

    public final void setSkuChangeSheet(boolean z10) {
        this.N0 = z10;
    }
}
