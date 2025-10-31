package z4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.ArrayList;
import l0.k;
import m0.d;
import n0.a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: VectorDrawableCompat.java */
/* loaded from: classes.dex */
public final class g extends z4.f {

    /* renamed from: r, reason: collision with root package name */
    public static final PorterDuff.Mode f37984r = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    public C0544g f37985b;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f37986c;

    /* renamed from: d, reason: collision with root package name */
    public ColorFilter f37987d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f37988e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f37989f;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f37990i;

    /* renamed from: p, reason: collision with root package name */
    public final Matrix f37991p;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f37992q;

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class a extends e {
        public a() {
        }

        public a(a aVar) {
            super(aVar);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static abstract class d {
        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: z4.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0544g extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public int f38033a;

        /* renamed from: b, reason: collision with root package name */
        public f f38034b;

        /* renamed from: c, reason: collision with root package name */
        public ColorStateList f38035c;

        /* renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f38036d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f38037e;

        /* renamed from: f, reason: collision with root package name */
        public Bitmap f38038f;

        /* renamed from: g, reason: collision with root package name */
        public ColorStateList f38039g;
        public PorterDuff.Mode h;

        /* renamed from: i, reason: collision with root package name */
        public int f38040i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f38041j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f38042k;

        /* renamed from: l, reason: collision with root package name */
        public Paint f38043l;

        public C0544g(C0544g c0544g) {
            this.f38035c = null;
            this.f38036d = g.f37984r;
            if (c0544g != null) {
                this.f38033a = c0544g.f38033a;
                f fVar = new f(c0544g.f38034b);
                this.f38034b = fVar;
                if (c0544g.f38034b.f38023e != null) {
                    fVar.f38023e = new Paint(c0544g.f38034b.f38023e);
                }
                if (c0544g.f38034b.f38022d != null) {
                    this.f38034b.f38022d = new Paint(c0544g.f38034b.f38022d);
                }
                this.f38035c = c0544g.f38035c;
                this.f38036d = c0544g.f38036d;
                this.f38037e = c0544g.f38037e;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38033a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(Resources resources) {
            return new g(this);
        }

        public C0544g() {
            this.f38035c = null;
            this.f38036d = g.f37984r;
            this.f38034b = new f();
        }
    }

    public g() {
        this.f37989f = true;
        this.f37990i = new float[9];
        this.f37991p = new Matrix();
        this.f37992q = new Rect();
        this.f37985b = new C0544g();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.b.b(drawable);
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bb, code lost:
    
        if (r10 == false) goto L40;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        boolean z10;
        boolean z11;
        Paint paint;
        boolean z12;
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f37992q;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.f37987d;
            if (colorFilter == null) {
                colorFilter = this.f37986c;
            }
            Matrix matrix = this.f37991p;
            canvas.getMatrix(matrix);
            float[] fArr = this.f37990i;
            matrix.getValues(fArr);
            boolean z13 = false;
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int width = (int) (rect.width() * abs);
            int min = Math.min(2048, width);
            int min2 = Math.min(2048, (int) (rect.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(rect.left, rect.top);
                if (isAutoMirrored() && a.c.a(this) == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    canvas.translate(rect.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                C0544g c0544g = this.f37985b;
                Bitmap bitmap = c0544g.f38038f;
                if (bitmap != null) {
                    if (min == bitmap.getWidth() && min2 == c0544g.f38038f.getHeight()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                c0544g.f38038f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                c0544g.f38042k = true;
                if (!this.f37989f) {
                    C0544g c0544g2 = this.f37985b;
                    c0544g2.f38038f.eraseColor(0);
                    Canvas canvas2 = new Canvas(c0544g2.f38038f);
                    f fVar = c0544g2.f38034b;
                    fVar.a(fVar.f38025g, f.f38018p, canvas2, min, min2);
                } else {
                    C0544g c0544g3 = this.f37985b;
                    if (!c0544g3.f38042k && c0544g3.f38039g == c0544g3.f38035c && c0544g3.h == c0544g3.f38036d && c0544g3.f38041j == c0544g3.f38037e && c0544g3.f38040i == c0544g3.f38034b.getRootAlpha()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        C0544g c0544g4 = this.f37985b;
                        c0544g4.f38038f.eraseColor(0);
                        Canvas canvas3 = new Canvas(c0544g4.f38038f);
                        f fVar2 = c0544g4.f38034b;
                        fVar2.a(fVar2.f38025g, f.f38018p, canvas3, min, min2);
                        C0544g c0544g5 = this.f37985b;
                        c0544g5.f38039g = c0544g5.f38035c;
                        c0544g5.h = c0544g5.f38036d;
                        c0544g5.f38040i = c0544g5.f38034b.getRootAlpha();
                        c0544g5.f38041j = c0544g5.f38037e;
                        c0544g5.f38042k = false;
                    }
                }
                C0544g c0544g6 = this.f37985b;
                if (c0544g6.f38034b.getRootAlpha() < 255) {
                    z13 = true;
                }
                if (!z13 && colorFilter == null) {
                    paint = null;
                } else {
                    if (c0544g6.f38043l == null) {
                        Paint paint2 = new Paint();
                        c0544g6.f38043l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    c0544g6.f38043l.setAlpha(c0544g6.f38034b.getRootAlpha());
                    c0544g6.f38043l.setColorFilter(colorFilter);
                    paint = c0544g6.f38043l;
                }
                canvas.drawBitmap(c0544g6.f38038f, (Rect) null, rect, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return a.C0318a.a(drawable);
        }
        return this.f37985b.f38034b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f37985b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return a.b.c(drawable);
        }
        return this.f37987d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f37983a != null) {
            return new h(this.f37983a.getConstantState());
        }
        this.f37985b.f38033a = getChangingConfigurations();
        return this.f37985b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f37985b.f38034b.f38026i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f37985b.f38034b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return a.C0318a.d(drawable);
        }
        return this.f37985b.f38037e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            C0544g c0544g = this.f37985b;
            if (c0544g != null) {
                f fVar = c0544g.f38034b;
                if (fVar.f38031n == null) {
                    fVar.f38031n = Boolean.valueOf(fVar.f38025g.a());
                }
                if (fVar.f38031n.booleanValue() || ((colorStateList = this.f37985b.f38035c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f37988e && super.mutate() == this) {
            this.f37985b = new C0544g(this.f37985b);
            this.f37988e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C0544g c0544g = this.f37985b;
        ColorStateList colorStateList = c0544g.f38035c;
        if (colorStateList != null && (mode = c0544g.f38036d) != null) {
            this.f37986c = a(colorStateList, mode);
            invalidateSelf();
            z10 = true;
        } else {
            z10 = false;
        }
        f fVar = c0544g.f38034b;
        if (fVar.f38031n == null) {
            fVar.f38031n = Boolean.valueOf(fVar.f38025g.a());
        }
        if (fVar.f38031n.booleanValue()) {
            boolean b9 = c0544g.f38034b.f38025g.b(iArr);
            c0544g.f38042k |= b9;
            if (b9) {
                invalidateSelf();
                return true;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f37985b.f38034b.getRootAlpha() != i10) {
            this.f37985b.f38034b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.C0318a.e(drawable, z10);
        } else {
            this.f37985b.f38037e = z10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f37987d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            n0.a.a(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.b.h(drawable, colorStateList);
            return;
        }
        C0544g c0544g = this.f37985b;
        if (c0544g.f38035c != colorStateList) {
            c0544g.f38035c = colorStateList;
            this.f37986c = a(colorStateList, c0544g.f38036d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.b.i(drawable, mode);
            return;
        }
        C0544g c0544g = this.f37985b;
        if (c0544g.f38036d != mode) {
            c0544g.f38036d = mode;
            this.f37986c = a(c0544g.f38035c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class h extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f38044a;

        public h(Drawable.ConstantState constantState) {
            this.f38044a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f38044a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38044a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            g gVar = new g();
            gVar.f37983a = (VectorDrawable) this.f38044a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f37983a = (VectorDrawable) this.f38044a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f37983a = (VectorDrawable) this.f38044a.newDrawable(resources, theme);
            return gVar;
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static abstract class e extends d {

        /* renamed from: a, reason: collision with root package name */
        public d.a[] f38014a;

        /* renamed from: b, reason: collision with root package name */
        public String f38015b;

        /* renamed from: c, reason: collision with root package name */
        public int f38016c;

        /* renamed from: d, reason: collision with root package name */
        public final int f38017d;

        public e() {
            this.f38014a = null;
            this.f38016c = 0;
        }

        public d.a[] getPathData() {
            return this.f38014a;
        }

        public String getPathName() {
            return this.f38015b;
        }

        public void setPathData(d.a[] aVarArr) {
            if (!m0.d.a(this.f38014a, aVarArr)) {
                this.f38014a = m0.d.e(aVarArr);
                return;
            }
            d.a[] aVarArr2 = this.f38014a;
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                aVarArr2[i10].f23019a = aVarArr[i10].f23019a;
                int i11 = 0;
                while (true) {
                    float[] fArr = aVarArr[i10].f23020b;
                    if (i11 < fArr.length) {
                        aVarArr2[i10].f23020b[i11] = fArr[i11];
                        i11++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.f38014a = null;
            this.f38016c = 0;
            this.f38015b = eVar.f38015b;
            this.f38017d = eVar.f38017d;
            this.f38014a = m0.d.e(eVar.f38014a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d8  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        ColorStateList colorStateList;
        f fVar;
        int i10;
        boolean z10;
        int i11;
        char c10;
        Drawable drawable = this.f37983a;
        if (drawable != null) {
            a.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0544g c0544g = this.f37985b;
        c0544g.f38034b = new f();
        TypedArray g4 = k.g(resources, theme, attributeSet, z4.a.f37963a);
        C0544g c0544g2 = this.f37985b;
        f fVar2 = c0544g2.f38034b;
        int d5 = k.d(g4, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i12 = 3;
        if (d5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (d5 != 5) {
            if (d5 != 9) {
                switch (d5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c0544g2.f38036d = mode;
        boolean z11 = false;
        if (k.f(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            g4.getValue(1, typedValue);
            int i13 = typedValue.type;
            if (i13 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i13 >= 28 && i13 <= 31) {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = g4.getResources();
                int resourceId = g4.getResourceId(1, 0);
                ThreadLocal<TypedValue> threadLocal = l0.b.f21993a;
                try {
                    colorStateList = l0.b.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e10) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
                }
            }
            if (colorStateList != null) {
                c0544g2.f38035c = colorStateList;
            }
            boolean z12 = c0544g2.f38037e;
            if (k.f(xmlPullParser, "autoMirrored")) {
                z12 = g4.getBoolean(5, z12);
            }
            c0544g2.f38037e = z12;
            fVar2.f38027j = k.c(g4, xmlPullParser, "viewportWidth", 7, fVar2.f38027j);
            float c11 = k.c(g4, xmlPullParser, "viewportHeight", 8, fVar2.f38028k);
            fVar2.f38028k = c11;
            if (fVar2.f38027j > 0.0f) {
                throw new XmlPullParserException(g4.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
            }
            if (c11 > 0.0f) {
                fVar2.h = g4.getDimension(3, fVar2.h);
                float dimension = g4.getDimension(2, fVar2.f38026i);
                fVar2.f38026i = dimension;
                if (fVar2.h <= 0.0f) {
                    throw new XmlPullParserException(g4.getPositionDescription() + "<vector> tag requires width > 0");
                }
                if (dimension > 0.0f) {
                    fVar2.setAlpha(k.c(g4, xmlPullParser, "alpha", 4, fVar2.getAlpha()));
                    String string = g4.getString(0);
                    if (string != null) {
                        fVar2.f38030m = string;
                        fVar2.f38032o.put(string, fVar2);
                    }
                    g4.recycle();
                    c0544g.f38033a = getChangingConfigurations();
                    c0544g.f38042k = true;
                    C0544g c0544g3 = this.f37985b;
                    f fVar3 = c0544g3.f38034b;
                    ArrayDeque arrayDeque = new ArrayDeque();
                    arrayDeque.push(fVar3.f38025g);
                    int eventType = xmlPullParser.getEventType();
                    int depth = xmlPullParser.getDepth() + 1;
                    boolean z13 = true;
                    for (int i14 = 1; eventType != i14 && (xmlPullParser.getDepth() >= depth || eventType != i12); i14 = 1) {
                        if (eventType == 2) {
                            String name = xmlPullParser.getName();
                            c cVar = (c) arrayDeque.peek();
                            boolean equals = "path".equals(name);
                            w.b<String, Object> bVar = fVar3.f38032o;
                            fVar = fVar3;
                            if (equals) {
                                b bVar2 = new b();
                                TypedArray g10 = k.g(resources, theme, attributeSet, z4.a.f37965c);
                                if (k.f(xmlPullParser, "pathData")) {
                                    String string2 = g10.getString(0);
                                    if (string2 != null) {
                                        bVar2.f38015b = string2;
                                    }
                                    String string3 = g10.getString(2);
                                    if (string3 != null) {
                                        bVar2.f38014a = m0.d.c(string3);
                                    }
                                    bVar2.f37995g = k.b(g10, xmlPullParser, theme, "fillColor", 1);
                                    i10 = depth;
                                    bVar2.f37996i = k.c(g10, xmlPullParser, "fillAlpha", 12, bVar2.f37996i);
                                    int d10 = k.d(g10, xmlPullParser, "strokeLineCap", 8, -1);
                                    Paint.Cap cap = bVar2.f38000m;
                                    if (d10 == 0) {
                                        cap = Paint.Cap.BUTT;
                                    } else if (d10 == 1) {
                                        cap = Paint.Cap.ROUND;
                                    } else if (d10 == 2) {
                                        cap = Paint.Cap.SQUARE;
                                    }
                                    bVar2.f38000m = cap;
                                    int d11 = k.d(g10, xmlPullParser, "strokeLineJoin", 9, -1);
                                    Paint.Join join = bVar2.f38001n;
                                    if (d11 == 0) {
                                        join = Paint.Join.MITER;
                                    } else if (d11 == 1) {
                                        join = Paint.Join.ROUND;
                                    } else if (d11 == 2) {
                                        join = Paint.Join.BEVEL;
                                    }
                                    bVar2.f38001n = join;
                                    bVar2.f38002o = k.c(g10, xmlPullParser, "strokeMiterLimit", 10, bVar2.f38002o);
                                    bVar2.f37993e = k.b(g10, xmlPullParser, theme, "strokeColor", 3);
                                    bVar2.h = k.c(g10, xmlPullParser, "strokeAlpha", 11, bVar2.h);
                                    bVar2.f37994f = k.c(g10, xmlPullParser, "strokeWidth", 4, bVar2.f37994f);
                                    bVar2.f37998k = k.c(g10, xmlPullParser, "trimPathEnd", 6, bVar2.f37998k);
                                    bVar2.f37999l = k.c(g10, xmlPullParser, "trimPathOffset", 7, bVar2.f37999l);
                                    bVar2.f37997j = k.c(g10, xmlPullParser, "trimPathStart", 5, bVar2.f37997j);
                                    bVar2.f38016c = k.d(g10, xmlPullParser, "fillType", 13, bVar2.f38016c);
                                } else {
                                    i10 = depth;
                                }
                                g10.recycle();
                                cVar.f38004b.add(bVar2);
                                if (bVar2.getPathName() != null) {
                                    bVar.put(bVar2.getPathName(), bVar2);
                                }
                                c0544g3.f38033a |= bVar2.f38017d;
                                z10 = false;
                                c10 = 5;
                                z13 = false;
                            } else {
                                i10 = depth;
                                if ("clip-path".equals(name)) {
                                    a aVar = new a();
                                    if (k.f(xmlPullParser, "pathData")) {
                                        TypedArray g11 = k.g(resources, theme, attributeSet, z4.a.f37966d);
                                        String string4 = g11.getString(0);
                                        if (string4 != null) {
                                            aVar.f38015b = string4;
                                        }
                                        String string5 = g11.getString(1);
                                        if (string5 != null) {
                                            aVar.f38014a = m0.d.c(string5);
                                        }
                                        aVar.f38016c = k.d(g11, xmlPullParser, "fillType", 2, 0);
                                        g11.recycle();
                                    }
                                    cVar.f38004b.add(aVar);
                                    if (aVar.getPathName() != null) {
                                        bVar.put(aVar.getPathName(), aVar);
                                    }
                                    c0544g3.f38033a |= aVar.f38017d;
                                } else if ("group".equals(name)) {
                                    c cVar2 = new c();
                                    TypedArray g12 = k.g(resources, theme, attributeSet, z4.a.f37964b);
                                    c10 = 5;
                                    cVar2.f38005c = k.c(g12, xmlPullParser, "rotation", 5, cVar2.f38005c);
                                    cVar2.f38006d = g12.getFloat(1, cVar2.f38006d);
                                    cVar2.f38007e = g12.getFloat(2, cVar2.f38007e);
                                    cVar2.f38008f = k.c(g12, xmlPullParser, "scaleX", 3, cVar2.f38008f);
                                    cVar2.f38009g = k.c(g12, xmlPullParser, "scaleY", 4, cVar2.f38009g);
                                    cVar2.h = k.c(g12, xmlPullParser, "translateX", 6, cVar2.h);
                                    cVar2.f38010i = k.c(g12, xmlPullParser, "translateY", 7, cVar2.f38010i);
                                    z10 = false;
                                    String string6 = g12.getString(0);
                                    if (string6 != null) {
                                        cVar2.f38013l = string6;
                                    }
                                    cVar2.c();
                                    g12.recycle();
                                    cVar.f38004b.add(cVar2);
                                    arrayDeque.push(cVar2);
                                    if (cVar2.getGroupName() != null) {
                                        bVar.put(cVar2.getGroupName(), cVar2);
                                    }
                                    c0544g3.f38033a = cVar2.f38012k | c0544g3.f38033a;
                                }
                                z10 = false;
                                c10 = 5;
                            }
                            i11 = 3;
                        } else {
                            fVar = fVar3;
                            i10 = depth;
                            z10 = z11;
                            i11 = 3;
                            if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                                arrayDeque.pop();
                            }
                        }
                        eventType = xmlPullParser.next();
                        i12 = i11;
                        z11 = z10;
                        fVar3 = fVar;
                        depth = i10;
                    }
                    if (!z13) {
                        this.f37986c = a(c0544g.f38035c, c0544g.f38036d);
                        return;
                    }
                    throw new XmlPullParserException("no path defined");
                }
                throw new XmlPullParserException(g4.getPositionDescription() + "<vector> tag requires height > 0");
            }
            throw new XmlPullParserException(g4.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        colorStateList = null;
        if (colorStateList != null) {
        }
        boolean z122 = c0544g2.f38037e;
        if (k.f(xmlPullParser, "autoMirrored")) {
        }
        c0544g2.f38037e = z122;
        fVar2.f38027j = k.c(g4, xmlPullParser, "viewportWidth", 7, fVar2.f38027j);
        float c112 = k.c(g4, xmlPullParser, "viewportHeight", 8, fVar2.f38028k);
        fVar2.f38028k = c112;
        if (fVar2.f38027j > 0.0f) {
        }
    }

    public g(@NonNull C0544g c0544g) {
        this.f37989f = true;
        this.f37990i = new float[9];
        this.f37991p = new Matrix();
        this.f37992q = new Rect();
        this.f37985b = c0544g;
        this.f37986c = a(c0544g.f38035c, c0544g.f38036d);
    }

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class b extends e {

        /* renamed from: e, reason: collision with root package name */
        public l0.c f37993e;

        /* renamed from: f, reason: collision with root package name */
        public float f37994f;

        /* renamed from: g, reason: collision with root package name */
        public l0.c f37995g;
        public float h;

        /* renamed from: i, reason: collision with root package name */
        public float f37996i;

        /* renamed from: j, reason: collision with root package name */
        public float f37997j;

        /* renamed from: k, reason: collision with root package name */
        public float f37998k;

        /* renamed from: l, reason: collision with root package name */
        public float f37999l;

        /* renamed from: m, reason: collision with root package name */
        public Paint.Cap f38000m;

        /* renamed from: n, reason: collision with root package name */
        public Paint.Join f38001n;

        /* renamed from: o, reason: collision with root package name */
        public float f38002o;

        public b() {
            this.f37994f = 0.0f;
            this.h = 1.0f;
            this.f37996i = 1.0f;
            this.f37997j = 0.0f;
            this.f37998k = 1.0f;
            this.f37999l = 0.0f;
            this.f38000m = Paint.Cap.BUTT;
            this.f38001n = Paint.Join.MITER;
            this.f38002o = 4.0f;
        }

        @Override // z4.g.d
        public final boolean a() {
            if (!this.f37995g.b() && !this.f37993e.b()) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // z4.g.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean b(int[] iArr) {
            boolean z10;
            l0.c cVar;
            l0.c cVar2 = this.f37995g;
            boolean z11 = true;
            if (cVar2.b()) {
                ColorStateList colorStateList = cVar2.f21995b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != cVar2.f21996c) {
                    cVar2.f21996c = colorForState;
                    z10 = true;
                    cVar = this.f37993e;
                    if (cVar.b()) {
                        ColorStateList colorStateList2 = cVar.f21995b;
                        int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                        if (colorForState2 != cVar.f21996c) {
                            cVar.f21996c = colorForState2;
                            return z11 | z10;
                        }
                    }
                    z11 = false;
                    return z11 | z10;
                }
            }
            z10 = false;
            cVar = this.f37993e;
            if (cVar.b()) {
            }
            z11 = false;
            return z11 | z10;
        }

        public float getFillAlpha() {
            return this.f37996i;
        }

        public int getFillColor() {
            return this.f37995g.f21996c;
        }

        public float getStrokeAlpha() {
            return this.h;
        }

        public int getStrokeColor() {
            return this.f37993e.f21996c;
        }

        public float getStrokeWidth() {
            return this.f37994f;
        }

        public float getTrimPathEnd() {
            return this.f37998k;
        }

        public float getTrimPathOffset() {
            return this.f37999l;
        }

        public float getTrimPathStart() {
            return this.f37997j;
        }

        public void setFillAlpha(float f10) {
            this.f37996i = f10;
        }

        public void setFillColor(int i10) {
            this.f37995g.f21996c = i10;
        }

        public void setStrokeAlpha(float f10) {
            this.h = f10;
        }

        public void setStrokeColor(int i10) {
            this.f37993e.f21996c = i10;
        }

        public void setStrokeWidth(float f10) {
            this.f37994f = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f37998k = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f37999l = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f37997j = f10;
        }

        public b(b bVar) {
            super(bVar);
            this.f37994f = 0.0f;
            this.h = 1.0f;
            this.f37996i = 1.0f;
            this.f37997j = 0.0f;
            this.f37998k = 1.0f;
            this.f37999l = 0.0f;
            this.f38000m = Paint.Cap.BUTT;
            this.f38001n = Paint.Join.MITER;
            this.f38002o = 4.0f;
            this.f37993e = bVar.f37993e;
            this.f37994f = bVar.f37994f;
            this.h = bVar.h;
            this.f37995g = bVar.f37995g;
            this.f38016c = bVar.f38016c;
            this.f37996i = bVar.f37996i;
            this.f37997j = bVar.f37997j;
            this.f37998k = bVar.f37998k;
            this.f37999l = bVar.f37999l;
            this.f38000m = bVar.f38000m;
            this.f38001n = bVar.f38001n;
            this.f38002o = bVar.f38002o;
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class c extends d {

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f38003a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<d> f38004b;

        /* renamed from: c, reason: collision with root package name */
        public float f38005c;

        /* renamed from: d, reason: collision with root package name */
        public float f38006d;

        /* renamed from: e, reason: collision with root package name */
        public float f38007e;

        /* renamed from: f, reason: collision with root package name */
        public float f38008f;

        /* renamed from: g, reason: collision with root package name */
        public float f38009g;
        public float h;

        /* renamed from: i, reason: collision with root package name */
        public float f38010i;

        /* renamed from: j, reason: collision with root package name */
        public final Matrix f38011j;

        /* renamed from: k, reason: collision with root package name */
        public final int f38012k;

        /* renamed from: l, reason: collision with root package name */
        public String f38013l;

        public c() {
            this.f38003a = new Matrix();
            this.f38004b = new ArrayList<>();
            this.f38005c = 0.0f;
            this.f38006d = 0.0f;
            this.f38007e = 0.0f;
            this.f38008f = 1.0f;
            this.f38009g = 1.0f;
            this.h = 0.0f;
            this.f38010i = 0.0f;
            this.f38011j = new Matrix();
            this.f38013l = null;
        }

        @Override // z4.g.d
        public final boolean a() {
            int i10 = 0;
            while (true) {
                ArrayList<d> arrayList = this.f38004b;
                if (i10 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i10).a()) {
                    return true;
                }
                i10++;
            }
        }

        @Override // z4.g.d
        public final boolean b(int[] iArr) {
            int i10 = 0;
            boolean z10 = false;
            while (true) {
                ArrayList<d> arrayList = this.f38004b;
                if (i10 < arrayList.size()) {
                    z10 |= arrayList.get(i10).b(iArr);
                    i10++;
                } else {
                    return z10;
                }
            }
        }

        public final void c() {
            Matrix matrix = this.f38011j;
            matrix.reset();
            matrix.postTranslate(-this.f38006d, -this.f38007e);
            matrix.postScale(this.f38008f, this.f38009g);
            matrix.postRotate(this.f38005c, 0.0f, 0.0f);
            matrix.postTranslate(this.h + this.f38006d, this.f38010i + this.f38007e);
        }

        public String getGroupName() {
            return this.f38013l;
        }

        public Matrix getLocalMatrix() {
            return this.f38011j;
        }

        public float getPivotX() {
            return this.f38006d;
        }

        public float getPivotY() {
            return this.f38007e;
        }

        public float getRotation() {
            return this.f38005c;
        }

        public float getScaleX() {
            return this.f38008f;
        }

        public float getScaleY() {
            return this.f38009g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.f38010i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f38006d) {
                this.f38006d = f10;
                c();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f38007e) {
                this.f38007e = f10;
                c();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f38005c) {
                this.f38005c = f10;
                c();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f38008f) {
                this.f38008f = f10;
                c();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f38009g) {
                this.f38009g = f10;
                c();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.h) {
                this.h = f10;
                c();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f38010i) {
                this.f38010i = f10;
                c();
            }
        }

        public c(c cVar, w.b<String, Object> bVar) {
            e aVar;
            this.f38003a = new Matrix();
            this.f38004b = new ArrayList<>();
            this.f38005c = 0.0f;
            this.f38006d = 0.0f;
            this.f38007e = 0.0f;
            this.f38008f = 1.0f;
            this.f38009g = 1.0f;
            this.h = 0.0f;
            this.f38010i = 0.0f;
            Matrix matrix = new Matrix();
            this.f38011j = matrix;
            this.f38013l = null;
            this.f38005c = cVar.f38005c;
            this.f38006d = cVar.f38006d;
            this.f38007e = cVar.f38007e;
            this.f38008f = cVar.f38008f;
            this.f38009g = cVar.f38009g;
            this.h = cVar.h;
            this.f38010i = cVar.f38010i;
            String str = cVar.f38013l;
            this.f38013l = str;
            this.f38012k = cVar.f38012k;
            if (str != null) {
                bVar.put(str, this);
            }
            matrix.set(cVar.f38011j);
            ArrayList<d> arrayList = cVar.f38004b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                d dVar = arrayList.get(i10);
                if (dVar instanceof c) {
                    this.f38004b.add(new c((c) dVar, bVar));
                } else {
                    if (dVar instanceof b) {
                        aVar = new b((b) dVar);
                    } else if (dVar instanceof a) {
                        aVar = new a((a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f38004b.add(aVar);
                    String str2 = aVar.f38015b;
                    if (str2 != null) {
                        bVar.put(str2, aVar);
                    }
                }
            }
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: p, reason: collision with root package name */
        public static final Matrix f38018p = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        public final Path f38019a;

        /* renamed from: b, reason: collision with root package name */
        public final Path f38020b;

        /* renamed from: c, reason: collision with root package name */
        public final Matrix f38021c;

        /* renamed from: d, reason: collision with root package name */
        public Paint f38022d;

        /* renamed from: e, reason: collision with root package name */
        public Paint f38023e;

        /* renamed from: f, reason: collision with root package name */
        public PathMeasure f38024f;

        /* renamed from: g, reason: collision with root package name */
        public final c f38025g;
        public float h;

        /* renamed from: i, reason: collision with root package name */
        public float f38026i;

        /* renamed from: j, reason: collision with root package name */
        public float f38027j;

        /* renamed from: k, reason: collision with root package name */
        public float f38028k;

        /* renamed from: l, reason: collision with root package name */
        public int f38029l;

        /* renamed from: m, reason: collision with root package name */
        public String f38030m;

        /* renamed from: n, reason: collision with root package name */
        public Boolean f38031n;

        /* renamed from: o, reason: collision with root package name */
        public final w.b<String, Object> f38032o;

        public f() {
            this.f38021c = new Matrix();
            this.h = 0.0f;
            this.f38026i = 0.0f;
            this.f38027j = 0.0f;
            this.f38028k = 0.0f;
            this.f38029l = 255;
            this.f38030m = null;
            this.f38031n = null;
            this.f38032o = new w.b<>();
            this.f38025g = new c();
            this.f38019a = new Path();
            this.f38020b = new Path();
        }

        public final void a(c cVar, Matrix matrix, Canvas canvas, int i10, int i11) {
            int i12;
            float f10;
            float f11;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            Path.FillType fillType;
            Path.FillType fillType2;
            cVar.f38003a.set(matrix);
            Matrix matrix2 = cVar.f38003a;
            matrix2.preConcat(cVar.f38011j);
            canvas.save();
            char c10 = 0;
            int i13 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar.f38004b;
                if (i13 < arrayList.size()) {
                    d dVar = arrayList.get(i13);
                    if (dVar instanceof c) {
                        a((c) dVar, matrix2, canvas, i10, i11);
                    } else if (dVar instanceof e) {
                        e eVar = (e) dVar;
                        float f12 = i10 / this.f38027j;
                        float f13 = i11 / this.f38028k;
                        float min = Math.min(f12, f13);
                        Matrix matrix3 = this.f38021c;
                        matrix3.set(matrix2);
                        matrix3.postScale(f12, f13);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix2.mapVectors(fArr);
                        float hypot = (float) Math.hypot(fArr[c10], fArr[1]);
                        i12 = i13;
                        float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f14 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                        float max = Math.max(hypot, hypot2);
                        if (max > 0.0f) {
                            f10 = Math.abs(f14) / max;
                        } else {
                            f10 = 0.0f;
                        }
                        if (f10 != 0.0f) {
                            eVar.getClass();
                            Path path = this.f38019a;
                            path.reset();
                            d.a[] aVarArr = eVar.f38014a;
                            if (aVarArr != null) {
                                d.a.b(aVarArr, path);
                            }
                            Path path2 = this.f38020b;
                            path2.reset();
                            if (eVar instanceof a) {
                                if (eVar.f38016c == 0) {
                                    fillType2 = Path.FillType.WINDING;
                                } else {
                                    fillType2 = Path.FillType.EVEN_ODD;
                                }
                                path2.setFillType(fillType2);
                                path2.addPath(path, matrix3);
                                canvas.clipPath(path2);
                            } else {
                                b bVar = (b) eVar;
                                float f15 = bVar.f37997j;
                                if (f15 != 0.0f || bVar.f37998k != 1.0f) {
                                    float f16 = bVar.f37999l;
                                    float f17 = (f15 + f16) % 1.0f;
                                    float f18 = (bVar.f37998k + f16) % 1.0f;
                                    if (this.f38024f == null) {
                                        this.f38024f = new PathMeasure();
                                    }
                                    this.f38024f.setPath(path, false);
                                    float length = this.f38024f.getLength();
                                    float f19 = f17 * length;
                                    float f20 = f18 * length;
                                    path.reset();
                                    if (f19 > f20) {
                                        this.f38024f.getSegment(f19, length, path, true);
                                        f11 = 0.0f;
                                        this.f38024f.getSegment(0.0f, f20, path, true);
                                    } else {
                                        f11 = 0.0f;
                                        this.f38024f.getSegment(f19, f20, path, true);
                                    }
                                    path.rLineTo(f11, f11);
                                }
                                path2.addPath(path, matrix3);
                                l0.c cVar2 = bVar.f37995g;
                                if (cVar2.f21994a != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (!z10 && cVar2.f21996c == 0) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    if (this.f38023e == null) {
                                        Paint paint = new Paint(1);
                                        this.f38023e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    }
                                    Paint paint2 = this.f38023e;
                                    Shader shader = cVar2.f21994a;
                                    if (shader != null) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z15) {
                                        shader.setLocalMatrix(matrix3);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(bVar.f37996i * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        int i14 = cVar2.f21996c;
                                        float f21 = bVar.f37996i;
                                        PorterDuff.Mode mode = g.f37984r;
                                        paint2.setColor((i14 & 16777215) | (((int) (Color.alpha(i14) * f21)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    if (bVar.f38016c == 0) {
                                        fillType = Path.FillType.WINDING;
                                    } else {
                                        fillType = Path.FillType.EVEN_ODD;
                                    }
                                    path2.setFillType(fillType);
                                    canvas.drawPath(path2, paint2);
                                }
                                l0.c cVar3 = bVar.f37993e;
                                if (cVar3.f21994a != null) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12 && cVar3.f21996c == 0) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                if (z13) {
                                    if (this.f38022d == null) {
                                        z14 = true;
                                        Paint paint3 = new Paint(1);
                                        this.f38022d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    } else {
                                        z14 = true;
                                    }
                                    Paint paint4 = this.f38022d;
                                    Paint.Join join = bVar.f38001n;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = bVar.f38000m;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(bVar.f38002o);
                                    Shader shader2 = cVar3.f21994a;
                                    if (shader2 == null) {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        shader2.setLocalMatrix(matrix3);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(bVar.h * 255.0f));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        int i15 = cVar3.f21996c;
                                        float f22 = bVar.h;
                                        PorterDuff.Mode mode2 = g.f37984r;
                                        paint4.setColor((i15 & 16777215) | (((int) (Color.alpha(i15) * f22)) << 24));
                                    }
                                    paint4.setColorFilter(null);
                                    paint4.setStrokeWidth(bVar.f37994f * f10 * min);
                                    canvas.drawPath(path2, paint4);
                                }
                            }
                        }
                        i13 = i12 + 1;
                        c10 = 0;
                    }
                    i12 = i13;
                    i13 = i12 + 1;
                    c10 = 0;
                } else {
                    canvas.restore();
                    return;
                }
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f38029l;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f38029l = i10;
        }

        public f(f fVar) {
            this.f38021c = new Matrix();
            this.h = 0.0f;
            this.f38026i = 0.0f;
            this.f38027j = 0.0f;
            this.f38028k = 0.0f;
            this.f38029l = 255;
            this.f38030m = null;
            this.f38031n = null;
            w.b<String, Object> bVar = new w.b<>();
            this.f38032o = bVar;
            this.f38025g = new c(fVar.f38025g, bVar);
            this.f38019a = new Path(fVar.f38019a);
            this.f38020b = new Path(fVar.f38020b);
            this.h = fVar.h;
            this.f38026i = fVar.f38026i;
            this.f38027j = fVar.f38027j;
            this.f38028k = fVar.f38028k;
            this.f38029l = fVar.f38029l;
            this.f38030m = fVar.f38030m;
            String str = fVar.f38030m;
            if (str != null) {
                bVar.put(str, this);
            }
            this.f38031n = fVar.f38031n;
        }
    }
}
