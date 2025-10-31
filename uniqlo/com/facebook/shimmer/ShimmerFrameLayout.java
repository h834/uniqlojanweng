package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.facebook.shimmer.a;
import mp.t;

/* loaded from: classes.dex */
public class ShimmerFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f7928a;

    /* renamed from: b, reason: collision with root package name */
    public final j7.a f7929b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7930c;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a.b c0096a;
        this.f7928a = new Paint();
        j7.a aVar = new j7.a();
        this.f7929b = aVar;
        this.f7930c = true;
        setWillNotDraw(false);
        aVar.setCallback(this);
        if (attributeSet == null) {
            a(new a.C0096a().a());
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23556c0, 0, 0);
        try {
            if (obtainStyledAttributes.hasValue(4) && obtainStyledAttributes.getBoolean(4, false)) {
                c0096a = new a.c();
            } else {
                c0096a = new a.C0096a();
            }
            a(c0096a.b(obtainStyledAttributes).a());
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public final void a(a aVar) {
        boolean z10;
        PorterDuff.Mode mode;
        j7.a aVar2 = this.f7929b;
        aVar2.f17842f = aVar;
        if (aVar != null) {
            Paint paint = aVar2.f17838b;
            if (aVar2.f17842f.f7945p) {
                mode = PorterDuff.Mode.DST_IN;
            } else {
                mode = PorterDuff.Mode.SRC_IN;
            }
            paint.setXfermode(new PorterDuffXfermode(mode));
        }
        aVar2.b();
        if (aVar2.f17842f != null) {
            ValueAnimator valueAnimator = aVar2.f17841e;
            if (valueAnimator != null) {
                z10 = valueAnimator.isStarted();
                aVar2.f17841e.cancel();
                aVar2.f17841e.removeAllUpdateListeners();
            } else {
                z10 = false;
            }
            a aVar3 = aVar2.f17842f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, ((float) (aVar3.f7949t / aVar3.f7948s)) + 1.0f);
            aVar2.f17841e = ofFloat;
            ofFloat.setRepeatMode(aVar2.f17842f.f7947r);
            aVar2.f17841e.setRepeatCount(aVar2.f17842f.f7946q);
            ValueAnimator valueAnimator2 = aVar2.f17841e;
            a aVar4 = aVar2.f17842f;
            valueAnimator2.setDuration(aVar4.f7948s + aVar4.f7949t);
            aVar2.f17841e.addUpdateListener(aVar2.f17837a);
            if (z10) {
                aVar2.f17841e.start();
            }
        }
        aVar2.invalidateSelf();
        if (aVar != null && aVar.f7943n) {
            setLayerType(2, this.f7928a);
        } else {
            setLayerType(0, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f7930c) {
            this.f7929b.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7929b.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z10;
        super.onDetachedFromWindow();
        j7.a aVar = this.f7929b;
        ValueAnimator valueAnimator = aVar.f17841e;
        if (valueAnimator != null) {
            if (valueAnimator != null && valueAnimator.isStarted()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                aVar.f17841e.cancel();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f7929b.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f7929b) {
            return false;
        }
        return true;
    }
}
