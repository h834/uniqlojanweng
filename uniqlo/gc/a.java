package gc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import bd.d;
import com.uniqlo.sg.catalogue.R;
import ed.g;
import gc.b;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import xc.i;
import xc.k;

/* compiled from: BadgeDrawable.java */
/* loaded from: classes2.dex */
public final class a extends Drawable implements i.b {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final WeakReference<Context> f14705a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final g f14706b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final i f14707c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final Rect f14708d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final b f14709e;

    /* renamed from: f, reason: collision with root package name */
    public float f14710f;

    /* renamed from: i, reason: collision with root package name */
    public float f14711i;

    /* renamed from: p, reason: collision with root package name */
    public int f14712p;

    /* renamed from: q, reason: collision with root package name */
    public float f14713q;

    /* renamed from: r, reason: collision with root package name */
    public float f14714r;

    /* renamed from: s, reason: collision with root package name */
    public float f14715s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<View> f14716t;
    public WeakReference<FrameLayout> u;

    public a(@NonNull Context context) {
        int intValue;
        int intValue2;
        FrameLayout frameLayout;
        d dVar;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f14705a = weakReference;
        k.c(context, k.f35321b, "Theme.MaterialComponents");
        this.f14708d = new Rect();
        i iVar = new i(this);
        this.f14707c = iVar;
        TextPaint textPaint = iVar.f35312a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        b bVar = new b(context);
        this.f14709e = bVar;
        boolean f10 = f();
        b.a aVar = bVar.f14718b;
        if (f10) {
            intValue = aVar.f14733i.intValue();
        } else {
            intValue = aVar.f14731e.intValue();
        }
        if (f()) {
            intValue2 = aVar.f14734p.intValue();
        } else {
            intValue2 = aVar.f14732f.intValue();
        }
        this.f14706b = new g(new ed.k(ed.k.a(context, intValue, intValue2, new ed.a(0))));
        i();
        Context context2 = weakReference.get();
        if (context2 != null && iVar.f35318g != (dVar = new d(context2, aVar.f14730d.intValue()))) {
            iVar.b(dVar, context2);
            textPaint.setColor(aVar.f14729c.intValue());
            invalidateSelf();
            k();
            invalidateSelf();
        }
        if (aVar.f14738t != -2) {
            this.f14712p = ((int) Math.pow(10.0d, r11 - 1.0d)) - 1;
        } else {
            this.f14712p = aVar.u;
        }
        iVar.f35316e = true;
        k();
        invalidateSelf();
        iVar.f35316e = true;
        i();
        k();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        h();
        textPaint.setColor(aVar.f14729c.intValue());
        invalidateSelf();
        WeakReference<View> weakReference2 = this.f14716t;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = this.f14716t.get();
            WeakReference<FrameLayout> weakReference3 = this.u;
            if (weakReference3 != null) {
                frameLayout = weakReference3.get();
            } else {
                frameLayout = null;
            }
            j(view, frameLayout);
        }
        k();
        setVisible(aVar.B.booleanValue(), false);
    }

    @Override // xc.i.b
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        boolean z10;
        b bVar = this.f14709e;
        b.a aVar = bVar.f14718b;
        String str = aVar.f14736r;
        if (str != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        WeakReference<Context> weakReference = this.f14705a;
        if (z10) {
            int i10 = aVar.f14738t;
            if (i10 != -2 && str != null && str.length() > i10) {
                Context context = weakReference.get();
                if (context == null) {
                    return "";
                }
                str = String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i10 - 1), "…");
            }
            return str;
        }
        if (g()) {
            if (this.f14712p != -2 && e() > this.f14712p) {
                Context context2 = weakReference.get();
                if (context2 == null) {
                    return "";
                }
                return String.format(bVar.f14718b.f14739v, context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f14712p), "+");
            }
            return NumberFormat.getInstance(bVar.f14718b.f14739v).format(e());
        }
        return null;
    }

    public final CharSequence c() {
        boolean z10;
        Context context;
        if (!isVisible()) {
            return null;
        }
        b bVar = this.f14709e;
        b.a aVar = bVar.f14718b;
        String str = aVar.f14736r;
        if (str != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            CharSequence charSequence = aVar.f14740w;
            if (charSequence != null) {
                return charSequence;
            }
            return str;
        }
        if (g()) {
            if (bVar.f14718b.f14742y == 0 || (context = this.f14705a.get()) == null) {
                return null;
            }
            int i10 = this.f14712p;
            b.a aVar2 = bVar.f14718b;
            if (i10 != -2) {
                int e10 = e();
                int i11 = this.f14712p;
                if (e10 > i11) {
                    return context.getString(aVar2.f14743z, Integer.valueOf(i11));
                }
            }
            return context.getResources().getQuantityString(aVar2.f14742y, e(), Integer.valueOf(e()));
        }
        return bVar.f14718b.f14741x;
    }

    public final FrameLayout d() {
        WeakReference<FrameLayout> weakReference = this.u;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        String b9;
        int round;
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.f14706b.draw(canvas);
            if (f() && (b9 = b()) != null) {
                Rect rect = new Rect();
                i iVar = this.f14707c;
                iVar.f35312a.getTextBounds(b9, 0, b9.length(), rect);
                float exactCenterY = this.f14711i - rect.exactCenterY();
                float f10 = this.f14710f;
                if (rect.bottom <= 0) {
                    round = (int) exactCenterY;
                } else {
                    round = Math.round(exactCenterY);
                }
                canvas.drawText(b9, f10, round, iVar.f35312a);
            }
        }
    }

    public final int e() {
        boolean z10;
        int i10 = this.f14709e.f14718b.f14737s;
        if (i10 != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return 0;
        }
        return i10;
    }

    public final boolean f() {
        boolean z10;
        if (this.f14709e.f14718b.f14736r != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || g()) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        boolean z10;
        boolean z11;
        b.a aVar = this.f14709e.f14718b;
        if (aVar.f14736r != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (aVar.f14737s != -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f14709e.f14718b.f14735q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f14708d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f14708d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        ColorStateList valueOf = ColorStateList.valueOf(this.f14709e.f14718b.f14728b.intValue());
        g gVar = this.f14706b;
        if (gVar.f12790a.f12810c != valueOf) {
            gVar.k(valueOf);
            invalidateSelf();
        }
    }

    public final void i() {
        int intValue;
        int intValue2;
        Context context = this.f14705a.get();
        if (context == null) {
            return;
        }
        boolean f10 = f();
        b bVar = this.f14709e;
        if (f10) {
            intValue = bVar.f14718b.f14733i.intValue();
        } else {
            intValue = bVar.f14718b.f14731e.intValue();
        }
        if (f()) {
            intValue2 = bVar.f14718b.f14734p.intValue();
        } else {
            intValue2 = bVar.f14718b.f14732f.intValue();
        }
        this.f14706b.setShapeAppearanceModel(new ed.k(ed.k.a(context, intValue, intValue2, new ed.a(0))));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    public final void j(@NonNull View view, FrameLayout frameLayout) {
        this.f14716t = new WeakReference<>(view);
        this.u = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        k();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        View view;
        float f10;
        float f11;
        float f12;
        int intValue;
        float f13;
        float f14;
        float f15;
        float y10;
        float x10;
        float f16;
        float f17;
        float f18;
        int i10;
        float f19;
        float f20;
        WeakReference<Context> weakReference = this.f14705a;
        Context context = weakReference.get();
        WeakReference<View> weakReference2 = this.f14716t;
        FrameLayout frameLayout = null;
        if (weakReference2 != null) {
            view = weakReference2.get();
        } else {
            view = null;
        }
        if (context != null && view != null) {
            Rect rect = new Rect();
            Rect rect2 = this.f14708d;
            rect.set(rect2);
            Rect rect3 = new Rect();
            view.getDrawingRect(rect3);
            WeakReference<FrameLayout> weakReference3 = this.u;
            if (weakReference3 != null) {
                frameLayout = weakReference3.get();
            }
            if (frameLayout != null) {
                frameLayout.offsetDescendantRectToMyCoords(view, rect3);
            }
            boolean f21 = f();
            b bVar = this.f14709e;
            if (f21) {
                f10 = bVar.f14720d;
            } else {
                f10 = bVar.f14719c;
            }
            this.f14713q = f10;
            if (f10 != -1.0f) {
                this.f14714r = f10;
                this.f14715s = f10;
            } else {
                if (f()) {
                    f11 = bVar.f14723g;
                } else {
                    f11 = bVar.f14721e;
                }
                this.f14714r = Math.round(f11 / 2.0f);
                if (f()) {
                    f12 = bVar.h;
                } else {
                    f12 = bVar.f14722f;
                }
                this.f14715s = Math.round(f12 / 2.0f);
            }
            if (f()) {
                String b9 = b();
                float f22 = this.f14714r;
                i iVar = this.f14707c;
                if (!iVar.f35316e) {
                    f19 = iVar.f35314c;
                } else {
                    iVar.a(b9);
                    f19 = iVar.f35314c;
                }
                this.f14714r = Math.max(f22, (f19 / 2.0f) + bVar.f14718b.C.intValue());
                float f23 = this.f14715s;
                if (!iVar.f35316e) {
                    f20 = iVar.f35315d;
                } else {
                    iVar.a(b9);
                    f20 = iVar.f35315d;
                }
                float max = Math.max(f23, (f20 / 2.0f) + bVar.f14718b.D.intValue());
                this.f14715s = max;
                this.f14714r = Math.max(this.f14714r, max);
            }
            int intValue2 = bVar.f14718b.F.intValue();
            boolean f24 = f();
            b.a aVar = bVar.f14718b;
            if (f24) {
                intValue2 = aVar.H.intValue();
                Context context2 = weakReference.get();
                if (context2 != null) {
                    intValue2 = ec.a.b(ec.a.a(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), intValue2, intValue2 - aVar.K.intValue());
                }
            }
            int i11 = bVar.f14726k;
            if (i11 == 0) {
                intValue2 -= Math.round(this.f14715s);
            }
            int intValue3 = aVar.J.intValue() + intValue2;
            int intValue4 = aVar.A.intValue();
            if (intValue4 != 8388691 && intValue4 != 8388693) {
                this.f14711i = rect3.top + intValue3;
            } else {
                this.f14711i = rect3.bottom - intValue3;
            }
            if (f()) {
                intValue = aVar.G.intValue();
            } else {
                intValue = aVar.E.intValue();
            }
            boolean z10 = true;
            if (i11 == 1) {
                if (f()) {
                    i10 = bVar.f14725j;
                } else {
                    i10 = bVar.f14724i;
                }
                intValue += i10;
            }
            int intValue5 = aVar.I.intValue() + intValue;
            int intValue6 = aVar.A.intValue();
            if (intValue6 != 8388659 && intValue6 != 8388691) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.e.d(view) == 0) {
                    f18 = (rect3.right + this.f14714r) - intValue5;
                } else {
                    f18 = (rect3.left - this.f14714r) + intValue5;
                }
                this.f14710f = f18;
            } else {
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                if (e0.e.d(view) == 0) {
                    f13 = (rect3.left - this.f14714r) + intValue5;
                } else {
                    f13 = (rect3.right + this.f14714r) - intValue5;
                }
                this.f14710f = f13;
            }
            if (aVar.L.booleanValue()) {
                View d5 = d();
                if (d5 == null) {
                    if (view.getParent() instanceof View) {
                        float y11 = view.getY();
                        f15 = view.getX();
                        View view2 = (View) view.getParent();
                        f14 = y11;
                        d5 = view2;
                        y10 = d5.getY() + (this.f14711i - this.f14715s) + f14;
                        x10 = d5.getX() + (this.f14710f - this.f14714r) + f15;
                        if (!(d5.getParent() instanceof View)) {
                            f16 = ((this.f14711i + this.f14715s) - (((View) d5.getParent()).getHeight() - d5.getY())) + f14;
                        } else {
                            f16 = 0.0f;
                        }
                        if (!(d5.getParent() instanceof View)) {
                            f17 = ((this.f14710f + this.f14714r) - (((View) d5.getParent()).getWidth() - d5.getX())) + f15;
                        } else {
                            f17 = 0.0f;
                        }
                        if (y10 < 0.0f) {
                            this.f14711i = Math.abs(y10) + this.f14711i;
                        }
                        if (x10 < 0.0f) {
                            this.f14710f = Math.abs(x10) + this.f14710f;
                        }
                        if (f16 > 0.0f) {
                            this.f14711i -= Math.abs(f16);
                        }
                        if (f17 > 0.0f) {
                            this.f14710f -= Math.abs(f17);
                        }
                    }
                } else {
                    FrameLayout d10 = d();
                    if (d10 == null || d10.getId() != R.id.mtrl_anchor_parent) {
                        z10 = false;
                    }
                    if (z10) {
                        if (d5.getParent() instanceof View) {
                            f14 = d5.getY();
                            f15 = d5.getX();
                            d5 = (View) d5.getParent();
                        }
                    } else {
                        f14 = 0.0f;
                        f15 = 0.0f;
                    }
                    y10 = d5.getY() + (this.f14711i - this.f14715s) + f14;
                    x10 = d5.getX() + (this.f14710f - this.f14714r) + f15;
                    if (!(d5.getParent() instanceof View)) {
                    }
                    if (!(d5.getParent() instanceof View)) {
                    }
                    if (y10 < 0.0f) {
                    }
                    if (x10 < 0.0f) {
                    }
                    if (f16 > 0.0f) {
                    }
                    if (f17 > 0.0f) {
                    }
                }
            }
            float f25 = this.f14710f;
            float f26 = this.f14711i;
            float f27 = this.f14714r;
            float f28 = this.f14715s;
            rect2.set((int) (f25 - f27), (int) (f26 - f28), (int) (f25 + f27), (int) (f26 + f28));
            float f29 = this.f14713q;
            g gVar = this.f14706b;
            if (f29 != -1.0f) {
                gVar.setShapeAppearanceModel(gVar.f12790a.f12808a.e(f29));
            }
            if (!rect.equals(rect2)) {
                gVar.setBounds(rect2);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable, xc.i.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        b bVar = this.f14709e;
        bVar.f14717a.f14735q = i10;
        bVar.f14718b.f14735q = i10;
        this.f14707c.f35312a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
