package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import lj.k;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductTableHeaderDrawable.kt */
/* loaded from: classes2.dex */
public final class a extends Drawable implements SimilarProductHorizontalScrollView.b {

    /* renamed from: a, reason: collision with root package name */
    public final int f11154a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Paint f11155b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11156c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11157d;

    public a(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11154a = i10;
        Paint paint = new Paint(1);
        paint.setColor(j0.a.getColor(context, R.color.tertiary_gray_150));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(k.b(Float.valueOf(1.0f)));
        this.f11155b = paint;
    }

    @Override // com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView.b
    public final void a(boolean z10) {
        if (this.f11156c != z10) {
            this.f11156c = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f10 = getBounds().right;
        Paint paint = this.f11155b;
        canvas.drawLine(0.0f, 0.0f, f10, 0.0f, paint);
        int i10 = this.f11154a;
        if (i10 == 0 || this.f11157d || this.f11156c) {
            canvas.drawLine(getBounds().right, 0.0f, getBounds().right, getBounds().bottom, paint);
        }
        if (i10 == 0) {
            canvas.drawLine(0.0f, 0.0f, 0.0f, getBounds().bottom, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
