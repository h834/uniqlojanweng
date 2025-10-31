package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import z9.d;
import z9.e;
import z9.f;
import z9.g;
import z9.h;
import z9.i;
import z9.j;
import z9.k;
import z9.l;

/* loaded from: classes.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: d, reason: collision with root package name */
    public k f8326d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView.ScaleType f8327e;

    public PhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f8326d = new k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f8327e;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f8327e = null;
        }
    }

    public k getAttacher() {
        return this.f8326d;
    }

    public RectF getDisplayRect() {
        return this.f8326d.c();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f8326d.f38198t;
    }

    public float getMaximumScale() {
        return this.f8326d.f38191e;
    }

    public float getMediumScale() {
        return this.f8326d.f38190d;
    }

    public float getMinimumScale() {
        return this.f8326d.f38189c;
    }

    public float getScale() {
        return this.f8326d.f();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f8326d.E;
    }

    public void setAllowParentInterceptOnEdge(boolean z10) {
        this.f8326d.f38192f = z10;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        if (frame) {
            this.f8326d.h();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        k kVar = this.f8326d;
        if (kVar != null) {
            kVar.h();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        k kVar = this.f8326d;
        if (kVar != null) {
            kVar.h();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        k kVar = this.f8326d;
        if (kVar != null) {
            kVar.h();
        }
    }

    public void setMaximumScale(float f10) {
        k kVar = this.f8326d;
        l.a(kVar.f38189c, kVar.f38190d, f10);
        kVar.f38191e = f10;
    }

    public void setMediumScale(float f10) {
        k kVar = this.f8326d;
        l.a(kVar.f38189c, f10, kVar.f38191e);
        kVar.f38190d = f10;
    }

    public void setMinimumScale(float f10) {
        k kVar = this.f8326d;
        l.a(f10, kVar.f38190d, kVar.f38191e);
        kVar.f38189c = f10;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8326d.f38201x = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f8326d.f38195q.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8326d.f38202y = onLongClickListener;
    }

    public void setOnMatrixChangeListener(d dVar) {
        this.f8326d.getClass();
    }

    public void setOnOutsidePhotoTapListener(e eVar) {
        this.f8326d.getClass();
    }

    public void setOnPhotoTapListener(f fVar) {
        this.f8326d.getClass();
    }

    public void setOnScaleChangeListener(g gVar) {
        this.f8326d.f38203z = gVar;
    }

    public void setOnSingleFlingListener(h hVar) {
        this.f8326d.getClass();
    }

    public void setOnViewDragListener(i iVar) {
        this.f8326d.getClass();
    }

    public void setOnViewTapListener(j jVar) {
        this.f8326d.getClass();
    }

    public void setRotationBy(float f10) {
        k kVar = this.f8326d;
        kVar.u.postRotate(f10 % 360.0f);
        kVar.a();
    }

    public void setRotationTo(float f10) {
        k kVar = this.f8326d;
        kVar.u.setRotate(f10 % 360.0f);
        kVar.a();
    }

    public void setScale(float f10) {
        k kVar = this.f8326d;
        ImageView imageView = kVar.f38194p;
        kVar.g(f10, imageView.getRight() / 2, imageView.getBottom() / 2, false);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        boolean z10;
        k kVar = this.f8326d;
        if (kVar == null) {
            this.f8327e = scaleType;
            return;
        }
        kVar.getClass();
        if (scaleType == null) {
            z10 = false;
        } else if (l.a.f38218a[scaleType.ordinal()] != 1) {
            z10 = true;
        } else {
            throw new IllegalStateException("Matrix scale type is not supported");
        }
        if (z10 && scaleType != kVar.E) {
            kVar.E = scaleType;
            kVar.h();
        }
    }

    public void setZoomTransitionDuration(int i10) {
        this.f8326d.f38188b = i10;
    }

    public void setZoomable(boolean z10) {
        k kVar = this.f8326d;
        kVar.D = z10;
        kVar.h();
    }
}
