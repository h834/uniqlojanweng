package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.j;
import java.util.Iterator;

/* compiled from: MonthsPagerAdapter.java */
/* loaded from: classes2.dex */
public final class x implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f9297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f9298b;

    public x(y yVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f9298b = yVar;
        this.f9297a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        boolean z10;
        MaterialCalendarGridView materialCalendarGridView = this.f9297a;
        if (i10 >= materialCalendarGridView.getAdapter().b() && i10 <= (r2.b() + r2.f9291a.f9286e) - 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            j.e eVar = this.f9298b.f9302g;
            long longValue = materialCalendarGridView.getAdapter().getItem(i10).longValue();
            j jVar = j.this;
            if (jVar.f9246i0.f9203c.K(longValue)) {
                jVar.f9245h0.i();
                Iterator it = jVar.f9215f0.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).a(jVar.f9245h0.Q());
                }
                jVar.f9252o0.getAdapter().p();
                RecyclerView recyclerView = jVar.f9251n0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().p();
                }
            }
        }
    }
}
