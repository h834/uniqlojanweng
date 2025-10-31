package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import bd.c;
import ed.g;
import ed.k;
import ed.l;
import ed.o;

/* loaded from: classes2.dex */
public class ShapeableImageView extends AppCompatImageView implements o {
    public final int A;
    public final int B;
    public boolean C;

    /* renamed from: d, reason: collision with root package name */
    public final l f9373d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f9374e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f9375f;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f9376i;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f9377p;

    /* renamed from: q, reason: collision with root package name */
    public final Path f9378q;

    /* renamed from: r, reason: collision with root package name */
    public ColorStateList f9379r;

    /* renamed from: s, reason: collision with root package name */
    public g f9380s;

    /* renamed from: t, reason: collision with root package name */
    public k f9381t;
    public float u;

    /* renamed from: v, reason: collision with root package name */
    public final Path f9382v;

    /* renamed from: w, reason: collision with root package name */
    public final int f9383w;

    /* renamed from: x, reason: collision with root package name */
    public final int f9384x;

    /* renamed from: y, reason: collision with root package name */
    public final int f9385y;

    /* renamed from: z, reason: collision with root package name */
    public final int f9386z;

    /* loaded from: classes2.dex */
    public class a extends ViewOutlineProvider {

        /* renamed from: a, reason: collision with root package name */
        public final Rect f9387a = new Rect();

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ShapeableImageView shapeableImageView = ShapeableImageView.this;
            if (shapeableImageView.f9381t == null) {
                return;
            }
            if (shapeableImageView.f9380s == null) {
                shapeableImageView.f9380s = new g(shapeableImageView.f9381t);
            }
            RectF rectF = shapeableImageView.f9374e;
            Rect rect = this.f9387a;
            rectF.round(rect);
            shapeableImageView.f9380s.setBounds(rect);
            shapeableImageView.f9380s.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, 0, 2132018478), attributeSet, 0);
        this.f9373d = l.a.f12863a;
        this.f9378q = new Path();
        this.C = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f9377p = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f9374e = new RectF();
        this.f9375f = new RectF();
        this.f9382v = new Path();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, ac.g.N, 0, 2132018478);
        setLayerType(2, null);
        this.f9379r = c.a(context2, obtainStyledAttributes, 9);
        this.u = obtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f9383w = dimensionPixelSize;
        this.f9384x = dimensionPixelSize;
        this.f9385y = dimensionPixelSize;
        this.f9386z = dimensionPixelSize;
        this.f9383w = obtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.f9384x = obtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.f9385y = obtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f9386z = obtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.A = obtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.B = obtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        obtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f9376i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f9381t = k.b(context2, attributeSet, 0, 2132018478).a();
        setOutlineProvider(new a());
    }

    public final boolean c() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public final void d(int i10, int i11) {
        RectF rectF = this.f9374e;
        rectF.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        k kVar = this.f9381t;
        Path path = this.f9378q;
        this.f9373d.a(kVar, 1.0f, rectF, null, path);
        Path path2 = this.f9382v;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f9375f;
        rectF2.set(0.0f, 0.0f, i10, i11);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f9386z;
    }

    public final int getContentPaddingEnd() {
        int i10 = this.B;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (c()) {
            return this.f9383w;
        }
        return this.f9385y;
    }

    public int getContentPaddingLeft() {
        boolean z10;
        int i10 = this.B;
        int i11 = this.A;
        if (i11 == Integer.MIN_VALUE && i10 == Integer.MIN_VALUE) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (c() && i10 != Integer.MIN_VALUE) {
                return i10;
            }
            if (!c() && i11 != Integer.MIN_VALUE) {
                return i11;
            }
        }
        return this.f9383w;
    }

    public int getContentPaddingRight() {
        boolean z10;
        int i10 = this.B;
        int i11 = this.A;
        if (i11 == Integer.MIN_VALUE && i10 == Integer.MIN_VALUE) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (c() && i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (!c() && i10 != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f9385y;
    }

    public final int getContentPaddingStart() {
        int i10 = this.A;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (c()) {
            return this.f9385y;
        }
        return this.f9383w;
    }

    public int getContentPaddingTop() {
        return this.f9384x;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public k getShapeAppearanceModel() {
        return this.f9381t;
    }

    public ColorStateList getStrokeColor() {
        return this.f9379r;
    }

    public float getStrokeWidth() {
        return this.u;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f9382v, this.f9377p);
        if (this.f9379r != null) {
            Paint paint = this.f9376i;
            paint.setStrokeWidth(this.u);
            int colorForState = this.f9379r.getColorForState(getDrawableState(), this.f9379r.getDefaultColor());
            if (this.u > 0.0f && colorForState != 0) {
                paint.setColor(colorForState);
                canvas.drawPath(this.f9378q, paint);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.C || !isLayoutDirectionResolved()) {
            return;
        }
        boolean z10 = true;
        this.C = true;
        if (!isPaddingRelative()) {
            if (this.A == Integer.MIN_VALUE && this.B == Integer.MIN_VALUE) {
                z10 = false;
            }
            if (!z10) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
                return;
            }
        }
        setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        d(i10, i11);
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(getContentPaddingLeft() + i10, getContentPaddingTop() + i11, getContentPaddingRight() + i12, getContentPaddingBottom() + i13);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(getContentPaddingStart() + i10, getContentPaddingTop() + i11, getContentPaddingEnd() + i12, getContentPaddingBottom() + i13);
    }

    @Override // ed.o
    public void setShapeAppearanceModel(@NonNull k kVar) {
        this.f9381t = kVar;
        g gVar = this.f9380s;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        d(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f9379r = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(j0.a.getColorStateList(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.u != f10) {
            this.u = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i10) {
        setStrokeWidth(getResources().getDimensionPixelSize(i10));
    }
}
