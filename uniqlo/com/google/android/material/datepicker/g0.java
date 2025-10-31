package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: YearGridAdapter.java */
/* loaded from: classes2.dex */
public final class g0 extends RecyclerView.f<a> {

    /* renamed from: d, reason: collision with root package name */
    public final j<?> f9239d;

    /* compiled from: YearGridAdapter.java */
    /* loaded from: classes2.dex */
    public static class a extends RecyclerView.d0 {
        public final TextView u;

        public a(TextView textView) {
            super(textView);
            this.u = textView;
        }
    }

    public g0(j<?> jVar) {
        this.f9239d = jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return this.f9239d.f9246i0.f9206f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(@NonNull a aVar, int i10) {
        String format;
        b bVar;
        j<?> jVar = this.f9239d;
        int i11 = jVar.f9246i0.f9201a.f9284c + i10;
        String format2 = String.format(Locale.getDefault(), "%d", Integer.valueOf(i11));
        TextView textView = aVar.u;
        textView.setText(format2);
        Context context = textView.getContext();
        if (e0.d().get(1) == i11) {
            format = String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i11));
        } else {
            format = String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i11));
        }
        textView.setContentDescription(format);
        c cVar = jVar.f9250m0;
        Calendar d5 = e0.d();
        if (d5.get(1) == i11) {
            bVar = cVar.f9227f;
        } else {
            bVar = cVar.f9225d;
        }
        Iterator<Long> it = jVar.f9245h0.O().iterator();
        while (it.hasNext()) {
            d5.setTimeInMillis(it.next().longValue());
            if (d5.get(1) == i11) {
                bVar = cVar.f9226e;
            }
        }
        bVar.b(textView);
        textView.setOnClickListener(new f0(this, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    @NonNull
    public final RecyclerView.d0 u(@NonNull RecyclerView recyclerView, int i10) {
        return new a((TextView) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_year, (ViewGroup) recyclerView, false));
    }
}
