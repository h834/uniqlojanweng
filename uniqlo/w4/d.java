package w4;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;

/* compiled from: CircularProgressDrawable.java */
/* loaded from: classes.dex */
public final class d extends Drawable implements Animatable {

    /* renamed from: i, reason: collision with root package name */
    public static final LinearInterpolator f33905i = new LinearInterpolator();

    /* renamed from: p, reason: collision with root package name */
    public static final u1.b f33906p = new u1.b();

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f33907q = {-16777216};

    /* renamed from: a, reason: collision with root package name */
    public final a f33908a;

    /* renamed from: b, reason: collision with root package name */
    public float f33909b;

    /* renamed from: c, reason: collision with root package name */
    public final Resources f33910c;

    /* renamed from: d, reason: collision with root package name */
    public ValueAnimator f33911d;

    /* renamed from: e, reason: collision with root package name */
    public float f33912e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f33913f;

    /* compiled from: CircularProgressDrawable.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final RectF f33914a = new RectF();

        /* renamed from: b, reason: collision with root package name */
        public final Paint f33915b;

        /* renamed from: c, reason: collision with root package name */
        public final Paint f33916c;

        /* renamed from: d, reason: collision with root package name */
        public final Paint f33917d;

        /* renamed from: e, reason: collision with root package name */
        public float f33918e;

        /* renamed from: f, reason: collision with root package name */
        public float f33919f;

        /* renamed from: g, reason: collision with root package name */
        public float f33920g;
        public float h;

        /* renamed from: i, reason: collision with root package name */
        public int[] f33921i;

        /* renamed from: j, reason: collision with root package name */
        public int f33922j;

        /* renamed from: k, reason: collision with root package name */
        public float f33923k;

        /* renamed from: l, reason: collision with root package name */
        public float f33924l;

        /* renamed from: m, reason: collision with root package name */
        public float f33925m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f33926n;

        /* renamed from: o, reason: collision with root package name */
        public Path f33927o;

        /* renamed from: p, reason: collision with root package name */
        public float f33928p;

        /* renamed from: q, reason: collision with root package name */
        public float f33929q;

        /* renamed from: r, reason: collision with root package name */
        public int f33930r;

        /* renamed from: s, reason: collision with root package name */
        public int f33931s;

        /* renamed from: t, reason: collision with root package name */
        public int f33932t;
        public int u;

        public a() {
            Paint paint = new Paint();
            this.f33915b = paint;
            Paint paint2 = new Paint();
            this.f33916c = paint2;
            Paint paint3 = new Paint();
            this.f33917d = paint3;
            this.f33918e = 0.0f;
            this.f33919f = 0.0f;
            this.f33920g = 0.0f;
            this.h = 5.0f;
            this.f33928p = 1.0f;
            this.f33932t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public final void a(int i10) {
            this.f33922j = i10;
            this.u = this.f33921i[i10];
        }
    }

    public d(@NonNull Context context) {
        context.getClass();
        this.f33910c = context.getResources();
        a aVar = new a();
        this.f33908a = aVar;
        aVar.f33921i = f33907q;
        aVar.a(0);
        aVar.h = 2.5f;
        aVar.f33915b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new b(this, aVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f33905i);
        ofFloat.addListener(new c(this, aVar));
        this.f33911d = ofFloat;
    }

    public static void d(float f10, a aVar) {
        if (f10 > 0.75f) {
            float f11 = (f10 - 0.75f) / 0.25f;
            int[] iArr = aVar.f33921i;
            int i10 = aVar.f33922j;
            int i11 = iArr[i10];
            int i12 = iArr[(i10 + 1) % iArr.length];
            aVar.u = ((((i11 >> 24) & 255) + ((int) ((((i12 >> 24) & 255) - r1) * f11))) << 24) | ((((i11 >> 16) & 255) + ((int) ((((i12 >> 16) & 255) - r3) * f11))) << 16) | ((((i11 >> 8) & 255) + ((int) ((((i12 >> 8) & 255) - r4) * f11))) << 8) | ((i11 & 255) + ((int) (f11 * ((i12 & 255) - r2))));
            return;
        }
        aVar.u = aVar.f33921i[aVar.f33922j];
    }

    public final void a(float f10, a aVar, boolean z10) {
        float interpolation;
        float f11;
        if (this.f33913f) {
            d(f10, aVar);
            float floor = (float) (Math.floor(aVar.f33925m / 0.8f) + 1.0d);
            float f12 = aVar.f33923k;
            float f13 = aVar.f33924l;
            aVar.f33918e = (((f13 - 0.01f) - f12) * f10) + f12;
            aVar.f33919f = f13;
            float f14 = aVar.f33925m;
            aVar.f33920g = androidx.activity.b.a(floor, f14, f10, f14);
            return;
        }
        if (f10 != 1.0f || z10) {
            float f15 = aVar.f33925m;
            u1.b bVar = f33906p;
            if (f10 < 0.5f) {
                interpolation = aVar.f33923k;
                f11 = (bVar.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f16 = aVar.f33923k + 0.79f;
                interpolation = f16 - (((1.0f - bVar.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f11 = f16;
            }
            float f17 = (0.20999998f * f10) + f15;
            float f18 = (f10 + this.f33912e) * 216.0f;
            aVar.f33918e = interpolation;
            aVar.f33919f = f11;
            aVar.f33920g = f17;
            this.f33909b = f18;
        }
    }

    public final void b(float f10, float f11, float f12, float f13) {
        float f14 = this.f33910c.getDisplayMetrics().density;
        float f15 = f11 * f14;
        a aVar = this.f33908a;
        aVar.h = f15;
        aVar.f33915b.setStrokeWidth(f15);
        aVar.f33929q = f10 * f14;
        aVar.a(0);
        aVar.f33930r = (int) (f12 * f14);
        aVar.f33931s = (int) (f13 * f14);
    }

    public final void c(int i10) {
        if (i10 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f33909b, bounds.exactCenterX(), bounds.exactCenterY());
        a aVar = this.f33908a;
        RectF rectF = aVar.f33914a;
        float f10 = aVar.f33929q;
        float f11 = (aVar.h / 2.0f) + f10;
        if (f10 <= 0.0f) {
            f11 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f33930r * aVar.f33928p) / 2.0f, aVar.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f11, bounds.centerY() - f11, bounds.centerX() + f11, bounds.centerY() + f11);
        float f12 = aVar.f33918e;
        float f13 = aVar.f33920g;
        float f14 = (f12 + f13) * 360.0f;
        float f15 = ((aVar.f33919f + f13) * 360.0f) - f14;
        Paint paint = aVar.f33915b;
        paint.setColor(aVar.u);
        paint.setAlpha(aVar.f33932t);
        float f16 = aVar.h / 2.0f;
        rectF.inset(f16, f16);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.f33917d);
        float f17 = -f16;
        rectF.inset(f17, f17);
        canvas.drawArc(rectF, f14, f15, false, paint);
        if (aVar.f33926n) {
            Path path = aVar.f33927o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f33927o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f18 = (aVar.f33930r * aVar.f33928p) / 2.0f;
            aVar.f33927o.moveTo(0.0f, 0.0f);
            aVar.f33927o.lineTo(aVar.f33930r * aVar.f33928p, 0.0f);
            Path path3 = aVar.f33927o;
            float f19 = aVar.f33930r;
            float f20 = aVar.f33928p;
            path3.lineTo((f19 * f20) / 2.0f, aVar.f33931s * f20);
            aVar.f33927o.offset((rectF.centerX() + min) - f18, (aVar.h / 2.0f) + rectF.centerY());
            aVar.f33927o.close();
            Paint paint2 = aVar.f33916c;
            paint2.setColor(aVar.u);
            paint2.setAlpha(aVar.f33932t);
            canvas.save();
            canvas.rotate(f14 + f15, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f33927o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f33908a.f33932t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f33911d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f33908a.f33932t = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f33908a.f33915b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f33911d.cancel();
        a aVar = this.f33908a;
        float f10 = aVar.f33918e;
        aVar.f33923k = f10;
        float f11 = aVar.f33919f;
        aVar.f33924l = f11;
        aVar.f33925m = aVar.f33920g;
        if (f11 != f10) {
            this.f33913f = true;
            this.f33911d.setDuration(666L);
            this.f33911d.start();
            return;
        }
        aVar.a(0);
        aVar.f33923k = 0.0f;
        aVar.f33924l = 0.0f;
        aVar.f33925m = 0.0f;
        aVar.f33918e = 0.0f;
        aVar.f33919f = 0.0f;
        aVar.f33920g = 0.0f;
        this.f33911d.setDuration(1332L);
        this.f33911d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f33911d.cancel();
        this.f33909b = 0.0f;
        a aVar = this.f33908a;
        if (aVar.f33926n) {
            aVar.f33926n = false;
        }
        aVar.a(0);
        aVar.f33923k = 0.0f;
        aVar.f33924l = 0.0f;
        aVar.f33925m = 0.0f;
        aVar.f33918e = 0.0f;
        aVar.f33919f = 0.0f;
        aVar.f33920g = 0.0f;
        invalidateSelf();
    }
}
