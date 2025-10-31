package wc;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import ed.k;
import ed.l;

/* compiled from: BorderDrawable.java */
/* loaded from: classes2.dex */
public final class a extends Drawable {

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final Paint f34143b;
    public float h;

    /* renamed from: i, reason: collision with root package name */
    public int f34149i;

    /* renamed from: j, reason: collision with root package name */
    public int f34150j;

    /* renamed from: k, reason: collision with root package name */
    public int f34151k;

    /* renamed from: l, reason: collision with root package name */
    public int f34152l;

    /* renamed from: m, reason: collision with root package name */
    public int f34153m;

    /* renamed from: o, reason: collision with root package name */
    public k f34155o;

    /* renamed from: p, reason: collision with root package name */
    public ColorStateList f34156p;

    /* renamed from: a, reason: collision with root package name */
    public final l f34142a = l.a.f12863a;

    /* renamed from: c, reason: collision with root package name */
    public final Path f34144c = new Path();

    /* renamed from: d, reason: collision with root package name */
    public final Rect f34145d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    public final RectF f34146e = new RectF();

    /* renamed from: f, reason: collision with root package name */
    public final RectF f34147f = new RectF();

    /* renamed from: g, reason: collision with root package name */
    public final C0496a f34148g = new C0496a();

    /* renamed from: n, reason: collision with root package name */
    public boolean f34154n = true;

    /* compiled from: BorderDrawable.java */
    /* renamed from: wc.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0496a extends Drawable.ConstantState {
        public C0496a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return a.this;
        }
    }

    public a(k kVar) {
        this.f34155o = kVar;
        Paint paint = new Paint(1);
        this.f34143b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        boolean z10 = this.f34154n;
        Paint paint = this.f34143b;
        Rect rect = this.f34145d;
        if (z10) {
            copyBounds(rect);
            float height = this.h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{m0.a.b(this.f34149i, this.f34153m), m0.a.b(this.f34150j, this.f34153m), m0.a.b(m0.a.c(this.f34150j, 0), this.f34153m), m0.a.b(m0.a.c(this.f34152l, 0), this.f34153m), m0.a.b(this.f34152l, this.f34153m), m0.a.b(this.f34151k, this.f34153m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP));
            this.f34154n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f34146e;
        rectF.set(rect);
        ed.c cVar = this.f34155o.f12834e;
        RectF rectF2 = this.f34147f;
        rectF2.set(getBounds());
        float min = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        k kVar = this.f34155o;
        rectF2.set(getBounds());
        if (kVar.d(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, min, min, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f34148g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.h > 0.0f) {
            return -3;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(@NonNull Outline outline) {
        k kVar = this.f34155o;
        RectF rectF = this.f34147f;
        rectF.set(getBounds());
        if (kVar.d(rectF)) {
            ed.c cVar = this.f34155o.f12834e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f34145d;
        copyBounds(rect);
        RectF rectF2 = this.f34146e;
        rectF2.set(rect);
        k kVar2 = this.f34155o;
        Path path = this.f34144c;
        this.f34142a.a(kVar2, 1.0f, rectF2, null, path);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            outline.setPath(path);
            return;
        }
        if (i10 >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        k kVar = this.f34155o;
        RectF rectF = this.f34147f;
        rectF.set(getBounds());
        if (kVar.d(rectF)) {
            int round = Math.round(this.h);
            rect.set(round, round, round, round);
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f34156p;
        if ((colorStateList != null && colorStateList.isStateful()) || super.isStateful()) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f34154n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f34156p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f34153m)) != this.f34153m) {
            this.f34154n = true;
            this.f34153m = colorForState;
        }
        if (this.f34154n) {
            invalidateSelf();
        }
        return this.f34154n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f34143b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f34143b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
