package com.google.android.material.timepicker;

import ac.g;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.stetho.server.http.HttpStatus;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import xc.p;
import yc.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class ClockHandView extends View {

    /* renamed from: a, reason: collision with root package name */
    public final ValueAnimator f9626a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9627b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f9628c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9629d;

    /* renamed from: e, reason: collision with root package name */
    public final float f9630e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f9631f;

    /* renamed from: i, reason: collision with root package name */
    public final RectF f9632i;

    /* renamed from: p, reason: collision with root package name */
    public final int f9633p;

    /* renamed from: q, reason: collision with root package name */
    public float f9634q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9635r;

    /* renamed from: s, reason: collision with root package name */
    public double f9636s;

    /* renamed from: t, reason: collision with root package name */
    public int f9637t;
    public int u;

    /* loaded from: classes2.dex */
    public interface a {
        void a(float f10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f9626a = new ValueAnimator();
        this.f9628c = new ArrayList();
        Paint paint = new Paint();
        this.f9631f = paint;
        this.f9632i = new RectF();
        this.u = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f461s, R.attr.materialClockStyle, 2132018501);
        j.c(context, R.attr.motionDurationLong2, HttpStatus.HTTP_OK);
        j.d(context, R.attr.motionEasingEmphasizedInterpolator, ec.a.f12768b);
        this.f9637t = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f9629d = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f9633p = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f9630e = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.s(this, 2);
        obtainStyledAttributes.recycle();
    }

    public final int a(int i10) {
        if (i10 == 2) {
            return Math.round(this.f9637t * 0.66f);
        }
        return this.f9637t;
    }

    public final void b(float f10) {
        ValueAnimator valueAnimator = this.f9626a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c(f10, false);
    }

    public final void c(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f9634q = f11;
        this.f9636s = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float a10 = a(this.u);
        float cos = (((float) Math.cos(this.f9636s)) * a10) + width;
        float sin = (a10 * ((float) Math.sin(this.f9636s))) + height;
        float f12 = this.f9629d;
        this.f9632i.set(cos - f12, sin - f12, cos + f12, sin + f12);
        Iterator it = this.f9628c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f11);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f10 = width;
        float a10 = a(this.u);
        float cos = (((float) Math.cos(this.f9636s)) * a10) + f10;
        float f11 = height;
        float sin = (a10 * ((float) Math.sin(this.f9636s))) + f11;
        Paint paint = this.f9631f;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f9629d, paint);
        double sin2 = Math.sin(this.f9636s);
        paint.setStrokeWidth(this.f9633p);
        canvas.drawLine(f10, f11, width + ((int) (Math.cos(this.f9636s) * r12)), height + ((int) (r12 * sin2)), paint);
        canvas.drawCircle(f10, f11, this.f9630e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.f9626a.isRunning()) {
            b(this.f9634q);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        boolean z13 = false;
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 2) {
                z11 = false;
                z10 = false;
            } else {
                z11 = this.f9635r;
                if (this.f9627b) {
                    if (((float) Math.hypot(x10 - (getWidth() / 2), y10 - (getHeight() / 2))) <= a(2) + p.a(getContext(), 12)) {
                        i10 = 2;
                    } else {
                        i10 = 1;
                    }
                    this.u = i10;
                }
                z10 = false;
            }
        } else {
            this.f9635r = false;
            z10 = true;
            z11 = false;
        }
        boolean z14 = this.f9635r;
        int degrees = ((int) Math.toDegrees(Math.atan2(y10 - (getHeight() / 2), x10 - (getWidth() / 2)))) + 90;
        if (degrees < 0) {
            degrees += 360;
        }
        float f10 = degrees;
        if (this.f9634q != f10) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z10 || !z12) {
            if (z12 || z11) {
                b(f10);
            }
            this.f9635r = z14 | z13;
            return true;
        }
        z13 = true;
        this.f9635r = z14 | z13;
        return true;
    }
}
