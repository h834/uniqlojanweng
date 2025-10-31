package ed;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import ed.k;
import ed.l;
import ed.n;
import java.util.BitSet;

/* compiled from: MaterialShapeDrawable.java */
/* loaded from: classes2.dex */
public class g extends Drawable implements o {
    public static final Paint F;
    public PorterDuffColorFilter A;
    public PorterDuffColorFilter B;
    public int C;

    @NonNull
    public final RectF D;
    public final boolean E;

    /* renamed from: a, reason: collision with root package name */
    public b f12790a;

    /* renamed from: b, reason: collision with root package name */
    public final n.f[] f12791b;

    /* renamed from: c, reason: collision with root package name */
    public final n.f[] f12792c;

    /* renamed from: d, reason: collision with root package name */
    public final BitSet f12793d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12794e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f12795f;

    /* renamed from: i, reason: collision with root package name */
    public final Path f12796i;

    /* renamed from: p, reason: collision with root package name */
    public final Path f12797p;

    /* renamed from: q, reason: collision with root package name */
    public final RectF f12798q;

    /* renamed from: r, reason: collision with root package name */
    public final RectF f12799r;

    /* renamed from: s, reason: collision with root package name */
    public final Region f12800s;

    /* renamed from: t, reason: collision with root package name */
    public final Region f12801t;
    public k u;

    /* renamed from: v, reason: collision with root package name */
    public final Paint f12802v;

    /* renamed from: w, reason: collision with root package name */
    public final Paint f12803w;

    /* renamed from: x, reason: collision with root package name */
    public final dd.a f12804x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final a f12805y;

    /* renamed from: z, reason: collision with root package name */
    public final l f12806z;

    /* compiled from: MaterialShapeDrawable.java */
    /* loaded from: classes2.dex */
    public class a {
        public a() {
        }
    }

    static {
        Paint paint = new Paint(1);
        F = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void b(@NonNull RectF rectF, @NonNull Path path) {
        l lVar = this.f12806z;
        b bVar = this.f12790a;
        lVar.a(bVar.f12808a, bVar.f12816j, rectF, this.f12805y, path);
        if (this.f12790a.f12815i != 1.0f) {
            Matrix matrix = this.f12795f;
            matrix.reset();
            float f10 = this.f12790a.f12815i;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.D, true);
    }

    @NonNull
    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, @NonNull Paint paint, boolean z10) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            if (z10) {
                colorForState = d(colorForState);
            }
            this.C = colorForState;
            return new PorterDuffColorFilter(colorForState, mode);
        }
        if (z10) {
            int color = paint.getColor();
            int d5 = d(color);
            this.C = d5;
            if (d5 != color) {
                porterDuffColorFilter = new PorterDuffColorFilter(d5, PorterDuff.Mode.SRC_IN);
                return porterDuffColorFilter;
            }
        }
        porterDuffColorFilter = null;
        return porterDuffColorFilter;
    }

    public final int d(int i10) {
        b bVar = this.f12790a;
        float f10 = bVar.f12820n + bVar.f12821o + bVar.f12819m;
        uc.a aVar = bVar.f12809b;
        if (aVar != null) {
            return aVar.a(i10, f10);
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0128, code lost:
    
        if (r0 != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0214  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(@NonNull Canvas canvas) {
        boolean z10;
        Paint.Style style;
        boolean z11;
        Paint.Style style2;
        boolean z12;
        boolean z13;
        boolean z14;
        float f10;
        boolean z15;
        float f11;
        Paint paint = this.f12802v;
        paint.setColorFilter(this.A);
        int alpha = paint.getAlpha();
        int i10 = this.f12790a.f12818l;
        paint.setAlpha(((i10 + (i10 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f12803w;
        paint2.setColorFilter(this.B);
        paint2.setStrokeWidth(this.f12790a.f12817k);
        int alpha2 = paint2.getAlpha();
        int i11 = this.f12790a.f12818l;
        paint2.setAlpha(((i11 + (i11 >>> 7)) * alpha2) >>> 8);
        boolean z16 = this.f12794e;
        Path path = this.f12796i;
        if (z16) {
            Paint.Style style3 = this.f12790a.u;
            if ((style3 == Paint.Style.FILL_AND_STROKE || style3 == Paint.Style.STROKE) && paint2.getStrokeWidth() > 0.0f) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                f10 = paint2.getStrokeWidth() / 2.0f;
            } else {
                f10 = 0.0f;
            }
            float f12 = -f10;
            k kVar = this.f12790a.f12808a;
            kVar.getClass();
            k.a aVar = new k.a(kVar);
            c cVar = kVar.f12834e;
            if (!(cVar instanceof i)) {
                cVar = new ed.b(f12, cVar);
            }
            aVar.f12845e = cVar;
            c cVar2 = kVar.f12835f;
            if (!(cVar2 instanceof i)) {
                cVar2 = new ed.b(f12, cVar2);
            }
            aVar.f12846f = cVar2;
            c cVar3 = kVar.h;
            if (!(cVar3 instanceof i)) {
                cVar3 = new ed.b(f12, cVar3);
            }
            aVar.h = cVar3;
            c cVar4 = kVar.f12836g;
            if (!(cVar4 instanceof i)) {
                cVar4 = new ed.b(f12, cVar4);
            }
            aVar.f12847g = cVar4;
            k kVar2 = new k(aVar);
            this.u = kVar2;
            float f13 = this.f12790a.f12816j;
            RectF rectF = this.f12799r;
            rectF.set(h());
            Paint.Style style4 = this.f12790a.u;
            if ((style4 == Paint.Style.FILL_AND_STROKE || style4 == Paint.Style.STROKE) && paint2.getStrokeWidth() > 0.0f) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                f11 = paint2.getStrokeWidth() / 2.0f;
            } else {
                f11 = 0.0f;
            }
            rectF.inset(f11, f11);
            this.f12806z.a(kVar2, f13, rectF, null, this.f12797p);
            b(h(), path);
            this.f12794e = false;
        }
        b bVar = this.f12790a;
        int i12 = bVar.f12822p;
        if (i12 != 1 && bVar.f12823q > 0) {
            if (i12 != 2) {
                int i13 = Build.VERSION.SDK_INT;
                if (!bVar.f12808a.d(h()) && !path.isConvex() && i13 < 29) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            z10 = true;
            if (z10) {
                canvas.save();
                b bVar2 = this.f12790a;
                int sin = (int) (Math.sin(Math.toRadians(bVar2.f12825s)) * bVar2.f12824r);
                b bVar3 = this.f12790a;
                canvas.translate(sin, (int) (Math.cos(Math.toRadians(bVar3.f12825s)) * bVar3.f12824r));
                if (!this.E) {
                    e(canvas);
                    canvas.restore();
                } else {
                    RectF rectF2 = this.D;
                    int width = (int) (rectF2.width() - getBounds().width());
                    int height = (int) (rectF2.height() - getBounds().height());
                    if (width >= 0 && height >= 0) {
                        Bitmap createBitmap = Bitmap.createBitmap((this.f12790a.f12823q * 2) + ((int) rectF2.width()) + width, (this.f12790a.f12823q * 2) + ((int) rectF2.height()) + height, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(createBitmap);
                        float f14 = (getBounds().left - this.f12790a.f12823q) - width;
                        float f15 = (getBounds().top - this.f12790a.f12823q) - height;
                        canvas2.translate(-f14, -f15);
                        e(canvas2);
                        canvas.drawBitmap(createBitmap, f14, f15, (Paint) null);
                        createBitmap.recycle();
                        canvas.restore();
                    } else {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                }
            }
            b bVar4 = this.f12790a;
            style = bVar4.u;
            if (style == Paint.Style.FILL_AND_STROKE && style != Paint.Style.FILL) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                f(canvas, paint, path, bVar4.f12808a, h());
            }
            style2 = this.f12790a.u;
            if ((style2 != Paint.Style.FILL_AND_STROKE || style2 == Paint.Style.STROKE) && paint2.getStrokeWidth() > 0.0f) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                g(canvas);
            }
            paint.setAlpha(alpha);
            paint2.setAlpha(alpha2);
        }
        z10 = false;
        if (z10) {
        }
        b bVar42 = this.f12790a;
        style = bVar42.u;
        if (style == Paint.Style.FILL_AND_STROKE) {
        }
        z11 = true;
        if (z11) {
        }
        style2 = this.f12790a.u;
        if (style2 != Paint.Style.FILL_AND_STROKE) {
        }
        z12 = true;
        if (z12) {
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(@NonNull Canvas canvas) {
        if (this.f12793d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i10 = this.f12790a.f12824r;
        Path path = this.f12796i;
        dd.a aVar = this.f12804x;
        if (i10 != 0) {
            canvas.drawPath(path, aVar.f11933a);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            n.f fVar = this.f12791b[i11];
            int i12 = this.f12790a.f12823q;
            Matrix matrix = n.f.f12886b;
            fVar.a(matrix, aVar, i12, canvas);
            this.f12792c[i11].a(matrix, aVar, this.f12790a.f12823q, canvas);
        }
        if (this.E) {
            b bVar = this.f12790a;
            int sin = (int) (Math.sin(Math.toRadians(bVar.f12825s)) * bVar.f12824r);
            b bVar2 = this.f12790a;
            int cos = (int) (Math.cos(Math.toRadians(bVar2.f12825s)) * bVar2.f12824r);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, F);
            canvas.translate(sin, cos);
        }
    }

    public final void f(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull k kVar, @NonNull RectF rectF) {
        if (kVar.d(rectF)) {
            float a10 = kVar.f12835f.a(rectF) * this.f12790a.f12816j;
            canvas.drawRoundRect(rectF, a10, a10, paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    public void g(@NonNull Canvas canvas) {
        boolean z10;
        Paint paint = this.f12803w;
        Path path = this.f12797p;
        k kVar = this.u;
        RectF rectF = this.f12799r;
        rectF.set(h());
        Paint.Style style = this.f12790a.u;
        float f10 = 0.0f;
        if ((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && paint.getStrokeWidth() > 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f10 = paint.getStrokeWidth() / 2.0f;
        }
        rectF.inset(f10, f10);
        f(canvas, paint, path, kVar, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f12790a.f12818l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f12790a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        b bVar = this.f12790a;
        if (bVar.f12822p == 2) {
            return;
        }
        if (bVar.f12808a.d(h())) {
            outline.setRoundRect(getBounds(), this.f12790a.f12808a.f12834e.a(h()) * this.f12790a.f12816j);
            return;
        }
        RectF h = h();
        Path path = this.f12796i;
        b(h, path);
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
        Rect rect2 = this.f12790a.h;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f12800s;
        region.set(bounds);
        RectF h = h();
        Path path = this.f12796i;
        b(h, path);
        Region region2 = this.f12801t;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    @NonNull
    public final RectF h() {
        RectF rectF = this.f12798q;
        rectF.set(getBounds());
        return rectF;
    }

    public final void i(Context context) {
        this.f12790a.f12809b = new uc.a(context);
        n();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f12794e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        if (!super.isStateful() && (((colorStateList = this.f12790a.f12813f) == null || !colorStateList.isStateful()) && (((colorStateList2 = this.f12790a.f12812e) == null || !colorStateList2.isStateful()) && (((colorStateList3 = this.f12790a.f12811d) == null || !colorStateList3.isStateful()) && ((colorStateList4 = this.f12790a.f12810c) == null || !colorStateList4.isStateful()))))) {
            return false;
        }
        return true;
    }

    public final void j(float f10) {
        b bVar = this.f12790a;
        if (bVar.f12820n != f10) {
            bVar.f12820n = f10;
            n();
        }
    }

    public final void k(ColorStateList colorStateList) {
        b bVar = this.f12790a;
        if (bVar.f12810c != colorStateList) {
            bVar.f12810c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean l(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f12790a.f12810c != null && color2 != (colorForState2 = this.f12790a.f12810c.getColorForState(iArr, (color2 = (paint2 = this.f12802v).getColor())))) {
            paint2.setColor(colorForState2);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f12790a.f12811d != null && color != (colorForState = this.f12790a.f12811d.getColorForState(iArr, (color = (paint = this.f12803w).getColor())))) {
            paint.setColor(colorForState);
            return true;
        }
        return z10;
    }

    public final boolean m() {
        PorterDuffColorFilter porterDuffColorFilter = this.A;
        PorterDuffColorFilter porterDuffColorFilter2 = this.B;
        b bVar = this.f12790a;
        this.A = c(bVar.f12813f, bVar.f12814g, this.f12802v, true);
        b bVar2 = this.f12790a;
        this.B = c(bVar2.f12812e, bVar2.f12814g, this.f12803w, false);
        b bVar3 = this.f12790a;
        if (bVar3.f12826t) {
            this.f12804x.a(bVar3.f12813f.getColorForState(getState(), 0));
        }
        if (!u0.b.a(porterDuffColorFilter, this.A) || !u0.b.a(porterDuffColorFilter2, this.B)) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f12790a = new b(this.f12790a);
        return this;
    }

    public final void n() {
        b bVar = this.f12790a;
        float f10 = bVar.f12820n + bVar.f12821o;
        bVar.f12823q = (int) Math.ceil(0.75f * f10);
        this.f12790a.f12824r = (int) Math.ceil(f10 * 0.25f);
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f12794e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, xc.i.b
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        boolean l10 = l(iArr);
        boolean m4 = m();
        if (!l10 && !m4) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        b bVar = this.f12790a;
        if (bVar.f12818l != i10) {
            bVar.f12818l = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12790a.getClass();
        super.invalidateSelf();
    }

    @Override // ed.o
    public final void setShapeAppearanceModel(@NonNull k kVar) {
        this.f12790a.f12808a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f12790a.f12813f = colorStateList;
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f12790a;
        if (bVar.f12814g != mode) {
            bVar.f12814g = mode;
            m();
            super.invalidateSelf();
        }
    }

    public g(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.b(context, attributeSet, i10, i11).a());
    }

    public g(@NonNull k kVar) {
        this(new b(kVar));
    }

    public g(@NonNull b bVar) {
        l lVar;
        this.f12791b = new n.f[4];
        this.f12792c = new n.f[4];
        this.f12793d = new BitSet(8);
        this.f12795f = new Matrix();
        this.f12796i = new Path();
        this.f12797p = new Path();
        this.f12798q = new RectF();
        this.f12799r = new RectF();
        this.f12800s = new Region();
        this.f12801t = new Region();
        Paint paint = new Paint(1);
        this.f12802v = paint;
        Paint paint2 = new Paint(1);
        this.f12803w = paint2;
        this.f12804x = new dd.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.a.f12863a;
        } else {
            lVar = new l();
        }
        this.f12806z = lVar;
        this.D = new RectF();
        this.E = true;
        this.f12790a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m();
        l(getState());
        this.f12805y = new a();
    }

    /* compiled from: MaterialShapeDrawable.java */
    /* loaded from: classes2.dex */
    public static class b extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public k f12808a;

        /* renamed from: b, reason: collision with root package name */
        public uc.a f12809b;

        /* renamed from: c, reason: collision with root package name */
        public ColorStateList f12810c;

        /* renamed from: d, reason: collision with root package name */
        public ColorStateList f12811d;

        /* renamed from: e, reason: collision with root package name */
        public final ColorStateList f12812e;

        /* renamed from: f, reason: collision with root package name */
        public ColorStateList f12813f;

        /* renamed from: g, reason: collision with root package name */
        public PorterDuff.Mode f12814g;
        public Rect h;

        /* renamed from: i, reason: collision with root package name */
        public final float f12815i;

        /* renamed from: j, reason: collision with root package name */
        public float f12816j;

        /* renamed from: k, reason: collision with root package name */
        public float f12817k;

        /* renamed from: l, reason: collision with root package name */
        public int f12818l;

        /* renamed from: m, reason: collision with root package name */
        public float f12819m;

        /* renamed from: n, reason: collision with root package name */
        public float f12820n;

        /* renamed from: o, reason: collision with root package name */
        public final float f12821o;

        /* renamed from: p, reason: collision with root package name */
        public final int f12822p;

        /* renamed from: q, reason: collision with root package name */
        public int f12823q;

        /* renamed from: r, reason: collision with root package name */
        public int f12824r;

        /* renamed from: s, reason: collision with root package name */
        public int f12825s;

        /* renamed from: t, reason: collision with root package name */
        public boolean f12826t;
        public final Paint.Style u;

        public b(@NonNull k kVar) {
            this.f12810c = null;
            this.f12811d = null;
            this.f12812e = null;
            this.f12813f = null;
            this.f12814g = PorterDuff.Mode.SRC_IN;
            this.h = null;
            this.f12815i = 1.0f;
            this.f12816j = 1.0f;
            this.f12818l = 255;
            this.f12819m = 0.0f;
            this.f12820n = 0.0f;
            this.f12821o = 0.0f;
            this.f12822p = 0;
            this.f12823q = 0;
            this.f12824r = 0;
            this.f12825s = 0;
            this.f12826t = false;
            this.u = Paint.Style.FILL_AND_STROKE;
            this.f12808a = kVar;
            this.f12809b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f12794e = true;
            return gVar;
        }

        public b(@NonNull b bVar) {
            this.f12810c = null;
            this.f12811d = null;
            this.f12812e = null;
            this.f12813f = null;
            this.f12814g = PorterDuff.Mode.SRC_IN;
            this.h = null;
            this.f12815i = 1.0f;
            this.f12816j = 1.0f;
            this.f12818l = 255;
            this.f12819m = 0.0f;
            this.f12820n = 0.0f;
            this.f12821o = 0.0f;
            this.f12822p = 0;
            this.f12823q = 0;
            this.f12824r = 0;
            this.f12825s = 0;
            this.f12826t = false;
            this.u = Paint.Style.FILL_AND_STROKE;
            this.f12808a = bVar.f12808a;
            this.f12809b = bVar.f12809b;
            this.f12817k = bVar.f12817k;
            this.f12810c = bVar.f12810c;
            this.f12811d = bVar.f12811d;
            this.f12814g = bVar.f12814g;
            this.f12813f = bVar.f12813f;
            this.f12818l = bVar.f12818l;
            this.f12815i = bVar.f12815i;
            this.f12824r = bVar.f12824r;
            this.f12822p = bVar.f12822p;
            this.f12826t = bVar.f12826t;
            this.f12816j = bVar.f12816j;
            this.f12819m = bVar.f12819m;
            this.f12820n = bVar.f12820n;
            this.f12821o = bVar.f12821o;
            this.f12823q = bVar.f12823q;
            this.f12825s = bVar.f12825s;
            this.f12812e = bVar.f12812e;
            this.u = bVar.u;
            if (bVar.h != null) {
                this.h = new Rect(bVar.h);
            }
        }
    }
}
