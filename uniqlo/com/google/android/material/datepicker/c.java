package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CalendarStyle.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final b f9222a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final b f9223b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final b f9224c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final b f9225d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final b f9226e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final b f9227f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final b f9228g;

    @NonNull
    public final Paint h;

    public c(@NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(bd.b.c(R.attr.materialCalendarStyle, context, j.class.getCanonicalName()).data, ac.g.C);
        this.f9222a = b.a(context, obtainStyledAttributes.getResourceId(4, 0));
        this.f9228g = b.a(context, obtainStyledAttributes.getResourceId(2, 0));
        this.f9223b = b.a(context, obtainStyledAttributes.getResourceId(3, 0));
        this.f9224c = b.a(context, obtainStyledAttributes.getResourceId(5, 0));
        ColorStateList a10 = bd.c.a(context, obtainStyledAttributes, 7);
        this.f9225d = b.a(context, obtainStyledAttributes.getResourceId(9, 0));
        this.f9226e = b.a(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f9227f = b.a(context, obtainStyledAttributes.getResourceId(10, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(a10.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
