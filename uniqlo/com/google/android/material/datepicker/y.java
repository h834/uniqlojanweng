package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.j;
import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.p0;

/* compiled from: MonthsPagerAdapter.java */
/* loaded from: classes2.dex */
public final class y extends RecyclerView.f<a> {

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final com.google.android.material.datepicker.a f9299d;

    /* renamed from: e, reason: collision with root package name */
    public final d<?> f9300e;

    /* renamed from: f, reason: collision with root package name */
    public final f f9301f;

    /* renamed from: g, reason: collision with root package name */
    public final j.e f9302g;
    public final int h;

    /* compiled from: MonthsPagerAdapter.java */
    /* loaded from: classes2.dex */
    public static class a extends RecyclerView.d0 {
        public final TextView u;

        /* renamed from: v, reason: collision with root package name */
        public final MaterialCalendarGridView f9303v;

        public a(@NonNull LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.u = textView;
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            new v0.d0().e(textView, Boolean.TRUE);
            this.f9303v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (!z10) {
                textView.setVisibility(8);
            }
        }
    }

    public y(@NonNull ContextThemeWrapper contextThemeWrapper, d dVar, @NonNull com.google.android.material.datepicker.a aVar, f fVar, j.c cVar) {
        int i10;
        Calendar calendar = aVar.f9201a.f9282a;
        v vVar = aVar.f9204d;
        if (calendar.compareTo(vVar.f9282a) <= 0) {
            if (vVar.f9282a.compareTo(aVar.f9202b.f9282a) <= 0) {
                int i11 = w.f9289i;
                int i12 = j.f9244t0;
                int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i11;
                if (r.C0(contextThemeWrapper)) {
                    i10 = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
                } else {
                    i10 = 0;
                }
                this.h = dimensionPixelSize + i10;
                this.f9299d = aVar;
                this.f9300e = dVar;
                this.f9301f = fVar;
                this.f9302g = cVar;
                B();
                return;
            }
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return this.f9299d.f9207i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long n(int i10) {
        Calendar c10 = e0.c(this.f9299d.f9201a.f9282a);
        c10.add(2, i10);
        return new v(c10).f9282a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(@NonNull a aVar, int i10) {
        a aVar2 = aVar;
        com.google.android.material.datepicker.a aVar3 = this.f9299d;
        Calendar c10 = e0.c(aVar3.f9201a.f9282a);
        c10.add(2, i10);
        v vVar = new v(c10);
        aVar2.u.setText(vVar.h());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar2.f9303v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter() != null && vVar.equals(materialCalendarGridView.getAdapter().f9291a)) {
            materialCalendarGridView.invalidate();
            w adapter = materialCalendarGridView.getAdapter();
            Iterator<Long> it = adapter.f9293c.iterator();
            while (it.hasNext()) {
                adapter.e(materialCalendarGridView, it.next().longValue());
            }
            d<?> dVar = adapter.f9292b;
            if (dVar != null) {
                Iterator<Long> it2 = dVar.O().iterator();
                while (it2.hasNext()) {
                    adapter.e(materialCalendarGridView, it2.next().longValue());
                }
                adapter.f9293c = dVar.O();
            }
        } else {
            w wVar = new w(vVar, this.f9300e, aVar3, this.f9301f);
            materialCalendarGridView.setNumColumns(vVar.f9285d);
            materialCalendarGridView.setAdapter((ListAdapter) wVar);
        }
        materialCalendarGridView.setOnItemClickListener(new x(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    @NonNull
    public final RecyclerView.d0 u(@NonNull RecyclerView recyclerView, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, (ViewGroup) recyclerView, false);
        if (r.C0(recyclerView.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.o(-1, this.h));
            return new a(linearLayout, true);
        }
        return new a(linearLayout, false);
    }
}
