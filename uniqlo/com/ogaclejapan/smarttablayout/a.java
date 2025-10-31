package com.ogaclejapan.smarttablayout;

import ag.x;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import mp.t;
import yi.a;
import yi.b;

/* compiled from: SmartTabStrip.java */
/* loaded from: classes2.dex */
public final class a extends LinearLayout {
    public final boolean A;
    public int B;
    public int C;
    public float D;
    public yi.a E;
    public SmartTabLayout.f F;

    /* renamed from: a, reason: collision with root package name */
    public final int f10582a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10583b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10584c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10585d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f10586e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f10587f;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f10588i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f10589p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f10590q;

    /* renamed from: r, reason: collision with root package name */
    public final int f10591r;

    /* renamed from: s, reason: collision with root package name */
    public final int f10592s;

    /* renamed from: t, reason: collision with root package name */
    public final int f10593t;
    public final float u;

    /* renamed from: v, reason: collision with root package name */
    public final Paint f10594v;

    /* renamed from: w, reason: collision with root package name */
    public final int f10595w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f10596x;

    /* renamed from: y, reason: collision with root package name */
    public final float f10597y;

    /* renamed from: z, reason: collision with root package name */
    public final C0134a f10598z;

    /* compiled from: SmartTabStrip.java */
    /* renamed from: com.ogaclejapan.smarttablayout.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0134a implements SmartTabLayout.f {

        /* renamed from: a, reason: collision with root package name */
        public int[] f10599a;

        /* renamed from: b, reason: collision with root package name */
        public int[] f10600b;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context);
        int[] intArray;
        int i10;
        int[] intArray2;
        yi.a aVar;
        this.f10587f = new RectF();
        setWillNotDraw(false);
        float f10 = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorForeground, typedValue, true);
        int i11 = typedValue.data;
        float f11 = 0.0f * f10;
        int b9 = b((byte) 38, i11);
        int i12 = (int) f11;
        int b10 = b((byte) 38, i11);
        int b11 = b((byte) 32, i11);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.C0);
        boolean z10 = obtainStyledAttributes.getBoolean(14, false);
        boolean z11 = obtainStyledAttributes.getBoolean(23, false);
        boolean z12 = obtainStyledAttributes.getBoolean(19, false);
        int i13 = obtainStyledAttributes.getInt(20, 0);
        int i14 = obtainStyledAttributes.getInt(18, 0);
        int color = obtainStyledAttributes.getColor(15, -13388315);
        int resourceId = obtainStyledAttributes.getResourceId(16, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(21, (int) (8.0f * f10));
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(22, -1);
        float dimension = obtainStyledAttributes.getDimension(17, f11);
        int color2 = obtainStyledAttributes.getColor(24, b9);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(25, i12);
        int color3 = obtainStyledAttributes.getColor(27, b10);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(28, (int) (2.0f * f10));
        int color4 = obtainStyledAttributes.getColor(10, b11);
        int resourceId2 = obtainStyledAttributes.getResourceId(11, -1);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(12, (int) (f10 * 1.0f));
        boolean z13 = obtainStyledAttributes.getBoolean(13, false);
        obtainStyledAttributes.recycle();
        if (resourceId == -1) {
            i10 = 1;
            intArray = new int[]{color};
        } else {
            intArray = getResources().getIntArray(resourceId);
            i10 = 1;
        }
        if (resourceId2 == -1) {
            intArray2 = new int[i10];
            intArray2[0] = color4;
        } else {
            intArray2 = getResources().getIntArray(resourceId2);
        }
        C0134a c0134a = new C0134a();
        this.f10598z = c0134a;
        c0134a.f10599a = intArray;
        c0134a.f10600b = intArray2;
        this.f10582a = dimensionPixelSize2;
        this.f10583b = color2;
        this.f10584c = dimensionPixelSize3;
        this.f10585d = color3;
        this.f10586e = new Paint(1);
        this.f10589p = z10;
        this.f10588i = z11;
        this.f10590q = z12;
        this.f10591r = dimensionPixelSize;
        this.f10592s = layoutDimension;
        this.f10594v = new Paint(1);
        this.u = dimension;
        this.f10593t = i14;
        this.f10597y = 0.5f;
        Paint paint = new Paint(1);
        this.f10596x = paint;
        paint.setStrokeWidth(dimensionPixelSize4);
        this.f10595w = dimensionPixelSize4;
        this.A = z13;
        if (i13 != 0) {
            if (i13 == 1) {
                aVar = yi.a.f37541b;
            } else {
                a.b bVar = yi.a.f37540a;
                throw new IllegalArgumentException(x.f("Unknown id: ", i13));
            }
        } else {
            aVar = yi.a.f37540a;
        }
        this.E = aVar;
    }

    public static int b(byte b9, int i10) {
        return Color.argb((int) b9, Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0251 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        SmartTabLayout.f fVar;
        boolean z10;
        Paint paint;
        int i10;
        int i11;
        SmartTabLayout.f fVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        char c10;
        int i16;
        float f11;
        float f12;
        int i17;
        Paint paint2;
        int i18;
        float f13;
        int i19;
        float f14;
        float f15;
        float f16;
        float f17;
        int i20;
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        SmartTabLayout.f fVar3 = this.F;
        C0134a c0134a = this.f10598z;
        if (fVar3 != null) {
            fVar = fVar3;
        } else {
            fVar = c0134a;
        }
        boolean f18 = b.f(this);
        int i21 = this.f10585d;
        int i22 = this.f10584c;
        int i23 = this.f10583b;
        int i24 = this.f10582a;
        Paint paint3 = this.f10586e;
        boolean z11 = this.f10590q;
        if (z11) {
            if (i24 <= 0) {
                z10 = z11;
                paint = paint3;
                i10 = i24;
                i11 = i23;
                fVar2 = c0134a;
                i20 = 0;
            } else {
                paint3.setColor(i23);
                z10 = z11;
                fVar2 = c0134a;
                i20 = 0;
                paint = paint3;
                i10 = i24;
                i11 = i23;
                canvas.drawRect(0, 0.0f, width, i24, paint);
            }
            if (i22 > 0) {
                Paint paint4 = paint;
                paint4.setColor(i21);
                canvas.drawRect(i20, height - i22, width, height, paint4);
            }
        } else {
            z10 = z11;
            paint = paint3;
            i10 = i24;
            i11 = i23;
            fVar2 = c0134a;
        }
        float f19 = 0.0f;
        if (childCount > 0) {
            View childAt = getChildAt(this.C);
            boolean z12 = this.f10588i;
            int d5 = b.d(childAt, z12);
            int a10 = b.a(childAt, z12);
            if (f18) {
                i18 = d5;
            } else {
                i18 = a10;
                a10 = d5;
            }
            int i25 = this.C;
            C0134a c0134a2 = (C0134a) fVar;
            int[] iArr = c0134a2.f10599a;
            int i26 = iArr[i25 % iArr.length];
            int i27 = this.f10591r;
            i12 = childCount;
            float f20 = i27;
            i13 = i21;
            if (this.D > 0.0f && i25 < getChildCount() - 1) {
                int i28 = this.C + 1;
                int[] iArr2 = c0134a2.f10599a;
                if (i26 != iArr2[i28 % iArr2.length]) {
                    float f21 = this.D;
                    float f22 = 1.0f - f21;
                    i14 = i22;
                    i26 = Color.rgb((int) ((Color.red(i26) * f22) + (Color.red(r6) * f21)), (int) ((Color.green(i26) * f22) + (Color.green(r6) * f21)), (int) ((Color.blue(i26) * f22) + (Color.blue(r6) * f21)));
                } else {
                    i14 = i22;
                }
                float a11 = this.E.a(this.D);
                float b9 = this.E.b(this.D);
                float c11 = this.E.c(this.D);
                View childAt2 = getChildAt(this.C + 1);
                int d10 = b.d(childAt2, z12);
                int a12 = b.a(childAt2, z12);
                if (f18) {
                    f10 = 1.0f;
                    a10 = (int) (((1.0f - b9) * a10) + (a12 * b9));
                    f16 = d10 * a11;
                    f17 = 1.0f - a11;
                } else {
                    f10 = 1.0f;
                    a10 = (int) (((1.0f - a11) * a10) + (d10 * a11));
                    f16 = a12 * b9;
                    f17 = 1.0f - b9;
                }
                i18 = (int) ((f17 * i18) + f16);
                f13 = c11 * f20;
            } else {
                i14 = i22;
                f10 = 1.0f;
                f13 = f20;
            }
            if (i27 > 0 && (i19 = this.f10592s) != 0) {
                int i29 = this.f10593t;
                if (i29 != 1) {
                    i15 = 2;
                    if (i29 != 2) {
                        f14 = height - (f20 / 2.0f);
                        float f23 = f13 / 2.0f;
                        float f24 = f14 - f23;
                        float f25 = f14 + f23;
                        Paint paint5 = this.f10594v;
                        paint5.setColor(i26);
                        RectF rectF = this.f10587f;
                        c10 = 65535;
                        if (i19 != -1) {
                            rectF.set(a10, f24, i18, f25);
                        } else {
                            float abs = (Math.abs(a10 - i18) - i19) / 2.0f;
                            rectF.set(a10 + abs, f24, i18 - abs, f25);
                        }
                        f15 = this.u;
                        f19 = 0.0f;
                        if (f15 <= 0.0f) {
                            canvas.drawRoundRect(rectF, f15, f15, paint5);
                        } else {
                            canvas.drawRect(rectF, paint5);
                        }
                        if (!z10) {
                            int i30 = i10;
                            if (i30 <= 0) {
                                i16 = i15;
                                f11 = f10;
                                paint2 = paint;
                                f12 = f19;
                            } else {
                                paint2 = paint;
                                paint2.setColor(i11);
                                f11 = f10;
                                f12 = f19;
                                i16 = i15;
                                canvas.drawRect(0, 0.0f, width, i30, paint2);
                            }
                            int width2 = getWidth();
                            if (i14 > 0) {
                                paint2.setColor(i13);
                                canvas.drawRect(0, height - i14, width2, height, paint2);
                            }
                        } else {
                            i16 = i15;
                            f11 = f10;
                            f12 = f19;
                        }
                        if (this.f10595w > 0) {
                            int min = (int) (Math.min(Math.max(f12, this.f10597y), f11) * height);
                            SmartTabLayout.f fVar4 = this.F;
                            if (fVar4 != null) {
                                fVar2 = fVar4;
                            }
                            int i31 = (height - min) / i16;
                            int i32 = min + i31;
                            boolean f26 = b.f(this);
                            for (int i33 = 0; i33 < i12 - 1; i33++) {
                                View childAt3 = getChildAt(i33);
                                int a13 = b.a(childAt3, false);
                                int b10 = b.b(childAt3);
                                if (f26) {
                                    i17 = a13 - b10;
                                } else {
                                    i17 = a13 + b10;
                                }
                                Paint paint6 = this.f10596x;
                                int[] iArr3 = ((C0134a) fVar2).f10600b;
                                paint6.setColor(iArr3[i33 % iArr3.length]);
                                float f27 = i17;
                                canvas.drawLine(f27, i31, f27, i32, paint6);
                            }
                            return;
                        }
                        return;
                    }
                    f20 = height;
                } else {
                    i15 = 2;
                }
                f14 = f20 / 2.0f;
                float f232 = f13 / 2.0f;
                float f242 = f14 - f232;
                float f252 = f14 + f232;
                Paint paint52 = this.f10594v;
                paint52.setColor(i26);
                RectF rectF2 = this.f10587f;
                c10 = 65535;
                if (i19 != -1) {
                }
                f15 = this.u;
                f19 = 0.0f;
                if (f15 <= 0.0f) {
                }
                if (!z10) {
                }
                if (this.f10595w > 0) {
                }
            } else {
                f19 = 0.0f;
                i15 = 2;
            }
        } else {
            i12 = childCount;
            i13 = i21;
            i14 = i22;
            i15 = 2;
            f10 = 1.0f;
        }
        c10 = 65535;
        if (!z10) {
        }
        if (this.f10595w > 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.A) {
            a(canvas);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.A) {
            a(canvas);
        }
    }
}
