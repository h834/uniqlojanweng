package com.google.android.material.datepicker;

import android.view.View;
import com.google.android.material.datepicker.j;
import java.util.Calendar;

/* compiled from: YearGridAdapter.java */
/* loaded from: classes2.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f9235b;

    public f0(g0 g0Var, int i10) {
        this.f9235b = g0Var;
        this.f9234a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g0 g0Var = this.f9235b;
        v d5 = v.d(this.f9234a, g0Var.f9239d.f9248k0.f9283b);
        j<?> jVar = g0Var.f9239d;
        a aVar = jVar.f9246i0;
        v vVar = aVar.f9201a;
        Calendar calendar = vVar.f9282a;
        Calendar calendar2 = d5.f9282a;
        if (calendar2.compareTo(calendar) < 0) {
            d5 = vVar;
        } else {
            v vVar2 = aVar.f9202b;
            if (calendar2.compareTo(vVar2.f9282a) > 0) {
                d5 = vVar2;
            }
        }
        jVar.t0(d5);
        jVar.u0(j.d.DAY);
    }
}
