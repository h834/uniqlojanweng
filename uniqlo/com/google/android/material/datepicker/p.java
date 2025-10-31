package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* compiled from: MaterialCalendar.java */
/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f9266a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f9267b;

    public p(j jVar, y yVar) {
        this.f9267b = jVar;
        this.f9266a = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f9267b;
        int Z0 = ((LinearLayoutManager) jVar.f9252o0.getLayoutManager()).Z0() + 1;
        if (Z0 < jVar.f9252o0.getAdapter().m()) {
            Calendar c10 = e0.c(this.f9266a.f9299d.f9201a.f9282a);
            c10.add(2, Z0);
            jVar.t0(new v(c10));
        }
    }
}
