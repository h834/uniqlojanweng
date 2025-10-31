package com.google.firebase.inappmessaging.display.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatImageView;
import mp.t;

/* loaded from: classes2.dex */
public class ResizableImageView extends AppCompatImageView {

    /* renamed from: d, reason: collision with root package name */
    public int f9884d;

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f9885a;

        /* renamed from: b, reason: collision with root package name */
        public final int f9886b;

        public a(int i10, int i11) {
            this.f9885a = i10;
            this.f9886b = i11;
        }
    }

    public ResizableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9884d = (int) (context.getResources().getDisplayMetrics().density * 160.0f);
    }

    public final a c(int i10, int i11) {
        int maxWidth = getMaxWidth();
        int maxHeight = getMaxHeight();
        if (i10 > maxWidth) {
            t.A("Image: capping width", maxWidth);
            i11 = (i11 * maxWidth) / i10;
            i10 = maxWidth;
        }
        if (i11 > maxHeight) {
            t.A("Image: capping height", maxHeight);
            i10 = (i10 * maxHeight) / i11;
        } else {
            maxHeight = i11;
        }
        return new a(i10, maxHeight);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        float f10;
        super.onMeasure(i10, i11);
        Drawable drawable = getDrawable();
        boolean adjustViewBounds = getAdjustViewBounds();
        if (drawable != null && adjustViewBounds) {
            t.B("Image: intrinsic width, height", drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            a c10 = c((int) Math.ceil((r10 * this.f9884d) / 160), (int) Math.ceil((r9 * this.f9884d) / 160));
            int i12 = c10.f9885a;
            int i13 = c10.f9886b;
            t.B("Image: new target dimensions", i12, i13);
            setMeasuredDimension(i12, i13);
            int max = Math.max(getMinimumWidth(), getSuggestedMinimumWidth());
            int max2 = Math.max(getMinimumHeight(), getSuggestedMinimumHeight());
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f11 = max;
            float f12 = max2;
            t.B("Image: min width, height", f11, f12);
            float f13 = measuredWidth;
            float f14 = measuredHeight;
            t.B("Image: actual width, height", f13, f14);
            float f15 = 1.0f;
            if (measuredWidth < max) {
                f10 = f11 / f13;
            } else {
                f10 = 1.0f;
            }
            if (measuredHeight < max2) {
                f15 = f12 / f14;
            }
            if (f10 <= f15) {
                f10 = f15;
            }
            if (f10 > 1.0d) {
                int ceil = (int) Math.ceil(f13 * f10);
                int ceil2 = (int) Math.ceil(f14 * f10);
                StringBuilder j10 = b.j("Measured dimension (", measuredWidth, "x", measuredHeight, ") too small.  Resizing to ");
                j10.append(ceil);
                j10.append("x");
                j10.append(ceil2);
                t.x(j10.toString());
                a c11 = c(ceil, ceil2);
                setMeasuredDimension(c11.f9885a, c11.f9886b);
            }
        }
    }
}
