package j7;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.activity.b;
import androidx.annotation.NonNull;

/* compiled from: ShimmerDrawable.java */
/* loaded from: classes.dex */
public final class a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final C0257a f17837a = new C0257a();

    /* renamed from: b, reason: collision with root package name */
    public final Paint f17838b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f17839c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f17840d;

    /* renamed from: e, reason: collision with root package name */
    public ValueAnimator f17841e;

    /* renamed from: f, reason: collision with root package name */
    public com.facebook.shimmer.a f17842f;

    /* compiled from: ShimmerDrawable.java */
    /* renamed from: j7.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0257a implements ValueAnimator.AnimatorUpdateListener {
        public C0257a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.invalidateSelf();
        }
    }

    public a() {
        Paint paint = new Paint();
        this.f17838b = paint;
        this.f17839c = new Rect();
        this.f17840d = new Matrix();
        paint.setAntiAlias(true);
    }

    public final void a() {
        com.facebook.shimmer.a aVar;
        ValueAnimator valueAnimator = this.f17841e;
        if (valueAnimator != null && !valueAnimator.isStarted() && (aVar = this.f17842f) != null && aVar.f7944o && getCallback() != null) {
            this.f17841e.start();
        }
    }

    public final void b() {
        com.facebook.shimmer.a aVar;
        Shader radialGradient;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (width != 0 && height != 0 && (aVar = this.f17842f) != null) {
            int i10 = aVar.f7937g;
            if (i10 <= 0) {
                i10 = Math.round(aVar.f7938i * width);
            }
            com.facebook.shimmer.a aVar2 = this.f17842f;
            int i11 = aVar2.h;
            if (i11 <= 0) {
                i11 = Math.round(aVar2.f7939j * height);
            }
            com.facebook.shimmer.a aVar3 = this.f17842f;
            boolean z10 = true;
            if (aVar3.f7936f != 1) {
                int i12 = aVar3.f7933c;
                if (i12 != 1 && i12 != 3) {
                    z10 = false;
                }
                if (z10) {
                    i10 = 0;
                }
                if (!z10) {
                    i11 = 0;
                }
                com.facebook.shimmer.a aVar4 = this.f17842f;
                radialGradient = new LinearGradient(0.0f, 0.0f, i10, i11, aVar4.f7932b, aVar4.f7931a, Shader.TileMode.CLAMP);
            } else {
                float f10 = i11 / 2.0f;
                float max = (float) (Math.max(i10, i11) / Math.sqrt(2.0d));
                com.facebook.shimmer.a aVar5 = this.f17842f;
                radialGradient = new RadialGradient(i10 / 2.0f, f10, max, aVar5.f7932b, aVar5.f7931a, Shader.TileMode.CLAMP);
            }
            this.f17838b.setShader(radialGradient);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        float f10;
        float a10;
        float a11;
        if (this.f17842f != null) {
            Paint paint = this.f17838b;
            if (paint.getShader() != null) {
                float tan = (float) Math.tan(Math.toRadians(this.f17842f.f7942m));
                Rect rect = this.f17839c;
                float width = (rect.width() * tan) + rect.height();
                float height = (tan * rect.height()) + rect.width();
                ValueAnimator valueAnimator = this.f17841e;
                float f11 = 0.0f;
                if (valueAnimator != null) {
                    f10 = valueAnimator.getAnimatedFraction();
                } else {
                    f10 = 0.0f;
                }
                int i10 = this.f17842f.f7933c;
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            float f12 = -height;
                            a11 = b.a(height, f12, f10, f12);
                        } else {
                            a10 = b.a(-width, width, f10, width);
                        }
                    } else {
                        a11 = b.a(-height, height, f10, height);
                    }
                    f11 = a11;
                    a10 = 0.0f;
                } else {
                    float f13 = -width;
                    a10 = b.a(width, f13, f10, f13);
                }
                Matrix matrix = this.f17840d;
                matrix.reset();
                matrix.setRotate(this.f17842f.f7942m, rect.width() / 2.0f, rect.height() / 2.0f);
                matrix.postTranslate(f11, a10);
                paint.getShader().setLocalMatrix(matrix);
                canvas.drawRect(rect, paint);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        com.facebook.shimmer.a aVar = this.f17842f;
        if (aVar != null && (aVar.f7943n || aVar.f7945p)) {
            return -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f17839c.set(0, 0, rect.width(), rect.height());
        b();
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
