package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import ed.g;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: CalendarItemStyle.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Rect f9216a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f9217b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f9218c;

    /* renamed from: d, reason: collision with root package name */
    public final ColorStateList f9219d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9220e;

    /* renamed from: f, reason: collision with root package name */
    public final ed.k f9221f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, ed.k kVar, @NonNull Rect rect) {
        u0.g.b(rect.left);
        u0.g.b(rect.top);
        u0.g.b(rect.right);
        u0.g.b(rect.bottom);
        this.f9216a = rect;
        this.f9217b = colorStateList2;
        this.f9218c = colorStateList;
        this.f9219d = colorStateList3;
        this.f9220e = i10;
        this.f9221f = kVar;
    }

    @NonNull
    public static b a(@NonNull Context context, int i10) {
        boolean z10;
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        u0.g.a("Cannot create a CalendarItemStyle with a styleResId of 0", z10);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, ac.g.D);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList a10 = bd.c.a(context, obtainStyledAttributes, 4);
        ColorStateList a11 = bd.c.a(context, obtainStyledAttributes, 9);
        ColorStateList a12 = bd.c.a(context, obtainStyledAttributes, 7);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        ed.k kVar = new ed.k(ed.k.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new ed.a(0)));
        obtainStyledAttributes.recycle();
        return new b(a10, a11, a12, dimensionPixelSize, kVar, rect);
    }

    public final void b(@NonNull TextView textView) {
        ed.g gVar = new ed.g();
        ed.g gVar2 = new ed.g();
        ed.k kVar = this.f9221f;
        gVar.setShapeAppearanceModel(kVar);
        gVar2.setShapeAppearanceModel(kVar);
        gVar.k(this.f9218c);
        gVar.f12790a.f12817k = this.f9220e;
        gVar.invalidateSelf();
        g.b bVar = gVar.f12790a;
        ColorStateList colorStateList = bVar.f12811d;
        ColorStateList colorStateList2 = this.f9219d;
        if (colorStateList != colorStateList2) {
            bVar.f12811d = colorStateList2;
            gVar.onStateChange(gVar.getState());
        }
        ColorStateList colorStateList3 = this.f9217b;
        textView.setTextColor(colorStateList3);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList3.withAlpha(30), gVar, gVar2);
        Rect rect = this.f9216a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        e0.d.q(textView, insetDrawable);
    }
}
