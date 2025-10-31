package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import bd.d;
import ec.h;
import ed.g;
import ed.l;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import n0.a;
import n0.b;
import xc.i;
import xc.p;

/* compiled from: ChipDrawable.java */
/* loaded from: classes2.dex */
public final class a extends g implements Drawable.Callback, i.b {
    public static final int[] P0 = {R.attr.state_enabled};
    public static final ShapeDrawable Q0 = new ShapeDrawable(new OvalShape());
    public boolean A0;
    public int B0;
    public int C0;
    public ColorFilter D0;
    public PorterDuffColorFilter E0;
    public ColorStateList F0;
    public ColorStateList G;
    public PorterDuff.Mode G0;
    public ColorStateList H;
    public int[] H0;
    public float I;
    public boolean I0;
    public float J;
    public ColorStateList J0;
    public ColorStateList K;

    @NonNull
    public WeakReference<InterfaceC0118a> K0;
    public float L;
    public TextUtils.TruncateAt L0;
    public ColorStateList M;
    public boolean M0;
    public CharSequence N;
    public int N0;
    public boolean O;
    public boolean O0;
    public Drawable P;
    public ColorStateList Q;
    public float R;
    public boolean S;
    public boolean T;
    public Drawable U;
    public RippleDrawable V;
    public ColorStateList W;
    public float X;
    public SpannableStringBuilder Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f9175a0;

    /* renamed from: b0, reason: collision with root package name */
    public Drawable f9176b0;

    /* renamed from: c0, reason: collision with root package name */
    public ColorStateList f9177c0;

    /* renamed from: d0, reason: collision with root package name */
    public h f9178d0;
    public h e0;

    /* renamed from: f0, reason: collision with root package name */
    public float f9179f0;
    public float g0;

    /* renamed from: h0, reason: collision with root package name */
    public float f9180h0;

    /* renamed from: i0, reason: collision with root package name */
    public float f9181i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f9182j0;

    /* renamed from: k0, reason: collision with root package name */
    public float f9183k0;

    /* renamed from: l0, reason: collision with root package name */
    public float f9184l0;

    /* renamed from: m0, reason: collision with root package name */
    public float f9185m0;

    /* renamed from: n0, reason: collision with root package name */
    @NonNull
    public final Context f9186n0;

    /* renamed from: o0, reason: collision with root package name */
    public final Paint f9187o0;

    /* renamed from: p0, reason: collision with root package name */
    public final Paint.FontMetrics f9188p0;

    /* renamed from: q0, reason: collision with root package name */
    public final RectF f9189q0;

    /* renamed from: r0, reason: collision with root package name */
    public final PointF f9190r0;

    /* renamed from: s0, reason: collision with root package name */
    public final Path f9191s0;

    /* renamed from: t0, reason: collision with root package name */
    @NonNull
    public final i f9192t0;

    /* renamed from: u0, reason: collision with root package name */
    public int f9193u0;

    /* renamed from: v0, reason: collision with root package name */
    public int f9194v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f9195w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f9196x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f9197y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f9198z0;

    /* compiled from: ChipDrawable.java */
    /* renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0118a {
        void a();
    }

    public a(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.chipStyle, 2132018423);
        this.J = -1.0f;
        this.f9187o0 = new Paint(1);
        this.f9188p0 = new Paint.FontMetrics();
        this.f9189q0 = new RectF();
        this.f9190r0 = new PointF();
        this.f9191s0 = new Path();
        this.C0 = 255;
        this.G0 = PorterDuff.Mode.SRC_IN;
        this.K0 = new WeakReference<>(null);
        i(context);
        this.f9186n0 = context;
        i iVar = new i(this);
        this.f9192t0 = iVar;
        this.N = "";
        iVar.f35312a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = P0;
        setState(iArr);
        if (!Arrays.equals(this.H0, iArr)) {
            this.H0 = iArr;
            if (T()) {
                w(getState(), iArr);
            }
        }
        this.M0 = true;
        Q0.setTint(-1);
    }

    public static void U(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean t(ColorStateList colorStateList) {
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public static boolean u(Drawable drawable) {
        if (drawable != null && drawable.isStateful()) {
            return true;
        }
        return false;
    }

    public final void A(boolean z10) {
        boolean z11;
        if (this.f9175a0 != z10) {
            boolean R = R();
            this.f9175a0 = z10;
            boolean R2 = R();
            if (R != R2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (R2) {
                    o(this.f9176b0);
                } else {
                    U(this.f9176b0);
                }
                invalidateSelf();
                v();
            }
        }
    }

    @Deprecated
    public final void B(float f10) {
        if (this.J != f10) {
            this.J = f10;
            setShapeAppearanceModel(this.f12790a.f12808a.e(f10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.P;
        Drawable drawable4 = null;
        if (drawable3 != 0) {
            boolean z10 = drawable3 instanceof b;
            drawable2 = drawable3;
            if (z10) {
                drawable2 = ((b) drawable3).b();
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float q10 = q();
            if (drawable != null) {
                drawable4 = drawable.mutate();
            }
            this.P = drawable4;
            float q11 = q();
            U(drawable2);
            if (S()) {
                o(this.P);
            }
            invalidateSelf();
            if (q10 != q11) {
                v();
            }
        }
    }

    public final void D(float f10) {
        if (this.R != f10) {
            float q10 = q();
            this.R = f10;
            float q11 = q();
            invalidateSelf();
            if (q10 != q11) {
                v();
            }
        }
    }

    public final void E(ColorStateList colorStateList) {
        this.S = true;
        if (this.Q != colorStateList) {
            this.Q = colorStateList;
            if (S()) {
                a.b.h(this.P, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void F(boolean z10) {
        boolean z11;
        if (this.O != z10) {
            boolean S = S();
            this.O = z10;
            boolean S2 = S();
            if (S != S2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (S2) {
                    o(this.P);
                } else {
                    U(this.P);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        if (this.K != colorStateList) {
            this.K = colorStateList;
            if (this.O0) {
                g.b bVar = this.f12790a;
                if (bVar.f12811d != colorStateList) {
                    bVar.f12811d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void H(float f10) {
        if (this.L != f10) {
            this.L = f10;
            this.f9187o0.setStrokeWidth(f10);
            if (this.O0) {
                this.f12790a.f12817k = f10;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.U;
        Drawable drawable4 = null;
        if (drawable3 != 0) {
            boolean z10 = drawable3 instanceof b;
            drawable2 = drawable3;
            if (z10) {
                drawable2 = ((b) drawable3).b();
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float r10 = r();
            if (drawable != null) {
                drawable4 = drawable.mutate();
            }
            this.U = drawable4;
            this.V = new RippleDrawable(cd.a.c(this.M), this.U, Q0);
            float r11 = r();
            U(drawable2);
            if (T()) {
                o(this.U);
            }
            invalidateSelf();
            if (r10 != r11) {
                v();
            }
        }
    }

    public final void J(float f10) {
        if (this.f9184l0 != f10) {
            this.f9184l0 = f10;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void K(float f10) {
        if (this.X != f10) {
            this.X = f10;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void L(float f10) {
        if (this.f9183k0 != f10) {
            this.f9183k0 = f10;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.W != colorStateList) {
            this.W = colorStateList;
            if (T()) {
                a.b.h(this.U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(boolean z10) {
        boolean z11;
        if (this.T != z10) {
            boolean T = T();
            this.T = z10;
            boolean T2 = T();
            if (T != T2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (T2) {
                    o(this.U);
                } else {
                    U(this.U);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void O(float f10) {
        if (this.f9180h0 != f10) {
            float q10 = q();
            this.f9180h0 = f10;
            float q11 = q();
            invalidateSelf();
            if (q10 != q11) {
                v();
            }
        }
    }

    public final void P(float f10) {
        if (this.g0 != f10) {
            float q10 = q();
            this.g0 = f10;
            float q11 = q();
            invalidateSelf();
            if (q10 != q11) {
                v();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        ColorStateList colorStateList2;
        if (this.M != colorStateList) {
            this.M = colorStateList;
            if (this.I0) {
                colorStateList2 = cd.a.c(colorStateList);
            } else {
                colorStateList2 = null;
            }
            this.J0 = colorStateList2;
            onStateChange(getState());
        }
    }

    public final boolean R() {
        if (this.f9175a0 && this.f9176b0 != null && this.A0) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        if (this.O && this.P != null) {
            return true;
        }
        return false;
    }

    public final boolean T() {
        if (this.T && this.U != null) {
            return true;
        }
        return false;
    }

    @Override // xc.i.b
    public final void a() {
        v();
        invalidateSelf();
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        RectF rectF;
        int i12;
        int i13;
        int i14;
        RectF rectF2;
        float f10;
        boolean z10;
        int i15;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && (i10 = this.C0) != 0) {
            if (i10 < 255) {
                i11 = canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
            } else {
                i11 = 0;
            }
            boolean z11 = this.O0;
            Paint paint = this.f9187o0;
            RectF rectF3 = this.f9189q0;
            if (!z11) {
                paint.setColor(this.f9193u0);
                paint.setStyle(Paint.Style.FILL);
                rectF3.set(bounds);
                canvas.drawRoundRect(rectF3, s(), s(), paint);
            }
            if (!this.O0) {
                paint.setColor(this.f9194v0);
                paint.setStyle(Paint.Style.FILL);
                ColorFilter colorFilter = this.D0;
                if (colorFilter == null) {
                    colorFilter = this.E0;
                }
                paint.setColorFilter(colorFilter);
                rectF3.set(bounds);
                canvas.drawRoundRect(rectF3, s(), s(), paint);
            }
            if (this.O0) {
                super.draw(canvas);
            }
            if (this.L > 0.0f && !this.O0) {
                paint.setColor(this.f9196x0);
                paint.setStyle(Paint.Style.STROKE);
                if (!this.O0) {
                    ColorFilter colorFilter2 = this.D0;
                    if (colorFilter2 == null) {
                        colorFilter2 = this.E0;
                    }
                    paint.setColorFilter(colorFilter2);
                }
                float f11 = bounds.left;
                float f12 = this.L / 2.0f;
                rectF3.set(f11 + f12, bounds.top + f12, bounds.right - f12, bounds.bottom - f12);
                float f13 = this.J - (this.L / 2.0f);
                canvas.drawRoundRect(rectF3, f13, f13, paint);
            }
            paint.setColor(this.f9197y0);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            if (!this.O0) {
                canvas.drawRoundRect(rectF3, s(), s(), paint);
            } else {
                RectF rectF4 = new RectF(bounds);
                Path path = this.f9191s0;
                l lVar = this.f12806z;
                g.b bVar = this.f12790a;
                lVar.a(bVar.f12808a, bVar.f12816j, rectF4, this.f12805y, path);
                f(canvas, paint, path, this.f12790a.f12808a, h());
            }
            if (S()) {
                p(bounds, rectF3);
                float f14 = rectF3.left;
                float f15 = rectF3.top;
                canvas.translate(f14, f15);
                this.P.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
                this.P.draw(canvas);
                canvas.translate(-f14, -f15);
            }
            if (R()) {
                p(bounds, rectF3);
                float f16 = rectF3.left;
                float f17 = rectF3.top;
                canvas.translate(f16, f17);
                this.f9176b0.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
                this.f9176b0.draw(canvas);
                canvas.translate(-f16, -f17);
            }
            if (this.M0 && this.N != null) {
                PointF pointF = this.f9190r0;
                pointF.set(0.0f, 0.0f);
                Paint.Align align = Paint.Align.LEFT;
                CharSequence charSequence = this.N;
                i iVar = this.f9192t0;
                if (charSequence != null) {
                    float q10 = q() + this.f9179f0 + this.f9181i0;
                    if (a.c.a(this) == 0) {
                        pointF.x = bounds.left + q10;
                        align = Paint.Align.LEFT;
                    } else {
                        pointF.x = bounds.right - q10;
                        align = Paint.Align.RIGHT;
                    }
                    float centerY = bounds.centerY();
                    TextPaint textPaint = iVar.f35312a;
                    Paint.FontMetrics fontMetrics = this.f9188p0;
                    textPaint.getFontMetrics(fontMetrics);
                    pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
                }
                rectF3.setEmpty();
                if (this.N != null) {
                    float q11 = q() + this.f9179f0 + this.f9181i0;
                    float r10 = r() + this.f9185m0 + this.f9182j0;
                    if (a.c.a(this) == 0) {
                        rectF3.left = bounds.left + q11;
                        rectF3.right = bounds.right - r10;
                    } else {
                        rectF3.left = bounds.left + r10;
                        rectF3.right = bounds.right - q11;
                    }
                    rectF3.top = bounds.top;
                    rectF3.bottom = bounds.bottom;
                }
                d dVar = iVar.f35318g;
                TextPaint textPaint2 = iVar.f35312a;
                if (dVar != null) {
                    textPaint2.drawableState = getState();
                    iVar.f35318g.e(this.f9186n0, textPaint2, iVar.f35313b);
                }
                textPaint2.setTextAlign(align);
                String charSequence2 = this.N.toString();
                if (!iVar.f35316e) {
                    f10 = iVar.f35314c;
                } else {
                    iVar.a(charSequence2);
                    f10 = iVar.f35314c;
                }
                if (Math.round(f10) > Math.round(rectF3.width())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i15 = canvas.save();
                    canvas.clipRect(rectF3);
                } else {
                    i15 = 0;
                }
                CharSequence charSequence3 = this.N;
                if (z10 && this.L0 != null) {
                    charSequence3 = TextUtils.ellipsize(charSequence3, textPaint2, rectF3.width(), this.L0);
                }
                CharSequence charSequence4 = charSequence3;
                int length = charSequence4.length();
                float f18 = pointF.x;
                float f19 = pointF.y;
                rectF = rectF3;
                i12 = i11;
                i13 = 0;
                i14 = 255;
                canvas.drawText(charSequence4, 0, length, f18, f19, textPaint2);
                if (z10) {
                    canvas.restoreToCount(i15);
                }
            } else {
                rectF = rectF3;
                i12 = i11;
                i13 = 0;
                i14 = 255;
            }
            if (T()) {
                rectF.setEmpty();
                if (T()) {
                    float f20 = this.f9185m0 + this.f9184l0;
                    if (a.c.a(this) == 0) {
                        float f21 = bounds.right - f20;
                        rectF2 = rectF;
                        rectF2.right = f21;
                        rectF2.left = f21 - this.X;
                    } else {
                        rectF2 = rectF;
                        float f22 = bounds.left + f20;
                        rectF2.left = f22;
                        rectF2.right = f22 + this.X;
                    }
                    float exactCenterY = bounds.exactCenterY();
                    float f23 = this.X;
                    float f24 = exactCenterY - (f23 / 2.0f);
                    rectF2.top = f24;
                    rectF2.bottom = f24 + f23;
                } else {
                    rectF2 = rectF;
                }
                float f25 = rectF2.left;
                float f26 = rectF2.top;
                canvas.translate(f25, f26);
                this.U.setBounds(i13, i13, (int) rectF2.width(), (int) rectF2.height());
                this.V.setBounds(this.U.getBounds());
                this.V.jumpToCurrentState();
                this.V.draw(canvas);
                canvas.translate(-f25, -f26);
            }
            if (this.C0 < i14) {
                canvas.restoreToCount(i12);
            }
        }
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.C0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.D0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.I;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f10;
        float q10 = q() + this.f9179f0 + this.f9181i0;
        String charSequence = this.N.toString();
        i iVar = this.f9192t0;
        if (!iVar.f35316e) {
            f10 = iVar.f35314c;
        } else {
            iVar.a(charSequence);
            f10 = iVar.f35314c;
        }
        return Math.min(Math.round(r() + f10 + q10 + this.f9182j0 + this.f9185m0), this.N0);
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final void getOutline(@NonNull Outline outline) {
        if (this.O0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.J);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.I, this.J);
        }
        outline.setAlpha(this.C0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        boolean z10;
        boolean z11;
        ColorStateList colorStateList;
        if (t(this.G) || t(this.H) || t(this.K)) {
            return true;
        }
        if (this.I0 && t(this.J0)) {
            return true;
        }
        d dVar = this.f9192t0.f35318g;
        if (dVar != null && (colorStateList = dVar.f6715j) != null && colorStateList.isStateful()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        if (this.f9175a0 && this.f9176b0 != null && this.Z) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 || u(this.P) || u(this.f9176b0) || t(this.F0)) {
            return true;
        }
        return false;
    }

    public final void o(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        a.c.b(drawable, a.c.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.U) {
            if (drawable.isStateful()) {
                drawable.setState(this.H0);
            }
            a.b.h(drawable, this.W);
            return;
        }
        Drawable drawable2 = this.P;
        if (drawable == drawable2 && this.S) {
            a.b.h(drawable2, this.Q);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (S()) {
            onLayoutDirectionChanged |= a.c.b(this.P, i10);
        }
        if (R()) {
            onLayoutDirectionChanged |= a.c.b(this.f9176b0, i10);
        }
        if (T()) {
            onLayoutDirectionChanged |= a.c.b(this.U, i10);
        }
        if (onLayoutDirectionChanged) {
            invalidateSelf();
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean onLevelChange = super.onLevelChange(i10);
        if (S()) {
            onLevelChange |= this.P.setLevel(i10);
        }
        if (R()) {
            onLevelChange |= this.f9176b0.setLevel(i10);
        }
        if (T()) {
            onLevelChange |= this.U.setLevel(i10);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // ed.g, android.graphics.drawable.Drawable, xc.i.b
    public final boolean onStateChange(@NonNull int[] iArr) {
        if (this.O0) {
            super.onStateChange(iArr);
        }
        return w(iArr, this.H0);
    }

    public final void p(@NonNull Rect rect, @NonNull RectF rectF) {
        Drawable drawable;
        Drawable drawable2;
        float f10;
        rectF.setEmpty();
        if (S() || R()) {
            float f11 = this.f9179f0 + this.g0;
            if (this.A0) {
                drawable = this.f9176b0;
            } else {
                drawable = this.P;
            }
            float f12 = this.R;
            if (f12 <= 0.0f && drawable != null) {
                f12 = drawable.getIntrinsicWidth();
            }
            if (a.c.a(this) == 0) {
                float f13 = rect.left + f11;
                rectF.left = f13;
                rectF.right = f13 + f12;
            } else {
                float f14 = rect.right - f11;
                rectF.right = f14;
                rectF.left = f14 - f12;
            }
            if (this.A0) {
                drawable2 = this.f9176b0;
            } else {
                drawable2 = this.P;
            }
            float f15 = this.R;
            if (f15 <= 0.0f && drawable2 != null) {
                f15 = (float) Math.ceil(p.a(this.f9186n0, 24));
                if (drawable2.getIntrinsicHeight() <= f15) {
                    f10 = drawable2.getIntrinsicHeight();
                    float exactCenterY = rect.exactCenterY() - (f10 / 2.0f);
                    rectF.top = exactCenterY;
                    rectF.bottom = exactCenterY + f10;
                }
            }
            f10 = f15;
            float exactCenterY2 = rect.exactCenterY() - (f10 / 2.0f);
            rectF.top = exactCenterY2;
            rectF.bottom = exactCenterY2 + f10;
        }
    }

    public final float q() {
        Drawable drawable;
        if (!S() && !R()) {
            return 0.0f;
        }
        float f10 = this.g0;
        if (this.A0) {
            drawable = this.f9176b0;
        } else {
            drawable = this.P;
        }
        float f11 = this.R;
        if (f11 <= 0.0f && drawable != null) {
            f11 = drawable.getIntrinsicWidth();
        }
        return f11 + f10 + this.f9180h0;
    }

    public final float r() {
        if (T()) {
            return this.f9183k0 + this.X + this.f9184l0;
        }
        return 0.0f;
    }

    public final float s() {
        if (this.O0) {
            return this.f12790a.f12808a.f12834e.a(h());
        }
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.C0 != i10) {
            this.C0 = i10;
            invalidateSelf();
        }
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.D0 != colorFilter) {
            this.D0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.F0 != colorStateList) {
            this.F0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // ed.g, android.graphics.drawable.Drawable
    public final void setTintMode(@NonNull PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.G0 != mode) {
            this.G0 = mode;
            ColorStateList colorStateList = this.F0;
            if (colorStateList != null && mode != null) {
                porterDuffColorFilter = new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            } else {
                porterDuffColorFilter = null;
            }
            this.E0 = porterDuffColorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (S()) {
            visible |= this.P.setVisible(z10, z11);
        }
        if (R()) {
            visible |= this.f9176b0.setVisible(z10, z11);
        }
        if (T()) {
            visible |= this.U.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v() {
        InterfaceC0118a interfaceC0118a = this.K0.get();
        if (interfaceC0118a != null) {
            interfaceC0118a.a();
        }
    }

    public final boolean w(@NonNull int[] iArr, @NonNull int[] iArr2) {
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        int i14;
        boolean z12;
        boolean z13;
        boolean z14;
        int i15;
        PorterDuffColorFilter porterDuffColorFilter;
        ColorStateList colorStateList;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.G;
        if (colorStateList2 != null) {
            i10 = colorStateList2.getColorForState(iArr, this.f9193u0);
        } else {
            i10 = 0;
        }
        int d5 = d(i10);
        boolean z15 = true;
        if (this.f9193u0 != d5) {
            this.f9193u0 = d5;
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.H;
        if (colorStateList3 != null) {
            i11 = colorStateList3.getColorForState(iArr, this.f9194v0);
        } else {
            i11 = 0;
        }
        int d10 = d(i11);
        if (this.f9194v0 != d10) {
            this.f9194v0 = d10;
            onStateChange = true;
        }
        int b9 = m0.a.b(d10, d5);
        if (this.f9195w0 != b9) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f12790a.f12810c == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 | z11) {
            this.f9195w0 = b9;
            k(ColorStateList.valueOf(b9));
            onStateChange = true;
        }
        ColorStateList colorStateList4 = this.K;
        if (colorStateList4 != null) {
            i12 = colorStateList4.getColorForState(iArr, this.f9196x0);
        } else {
            i12 = 0;
        }
        if (this.f9196x0 != i12) {
            this.f9196x0 = i12;
            onStateChange = true;
        }
        if (this.J0 != null && cd.a.d(iArr)) {
            i13 = this.J0.getColorForState(iArr, this.f9197y0);
        } else {
            i13 = 0;
        }
        if (this.f9197y0 != i13) {
            this.f9197y0 = i13;
            if (this.I0) {
                onStateChange = true;
            }
        }
        d dVar = this.f9192t0.f35318g;
        if (dVar != null && (colorStateList = dVar.f6715j) != null) {
            i14 = colorStateList.getColorForState(iArr, this.f9198z0);
        } else {
            i14 = 0;
        }
        if (this.f9198z0 != i14) {
            this.f9198z0 = i14;
            onStateChange = true;
        }
        int[] state = getState();
        if (state != null) {
            for (int i16 : state) {
                if (i16 == 16842912) {
                    z12 = true;
                    break;
                }
            }
        }
        z12 = false;
        if (z12 && this.Z) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (this.A0 != z13 && this.f9176b0 != null) {
            float q10 = q();
            this.A0 = z13;
            if (q10 != q()) {
                onStateChange = true;
                z14 = true;
            } else {
                z14 = false;
                onStateChange = true;
            }
        } else {
            z14 = false;
        }
        ColorStateList colorStateList5 = this.F0;
        if (colorStateList5 != null) {
            i15 = colorStateList5.getColorForState(iArr, this.B0);
        } else {
            i15 = 0;
        }
        if (this.B0 != i15) {
            this.B0 = i15;
            ColorStateList colorStateList6 = this.F0;
            PorterDuff.Mode mode = this.G0;
            if (colorStateList6 != null && mode != null) {
                porterDuffColorFilter = new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
            } else {
                porterDuffColorFilter = null;
            }
            this.E0 = porterDuffColorFilter;
        } else {
            z15 = onStateChange;
        }
        if (u(this.P)) {
            z15 |= this.P.setState(iArr);
        }
        if (u(this.f9176b0)) {
            z15 |= this.f9176b0.setState(iArr);
        }
        if (u(this.U)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z15 |= this.U.setState(iArr3);
        }
        if (u(this.V)) {
            z15 |= this.V.setState(iArr2);
        }
        if (z15) {
            invalidateSelf();
        }
        if (z14) {
            v();
        }
        return z15;
    }

    public final void x(boolean z10) {
        if (this.Z != z10) {
            this.Z = z10;
            float q10 = q();
            if (!z10 && this.A0) {
                this.A0 = false;
            }
            float q11 = q();
            invalidateSelf();
            if (q10 != q11) {
                v();
            }
        }
    }

    public final void y(Drawable drawable) {
        if (this.f9176b0 != drawable) {
            float q10 = q();
            this.f9176b0 = drawable;
            float q11 = q();
            U(this.f9176b0);
            o(this.f9176b0);
            invalidateSelf();
            if (q10 != q11) {
                v();
            }
        }
    }

    public final void z(ColorStateList colorStateList) {
        boolean z10;
        if (this.f9177c0 != colorStateList) {
            this.f9177c0 = colorStateList;
            if (this.f9175a0 && this.f9176b0 != null && this.Z) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                a.b.h(this.f9176b0, colorStateList);
            }
            onStateChange(getState());
        }
    }
}
