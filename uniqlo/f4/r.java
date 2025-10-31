package f4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: SubtitlePainter.java */
/* loaded from: classes.dex */
public final class r {
    public int A;
    public int B;
    public int C;
    public int D;
    public StaticLayout E;
    public StaticLayout F;
    public int G;
    public int H;
    public int I;
    public Rect J;

    /* renamed from: a, reason: collision with root package name */
    public final float f13565a;

    /* renamed from: b, reason: collision with root package name */
    public final float f13566b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13567c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13568d;

    /* renamed from: e, reason: collision with root package name */
    public final float f13569e;

    /* renamed from: f, reason: collision with root package name */
    public final TextPaint f13570f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f13571g;
    public final Paint h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f13572i;

    /* renamed from: j, reason: collision with root package name */
    public Layout.Alignment f13573j;

    /* renamed from: k, reason: collision with root package name */
    public Bitmap f13574k;

    /* renamed from: l, reason: collision with root package name */
    public float f13575l;

    /* renamed from: m, reason: collision with root package name */
    public int f13576m;

    /* renamed from: n, reason: collision with root package name */
    public int f13577n;

    /* renamed from: o, reason: collision with root package name */
    public float f13578o;

    /* renamed from: p, reason: collision with root package name */
    public int f13579p;

    /* renamed from: q, reason: collision with root package name */
    public float f13580q;

    /* renamed from: r, reason: collision with root package name */
    public float f13581r;

    /* renamed from: s, reason: collision with root package name */
    public int f13582s;

    /* renamed from: t, reason: collision with root package name */
    public int f13583t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f13584v;

    /* renamed from: w, reason: collision with root package name */
    public int f13585w;

    /* renamed from: x, reason: collision with root package name */
    public float f13586x;

    /* renamed from: y, reason: collision with root package name */
    public float f13587y;

    /* renamed from: z, reason: collision with root package name */
    public float f13588z;

    public r(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f13569e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f13568d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f13565a = round;
        this.f13566b = round;
        this.f13567c = round;
        TextPaint textPaint = new TextPaint();
        this.f13570f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f13571g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public final void a(Canvas canvas, boolean z10) {
        int i10;
        if (z10) {
            StaticLayout staticLayout = this.E;
            StaticLayout staticLayout2 = this.F;
            if (staticLayout != null && staticLayout2 != null) {
                int save = canvas.save();
                canvas.translate(this.G, this.H);
                if (Color.alpha(this.u) > 0) {
                    Paint paint = this.f13571g;
                    paint.setColor(this.u);
                    canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), paint);
                }
                int i11 = this.f13585w;
                TextPaint textPaint = this.f13570f;
                boolean z11 = true;
                if (i11 == 1) {
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStrokeWidth(this.f13565a);
                    textPaint.setColor(this.f13584v);
                    textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
                    staticLayout2.draw(canvas);
                } else {
                    float f10 = this.f13566b;
                    if (i11 == 2) {
                        float f11 = this.f13567c;
                        textPaint.setShadowLayer(f10, f11, f11, this.f13584v);
                    } else if (i11 == 3 || i11 == 4) {
                        if (i11 != 3) {
                            z11 = false;
                        }
                        int i12 = -1;
                        if (z11) {
                            i10 = -1;
                        } else {
                            i10 = this.f13584v;
                        }
                        if (z11) {
                            i12 = this.f13584v;
                        }
                        float f12 = f10 / 2.0f;
                        textPaint.setColor(this.f13582s);
                        textPaint.setStyle(Paint.Style.FILL);
                        float f13 = -f12;
                        textPaint.setShadowLayer(f10, f13, f13, i10);
                        staticLayout2.draw(canvas);
                        textPaint.setShadowLayer(f10, f12, f12, i12);
                    }
                }
                textPaint.setColor(this.f13582s);
                textPaint.setStyle(Paint.Style.FILL);
                staticLayout.draw(canvas);
                textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                canvas.restoreToCount(save);
                return;
            }
            return;
        }
        this.J.getClass();
        this.f13574k.getClass();
        canvas.drawBitmap(this.f13574k, (Rect) null, this.J, this.h);
    }
}
