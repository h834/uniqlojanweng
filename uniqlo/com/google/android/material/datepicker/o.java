package com.google.android.material.datepicker;

import android.view.View;
import com.google.android.material.datepicker.j;

/* compiled from: MaterialCalendar.java */
/* loaded from: classes2.dex */
public final class o implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f9265a;

    public o(j jVar) {
        this.f9265a = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f9265a;
        j.d dVar = jVar.f9249l0;
        j.d dVar2 = j.d.YEAR;
        if (dVar == dVar2) {
            jVar.u0(j.d.DAY);
        } else if (dVar == j.d.DAY) {
            jVar.u0(dVar2);
        }
    }
}
