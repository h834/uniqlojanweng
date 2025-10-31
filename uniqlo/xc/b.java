package xc;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import bd.a;
import java.util.WeakHashMap;
import t0.f;
import v0.e0;
import v0.p0;
import xc.h;

/* compiled from: CollapsingTextHelper.java */
/* loaded from: classes2.dex */
public final class b {
    public Typeface A;
    public Typeface B;
    public Typeface C;
    public bd.a D;
    public bd.a E;
    public CharSequence G;
    public CharSequence H;
    public boolean I;
    public Bitmap K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public int Q;
    public int[] R;
    public boolean S;

    @NonNull
    public final TextPaint T;

    @NonNull
    public final TextPaint U;
    public TimeInterpolator V;
    public TimeInterpolator W;
    public float X;
    public float Y;
    public float Z;

    /* renamed from: a, reason: collision with root package name */
    public final View f35247a;

    /* renamed from: a0, reason: collision with root package name */
    public ColorStateList f35248a0;

    /* renamed from: b, reason: collision with root package name */
    public float f35249b;

    /* renamed from: b0, reason: collision with root package name */
    public float f35250b0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f35251c;

    /* renamed from: c0, reason: collision with root package name */
    public float f35252c0;

    /* renamed from: d, reason: collision with root package name */
    public float f35253d;

    /* renamed from: d0, reason: collision with root package name */
    public float f35254d0;

    /* renamed from: e, reason: collision with root package name */
    public float f35255e;
    public ColorStateList e0;

    /* renamed from: f, reason: collision with root package name */
    public int f35256f;

    /* renamed from: f0, reason: collision with root package name */
    public float f35257f0;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final Rect f35258g;
    public float g0;

    @NonNull
    public final Rect h;

    /* renamed from: h0, reason: collision with root package name */
    public float f35259h0;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public final RectF f35260i;

    /* renamed from: i0, reason: collision with root package name */
    public StaticLayout f35261i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f35263j0;

    /* renamed from: k0, reason: collision with root package name */
    public float f35265k0;

    /* renamed from: l0, reason: collision with root package name */
    public float f35267l0;

    /* renamed from: m0, reason: collision with root package name */
    public CharSequence f35269m0;

    /* renamed from: n, reason: collision with root package name */
    public ColorStateList f35270n;

    /* renamed from: o, reason: collision with root package name */
    public ColorStateList f35272o;

    /* renamed from: p, reason: collision with root package name */
    public int f35274p;

    /* renamed from: q, reason: collision with root package name */
    public float f35276q;

    /* renamed from: r, reason: collision with root package name */
    public float f35278r;

    /* renamed from: s, reason: collision with root package name */
    public float f35279s;

    /* renamed from: t, reason: collision with root package name */
    public float f35280t;
    public float u;

    /* renamed from: v, reason: collision with root package name */
    public float f35281v;

    /* renamed from: w, reason: collision with root package name */
    public Typeface f35282w;

    /* renamed from: x, reason: collision with root package name */
    public Typeface f35283x;

    /* renamed from: y, reason: collision with root package name */
    public Typeface f35284y;

    /* renamed from: z, reason: collision with root package name */
    public Typeface f35285z;

    /* renamed from: j, reason: collision with root package name */
    public int f35262j = 16;

    /* renamed from: k, reason: collision with root package name */
    public int f35264k = 16;

    /* renamed from: l, reason: collision with root package name */
    public float f35266l = 15.0f;

    /* renamed from: m, reason: collision with root package name */
    public float f35268m = 15.0f;
    public TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    public boolean J = true;

    /* renamed from: n0, reason: collision with root package name */
    public int f35271n0 = 1;

    /* renamed from: o0, reason: collision with root package name */
    public float f35273o0 = 0.0f;

    /* renamed from: p0, reason: collision with root package name */
    public float f35275p0 = 1.0f;

    /* renamed from: q0, reason: collision with root package name */
    public int f35277q0 = 1;

    /* compiled from: CollapsingTextHelper.java */
    /* loaded from: classes2.dex */
    public class a implements a.InterfaceC0074a {
        public a() {
        }

        @Override // bd.a.InterfaceC0074a
        public final void a(Typeface typeface) {
            b bVar = b.this;
            if (bVar.m(typeface)) {
                bVar.i(false);
            }
        }
    }

    /* compiled from: CollapsingTextHelper.java */
    /* renamed from: xc.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0512b implements a.InterfaceC0074a {
        public C0512b() {
        }

        @Override // bd.a.InterfaceC0074a
        public final void a(Typeface typeface) {
            b bVar = b.this;
            if (bVar.o(typeface)) {
                bVar.i(false);
            }
        }
    }

    public b(View view) {
        this.f35247a = view;
        TextPaint textPaint = new TextPaint(129);
        this.T = textPaint;
        this.U = new TextPaint(textPaint);
        this.h = new Rect();
        this.f35258g = new Rect();
        this.f35260i = new RectF();
        float f10 = this.f35253d;
        this.f35255e = androidx.activity.b.a(1.0f, f10, 0.5f, f10);
        h(view.getContext().getResources().getConfiguration());
    }

    public static int a(float f10, int i10, int i11) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i11) * f10) + (Color.alpha(i10) * f11)), Math.round((Color.red(i11) * f10) + (Color.red(i10) * f11)), Math.round((Color.green(i11) * f10) + (Color.green(i10) * f11)), Math.round((Color.blue(i11) * f10) + (Color.blue(i10) * f11)));
    }

    public static float g(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        LinearInterpolator linearInterpolator = ec.a.f12767a;
        return androidx.activity.b.a(f11, f10, f12, f10);
    }

    public final boolean b(@NonNull CharSequence charSequence) {
        f.d dVar;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        boolean z10 = true;
        if (e0.e.d(this.f35247a) != 1) {
            z10 = false;
        }
        if (this.J) {
            if (z10) {
                dVar = t0.f.f31399d;
            } else {
                dVar = t0.f.f31398c;
            }
            return dVar.b(charSequence, charSequence.length());
        }
        return z10;
    }

    public final void c(float f10, boolean z10) {
        boolean z11;
        boolean z12;
        float f11;
        float f12;
        Typeface typeface;
        boolean z13;
        boolean z14;
        StaticLayout staticLayout;
        Layout.Alignment alignment;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        if (this.G == null) {
            return;
        }
        float width = this.h.width();
        float width2 = this.f35258g.width();
        if (Math.abs(f10 - 1.0f) < 1.0E-5f) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            f11 = this.f35268m;
            f12 = this.f35257f0;
            this.L = 1.0f;
            typeface = this.f35282w;
        } else {
            float f13 = this.f35266l;
            float f14 = this.g0;
            Typeface typeface2 = this.f35285z;
            if (Math.abs(f10 - 0.0f) < 1.0E-5f) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                this.L = 1.0f;
            } else {
                this.L = g(this.f35266l, this.f35268m, f10, this.W) / this.f35266l;
            }
            float f15 = this.f35268m / this.f35266l;
            float f16 = width2 * f15;
            if (!z10 && !this.f35251c && f16 > width) {
                width = Math.min(width / f15, width2);
            } else {
                width = width2;
            }
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        TextPaint textPaint = this.T;
        if (width > 0.0f) {
            if (this.M != f11) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (this.f35259h0 != f12) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (this.C != typeface) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (this.f35261i0 != null && width != r9.getWidth()) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (!z15 && !z16 && !z18 && !z17 && !this.S) {
                z19 = false;
            } else {
                z19 = true;
            }
            this.M = f11;
            this.f35259h0 = f12;
            this.C = typeface;
            this.S = false;
            if (this.L != 1.0f) {
                z20 = true;
            } else {
                z20 = false;
            }
            textPaint.setLinearText(z20);
            z13 = z19;
        } else {
            z13 = false;
        }
        if (this.H == null || z13) {
            textPaint.setTextSize(this.M);
            textPaint.setTypeface(this.C);
            textPaint.setLetterSpacing(this.f35259h0);
            boolean b9 = b(this.G);
            this.I = b9;
            int i10 = this.f35271n0;
            if (i10 > 1 && (!b9 || this.f35251c)) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (!z14) {
                i10 = 1;
            }
            try {
                if (i10 == 1) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                } else {
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.f35262j, b9 ? 1 : 0) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            if (this.I) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            } else {
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                            }
                        } else if (this.I) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        }
                    } else {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                }
                h hVar = new h(this.G, textPaint, (int) width);
                hVar.f35311l = this.F;
                hVar.f35310k = b9;
                hVar.f35305e = alignment;
                hVar.f35309j = false;
                hVar.f35306f = i10;
                float f17 = this.f35273o0;
                float f18 = this.f35275p0;
                hVar.f35307g = f17;
                hVar.h = f18;
                hVar.f35308i = this.f35277q0;
                staticLayout = hVar.a();
            } catch (h.a e10) {
                Log.e("CollapsingTextHelper", e10.getCause().getMessage(), e10);
                staticLayout = null;
            }
            staticLayout.getClass();
            this.f35261i0 = staticLayout;
            this.H = staticLayout.getText();
        }
    }

    public final void d(@NonNull Canvas canvas) {
        int save = canvas.save();
        if (this.H != null) {
            RectF rectF = this.f35260i;
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                TextPaint textPaint = this.T;
                textPaint.setTextSize(this.M);
                float f10 = this.u;
                float f11 = this.f35281v;
                float f12 = this.L;
                if (f12 != 1.0f && !this.f35251c) {
                    canvas.scale(f12, f12, f10, f11);
                }
                boolean z10 = true;
                if (this.f35271n0 <= 1 || (this.I && !this.f35251c)) {
                    z10 = false;
                }
                if (z10 && (!this.f35251c || this.f35249b > this.f35255e)) {
                    float lineStart = this.u - this.f35261i0.getLineStart(0);
                    int alpha = textPaint.getAlpha();
                    canvas.translate(lineStart, f11);
                    if (!this.f35251c) {
                        textPaint.setAlpha((int) (this.f35267l0 * alpha));
                        if (Build.VERSION.SDK_INT >= 31) {
                            float f13 = this.N;
                            float f14 = this.O;
                            float f15 = this.P;
                            int i10 = this.Q;
                            textPaint.setShadowLayer(f13, f14, f15, m0.a.c(i10, (Color.alpha(i10) * textPaint.getAlpha()) / 255));
                        }
                        this.f35261i0.draw(canvas);
                    }
                    if (!this.f35251c) {
                        textPaint.setAlpha((int) (this.f35265k0 * alpha));
                    }
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 31) {
                        float f16 = this.N;
                        float f17 = this.O;
                        float f18 = this.P;
                        int i12 = this.Q;
                        textPaint.setShadowLayer(f16, f17, f18, m0.a.c(i12, (Color.alpha(i12) * textPaint.getAlpha()) / 255));
                    }
                    int lineBaseline = this.f35261i0.getLineBaseline(0);
                    CharSequence charSequence = this.f35269m0;
                    float f19 = lineBaseline;
                    canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f19, textPaint);
                    if (i11 >= 31) {
                        textPaint.setShadowLayer(this.N, this.O, this.P, this.Q);
                    }
                    if (!this.f35251c) {
                        String trim = this.f35269m0.toString().trim();
                        if (trim.endsWith("…")) {
                            trim = trim.substring(0, trim.length() - 1);
                        }
                        String str = trim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(this.f35261i0.getLineEnd(0), str.length()), 0.0f, f19, (Paint) textPaint);
                    }
                } else {
                    canvas.translate(f10, f11);
                    this.f35261i0.draw(canvas);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    public final float e() {
        TextPaint textPaint = this.U;
        textPaint.setTextSize(this.f35268m);
        textPaint.setTypeface(this.f35282w);
        textPaint.setLetterSpacing(this.f35257f0);
        return -textPaint.ascent();
    }

    public final int f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.R;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    public final void h(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f35284y;
            if (typeface != null) {
                this.f35283x = bd.g.a(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = bd.g.a(configuration, typeface2);
            }
            Typeface typeface3 = this.f35283x;
            if (typeface3 == null) {
                typeface3 = this.f35284y;
            }
            this.f35282w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.f35285z = typeface4;
            i(true);
        }
    }

    public final void i(boolean z10) {
        float f10;
        float f11;
        int i10;
        float f12;
        float a10;
        StaticLayout staticLayout;
        View view = this.f35247a;
        if ((view.getHeight() > 0 && view.getWidth() > 0) || z10) {
            c(1.0f, z10);
            CharSequence charSequence = this.H;
            TextPaint textPaint = this.T;
            if (charSequence != null && (staticLayout = this.f35261i0) != null) {
                this.f35269m0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.F);
            }
            CharSequence charSequence2 = this.f35269m0;
            if (charSequence2 != null) {
                this.f35263j0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
            } else {
                this.f35263j0 = 0.0f;
            }
            int absoluteGravity = Gravity.getAbsoluteGravity(this.f35264k, this.I ? 1 : 0);
            int i11 = absoluteGravity & 112;
            Rect rect = this.h;
            if (i11 != 48) {
                if (i11 != 80) {
                    this.f35278r = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
                } else {
                    this.f35278r = textPaint.ascent() + rect.bottom;
                }
            } else {
                this.f35278r = rect.top;
            }
            int i12 = absoluteGravity & 8388615;
            if (i12 != 1) {
                if (i12 != 5) {
                    this.f35280t = rect.left;
                } else {
                    this.f35280t = rect.right - this.f35263j0;
                }
            } else {
                this.f35280t = rect.centerX() - (this.f35263j0 / 2.0f);
            }
            c(0.0f, z10);
            StaticLayout staticLayout2 = this.f35261i0;
            if (staticLayout2 != null) {
                f10 = staticLayout2.getHeight();
            } else {
                f10 = 0.0f;
            }
            StaticLayout staticLayout3 = this.f35261i0;
            if (staticLayout3 != null && this.f35271n0 > 1) {
                f11 = staticLayout3.getWidth();
            } else {
                CharSequence charSequence3 = this.H;
                if (charSequence3 != null) {
                    f11 = textPaint.measureText(charSequence3, 0, charSequence3.length());
                } else {
                    f11 = 0.0f;
                }
            }
            StaticLayout staticLayout4 = this.f35261i0;
            if (staticLayout4 != null) {
                i10 = staticLayout4.getLineCount();
            } else {
                i10 = 0;
            }
            this.f35274p = i10;
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f35262j, this.I ? 1 : 0);
            int i13 = absoluteGravity2 & 112;
            Rect rect2 = this.f35258g;
            if (i13 != 48) {
                if (i13 != 80) {
                    this.f35276q = rect2.centerY() - (f10 / 2.0f);
                } else {
                    this.f35276q = textPaint.descent() + (rect2.bottom - f10);
                }
            } else {
                this.f35276q = rect2.top;
            }
            int i14 = absoluteGravity2 & 8388615;
            if (i14 != 1) {
                if (i14 != 5) {
                    this.f35279s = rect2.left;
                } else {
                    this.f35279s = rect2.right - f11;
                }
            } else {
                this.f35279s = rect2.centerX() - (f11 / 2.0f);
            }
            Bitmap bitmap = this.K;
            if (bitmap != null) {
                bitmap.recycle();
                this.K = null;
            }
            q(this.f35249b);
            float f13 = this.f35249b;
            boolean z11 = this.f35251c;
            RectF rectF = this.f35260i;
            if (z11) {
                if (f13 < this.f35255e) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = g(rect2.left, rect.left, f13, this.V);
                rectF.top = g(this.f35276q, this.f35278r, f13, this.V);
                rectF.right = g(rect2.right, rect.right, f13, this.V);
                rectF.bottom = g(rect2.bottom, rect.bottom, f13, this.V);
            }
            if (this.f35251c) {
                if (f13 < this.f35255e) {
                    this.u = this.f35279s;
                    this.f35281v = this.f35276q;
                    q(0.0f);
                    f12 = 0.0f;
                } else {
                    this.u = this.f35280t;
                    this.f35281v = this.f35278r - Math.max(0, this.f35256f);
                    q(1.0f);
                    f12 = 1.0f;
                }
            } else {
                this.u = g(this.f35279s, this.f35280t, f13, this.V);
                this.f35281v = g(this.f35276q, this.f35278r, f13, this.V);
                q(f13);
                f12 = f13;
            }
            u1.b bVar = ec.a.f12768b;
            this.f35265k0 = 1.0f - g(0.0f, 1.0f, 1.0f - f13, bVar);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(view);
            this.f35267l0 = g(1.0f, 0.0f, f13, bVar);
            e0.d.k(view);
            ColorStateList colorStateList = this.f35272o;
            ColorStateList colorStateList2 = this.f35270n;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f12, f(colorStateList2), f(this.f35272o)));
            } else {
                textPaint.setColor(f(colorStateList));
            }
            float f14 = this.f35257f0;
            float f15 = this.g0;
            if (f14 != f15) {
                textPaint.setLetterSpacing(g(f15, f14, f13, bVar));
            } else {
                textPaint.setLetterSpacing(f14);
            }
            this.N = g(this.f35250b0, this.X, f13, null);
            this.O = g(this.f35252c0, this.Y, f13, null);
            this.P = g(this.f35254d0, this.Z, f13, null);
            int a11 = a(f13, f(this.e0), f(this.f35248a0));
            this.Q = a11;
            textPaint.setShadowLayer(this.N, this.O, this.P, a11);
            if (this.f35251c) {
                int alpha = textPaint.getAlpha();
                float f16 = this.f35255e;
                if (f13 <= f16) {
                    a10 = ec.a.a(1.0f, 0.0f, this.f35253d, f16, f13);
                } else {
                    a10 = ec.a.a(0.0f, 1.0f, f16, 1.0f, f13);
                }
                textPaint.setAlpha((int) (a10 * alpha));
            }
            e0.d.k(view);
        }
    }

    public final void j(ColorStateList colorStateList) {
        if (this.f35272o != colorStateList || this.f35270n != colorStateList) {
            this.f35272o = colorStateList;
            this.f35270n = colorStateList;
            i(false);
        }
    }

    public final void k(int i10) {
        View view = this.f35247a;
        bd.d dVar = new bd.d(view.getContext(), i10);
        ColorStateList colorStateList = dVar.f6715j;
        if (colorStateList != null) {
            this.f35272o = colorStateList;
        }
        float f10 = dVar.f6716k;
        if (f10 != 0.0f) {
            this.f35268m = f10;
        }
        ColorStateList colorStateList2 = dVar.f6707a;
        if (colorStateList2 != null) {
            this.f35248a0 = colorStateList2;
        }
        this.Y = dVar.f6711e;
        this.Z = dVar.f6712f;
        this.X = dVar.f6713g;
        this.f35257f0 = dVar.f6714i;
        bd.a aVar = this.E;
        if (aVar != null) {
            aVar.f6706d = true;
        }
        a aVar2 = new a();
        dVar.a();
        this.E = new bd.a(aVar2, dVar.f6719n);
        dVar.c(view.getContext(), this.E);
        i(false);
    }

    public final void l(int i10) {
        if (this.f35264k != i10) {
            this.f35264k = i10;
            i(false);
        }
    }

    public final boolean m(Typeface typeface) {
        bd.a aVar = this.E;
        if (aVar != null) {
            aVar.f6706d = true;
        }
        if (this.f35284y != typeface) {
            this.f35284y = typeface;
            Typeface a10 = bd.g.a(this.f35247a.getContext().getResources().getConfiguration(), typeface);
            this.f35283x = a10;
            if (a10 == null) {
                a10 = this.f35284y;
            }
            this.f35282w = a10;
            return true;
        }
        return false;
    }

    public final void n(int i10) {
        View view = this.f35247a;
        bd.d dVar = new bd.d(view.getContext(), i10);
        ColorStateList colorStateList = dVar.f6715j;
        if (colorStateList != null) {
            this.f35270n = colorStateList;
        }
        float f10 = dVar.f6716k;
        if (f10 != 0.0f) {
            this.f35266l = f10;
        }
        ColorStateList colorStateList2 = dVar.f6707a;
        if (colorStateList2 != null) {
            this.e0 = colorStateList2;
        }
        this.f35252c0 = dVar.f6711e;
        this.f35254d0 = dVar.f6712f;
        this.f35250b0 = dVar.f6713g;
        this.g0 = dVar.f6714i;
        bd.a aVar = this.D;
        if (aVar != null) {
            aVar.f6706d = true;
        }
        C0512b c0512b = new C0512b();
        dVar.a();
        this.D = new bd.a(c0512b, dVar.f6719n);
        dVar.c(view.getContext(), this.D);
        i(false);
    }

    public final boolean o(Typeface typeface) {
        bd.a aVar = this.D;
        if (aVar != null) {
            aVar.f6706d = true;
        }
        if (this.B != typeface) {
            this.B = typeface;
            Typeface a10 = bd.g.a(this.f35247a.getContext().getResources().getConfiguration(), typeface);
            this.A = a10;
            if (a10 == null) {
                a10 = this.B;
            }
            this.f35285z = a10;
            return true;
        }
        return false;
    }

    public final void p(float f10) {
        float f11;
        float a10;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        } else if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f10 != this.f35249b) {
            this.f35249b = f10;
            boolean z10 = this.f35251c;
            RectF rectF = this.f35260i;
            Rect rect = this.h;
            Rect rect2 = this.f35258g;
            if (z10) {
                if (f10 < this.f35255e) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = g(rect2.left, rect.left, f10, this.V);
                rectF.top = g(this.f35276q, this.f35278r, f10, this.V);
                rectF.right = g(rect2.right, rect.right, f10, this.V);
                rectF.bottom = g(rect2.bottom, rect.bottom, f10, this.V);
            }
            if (this.f35251c) {
                if (f10 < this.f35255e) {
                    this.u = this.f35279s;
                    this.f35281v = this.f35276q;
                    q(0.0f);
                    f11 = 0.0f;
                } else {
                    this.u = this.f35280t;
                    this.f35281v = this.f35278r - Math.max(0, this.f35256f);
                    q(1.0f);
                    f11 = 1.0f;
                }
            } else {
                this.u = g(this.f35279s, this.f35280t, f10, this.V);
                this.f35281v = g(this.f35276q, this.f35278r, f10, this.V);
                q(f10);
                f11 = f10;
            }
            u1.b bVar = ec.a.f12768b;
            this.f35265k0 = 1.0f - g(0.0f, 1.0f, 1.0f - f10, bVar);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            View view = this.f35247a;
            e0.d.k(view);
            this.f35267l0 = g(1.0f, 0.0f, f10, bVar);
            e0.d.k(view);
            ColorStateList colorStateList = this.f35272o;
            ColorStateList colorStateList2 = this.f35270n;
            TextPaint textPaint = this.T;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f11, f(colorStateList2), f(this.f35272o)));
            } else {
                textPaint.setColor(f(colorStateList));
            }
            float f12 = this.f35257f0;
            float f13 = this.g0;
            if (f12 != f13) {
                textPaint.setLetterSpacing(g(f13, f12, f10, bVar));
            } else {
                textPaint.setLetterSpacing(f12);
            }
            this.N = g(this.f35250b0, this.X, f10, null);
            this.O = g(this.f35252c0, this.Y, f10, null);
            this.P = g(this.f35254d0, this.Z, f10, null);
            int a11 = a(f10, f(this.e0), f(this.f35248a0));
            this.Q = a11;
            textPaint.setShadowLayer(this.N, this.O, this.P, a11);
            if (this.f35251c) {
                int alpha = textPaint.getAlpha();
                float f14 = this.f35255e;
                if (f10 <= f14) {
                    a10 = ec.a.a(1.0f, 0.0f, this.f35253d, f14, f10);
                } else {
                    a10 = ec.a.a(0.0f, 1.0f, f14, 1.0f, f10);
                }
                textPaint.setAlpha((int) (a10 * alpha));
            }
            e0.d.k(view);
        }
    }

    public final void q(float f10) {
        c(f10, false);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.k(this.f35247a);
    }

    public final boolean r(int[] iArr) {
        ColorStateList colorStateList;
        boolean z10;
        this.R = iArr;
        ColorStateList colorStateList2 = this.f35272o;
        if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f35270n) != null && colorStateList.isStateful())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        i(false);
        return true;
    }
}
