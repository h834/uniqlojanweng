package v;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: RoundRectDrawable.java */
/* loaded from: classes.dex */
public final class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public float f32815a;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f32817c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f32818d;

    /* renamed from: e, reason: collision with root package name */
    public float f32819e;
    public ColorStateList h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f32822i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f32823j;

    /* renamed from: f, reason: collision with root package name */
    public boolean f32820f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f32821g = true;

    /* renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f32824k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f32816b = new Paint(5);

    public b(float f10, ColorStateList colorStateList) {
        this.f32815a = f10;
        b(colorStateList);
        this.f32817c = new RectF();
        this.f32818d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    public final void b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.h = colorStateList;
        this.f32816b.setColor(colorStateList.getColorForState(getState(), this.h.getDefaultColor()));
    }

    public final void c(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f32817c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f32818d;
        rect2.set(rect);
        if (this.f32820f) {
            float a10 = c.a(this.f32819e, this.f32815a, this.f32821g);
            float f10 = this.f32819e;
            float f11 = this.f32815a;
            if (this.f32821g) {
                f10 = (float) (((1.0d - c.f32825a) * f11) + f10);
            }
            rect2.inset((int) Math.ceil(f10), (int) Math.ceil(a10));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f32816b;
        if (this.f32822i != null && paint.getColorFilter() == null) {
            paint.setColorFilter(this.f32822i);
            z10 = true;
        } else {
            z10 = false;
        }
        RectF rectF = this.f32817c;
        float f10 = this.f32815a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f32818d, this.f32815a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f32823j;
        if ((colorStateList2 != null && colorStateList2.isStateful()) || (((colorStateList = this.h) != null && colorStateList.isStateful()) || super.isStateful())) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        c(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f32816b;
        if (colorForState != paint.getColor()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f32823j;
        if (colorStateList2 != null && (mode = this.f32824k) != null) {
            this.f32822i = a(colorStateList2, mode);
            return true;
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f32816b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32816b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f32823j = colorStateList;
        this.f32822i = a(colorStateList, this.f32824k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f32824k = mode;
        this.f32822i = a(this.f32823j, mode);
        invalidateSelf();
    }
}
