package kc;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.button.MaterialButton;
import com.uniqlo.sg.catalogue.R;
import ed.g;
import ed.k;
import ed.o;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;

/* compiled from: MaterialButtonHelper.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final MaterialButton f20818a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public k f20819b;

    /* renamed from: c, reason: collision with root package name */
    public int f20820c;

    /* renamed from: d, reason: collision with root package name */
    public int f20821d;

    /* renamed from: e, reason: collision with root package name */
    public int f20822e;

    /* renamed from: f, reason: collision with root package name */
    public int f20823f;

    /* renamed from: g, reason: collision with root package name */
    public int f20824g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f20825i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f20826j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f20827k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f20828l;

    /* renamed from: m, reason: collision with root package name */
    public g f20829m;

    /* renamed from: q, reason: collision with root package name */
    public boolean f20833q;

    /* renamed from: s, reason: collision with root package name */
    public RippleDrawable f20835s;

    /* renamed from: t, reason: collision with root package name */
    public int f20836t;

    /* renamed from: n, reason: collision with root package name */
    public boolean f20830n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f20831o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f20832p = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f20834r = true;

    public a(MaterialButton materialButton, @NonNull k kVar) {
        this.f20818a = materialButton;
        this.f20819b = kVar;
    }

    public final o a() {
        RippleDrawable rippleDrawable = this.f20835s;
        if (rippleDrawable != null && rippleDrawable.getNumberOfLayers() > 1) {
            if (this.f20835s.getNumberOfLayers() > 2) {
                return (o) this.f20835s.getDrawable(2);
            }
            return (o) this.f20835s.getDrawable(1);
        }
        return null;
    }

    public final g b(boolean z10) {
        RippleDrawable rippleDrawable = this.f20835s;
        if (rippleDrawable != null && rippleDrawable.getNumberOfLayers() > 0) {
            return (g) ((LayerDrawable) ((InsetDrawable) this.f20835s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
        }
        return null;
    }

    public final void c(@NonNull k kVar) {
        this.f20819b = kVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d(int i10, int i11) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        MaterialButton materialButton = this.f20818a;
        int f10 = e0.e.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int e10 = e0.e.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i12 = this.f20822e;
        int i13 = this.f20823f;
        this.f20823f = i11;
        this.f20822e = i10;
        if (!this.f20831o) {
            e();
        }
        e0.e.k(materialButton, f10, (paddingTop + i10) - i12, e10, (paddingBottom + i11) - i13);
    }

    public final void e() {
        int i10;
        g gVar = new g(this.f20819b);
        MaterialButton materialButton = this.f20818a;
        gVar.i(materialButton.getContext());
        a.b.h(gVar, this.f20826j);
        PorterDuff.Mode mode = this.f20825i;
        if (mode != null) {
            a.b.i(gVar, mode);
        }
        float f10 = this.h;
        ColorStateList colorStateList = this.f20827k;
        gVar.f12790a.f12817k = f10;
        gVar.invalidateSelf();
        g.b bVar = gVar.f12790a;
        if (bVar.f12811d != colorStateList) {
            bVar.f12811d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f20819b);
        gVar2.setTint(0);
        float f11 = this.h;
        if (this.f20830n) {
            i10 = rc.a.b(materialButton, R.attr.colorSurface);
        } else {
            i10 = 0;
        }
        gVar2.f12790a.f12817k = f11;
        gVar2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(i10);
        g.b bVar2 = gVar2.f12790a;
        if (bVar2.f12811d != valueOf) {
            bVar2.f12811d = valueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f20819b);
        this.f20829m = gVar3;
        a.b.g(gVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(cd.a.c(this.f20828l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f20820c, this.f20822e, this.f20821d, this.f20823f), this.f20829m);
        this.f20835s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g b9 = b(false);
        if (b9 != null) {
            b9.j(this.f20836t);
            b9.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        int i10 = 0;
        g b9 = b(false);
        g b10 = b(true);
        if (b9 != null) {
            float f10 = this.h;
            ColorStateList colorStateList = this.f20827k;
            b9.f12790a.f12817k = f10;
            b9.invalidateSelf();
            g.b bVar = b9.f12790a;
            if (bVar.f12811d != colorStateList) {
                bVar.f12811d = colorStateList;
                b9.onStateChange(b9.getState());
            }
            if (b10 != null) {
                float f11 = this.h;
                if (this.f20830n) {
                    i10 = rc.a.b(this.f20818a, R.attr.colorSurface);
                }
                b10.f12790a.f12817k = f11;
                b10.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(i10);
                g.b bVar2 = b10.f12790a;
                if (bVar2.f12811d != valueOf) {
                    bVar2.f12811d = valueOf;
                    b10.onStateChange(b10.getState());
                }
            }
        }
    }
}
