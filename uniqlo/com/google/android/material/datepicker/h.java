package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* compiled from: MaterialCalendar.java */
/* loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f9240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f9241b;

    public h(j jVar, y yVar) {
        this.f9241b = jVar;
        this.f9240a = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f9241b;
        int a12 = ((LinearLayoutManager) jVar.f9252o0.getLayoutManager()).a1() - 1;
        if (a12 >= 0) {
            Calendar c10 = e0.c(this.f9240a.f9299d.f9201a.f9282a);
            c10.add(2, a12);
            jVar.t0(new v(c10));
        }
    }
}
