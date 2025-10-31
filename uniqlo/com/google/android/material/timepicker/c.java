package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.uniqlo.sg.catalogue.R;
import ed.g;
import ed.i;
import ed.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: RadialViewGroup.java */
/* loaded from: classes2.dex */
public class c extends ConstraintLayout {
    public g A;

    /* renamed from: y, reason: collision with root package name */
    public final n1.g f9643y;

    /* renamed from: z, reason: collision with root package name */
    public int f9644z;

    public c(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            view.setId(e0.e.a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            n1.g gVar = this.f9643y;
            handler.removeCallbacks(gVar);
            handler.post(gVar);
        }
    }

    public void i() {
        int i10;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.c(this);
        HashMap hashMap = new HashMap();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i12 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i12 == null) {
                    i12 = 1;
                }
                if (!hashMap.containsKey(i12)) {
                    hashMap.put(i12, new ArrayList());
                }
                ((List) hashMap.get(i12)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List list = (List) entry.getValue();
            if (((Integer) entry.getKey()).intValue() == 2) {
                i10 = Math.round(this.f9644z * 0.66f);
            } else {
                i10 = this.f9644z;
            }
            Iterator it = list.iterator();
            float f10 = 0.0f;
            while (it.hasNext()) {
                c.b bVar = cVar.g(((View) it.next()).getId()).f2880d;
                bVar.f2931z = R.id.circle_center;
                bVar.A = i10;
                bVar.B = f10;
                f10 += 360.0f / list.size();
            }
        }
        cVar.a(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        i();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            n1.g gVar = this.f9643y;
            handler.removeCallbacks(gVar);
            handler.post(gVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i10) {
        this.A.k(ColorStateList.valueOf(i10));
    }

    public c(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        g gVar = new g();
        this.A = gVar;
        i iVar = new i(0.5f);
        k kVar = gVar.f12790a.f12808a;
        kVar.getClass();
        k.a aVar = new k.a(kVar);
        aVar.f12845e = iVar;
        aVar.f12846f = iVar;
        aVar.f12847g = iVar;
        aVar.h = iVar;
        gVar.setShapeAppearanceModel(new k(aVar));
        this.A.k(ColorStateList.valueOf(-1));
        g gVar2 = this.A;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.q(this, gVar2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.K, i10, 0);
        this.f9644z = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f9643y = new n1.g(this, 15);
        obtainStyledAttributes.recycle();
    }
}
