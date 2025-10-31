package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: MonthAdapter.java */
/* loaded from: classes2.dex */
public final class w extends BaseAdapter {

    /* renamed from: i, reason: collision with root package name */
    public static final int f9289i = e0.e(null).getMaximum(4);

    /* renamed from: p, reason: collision with root package name */
    public static final int f9290p = (e0.e(null).getMaximum(7) + e0.e(null).getMaximum(5)) - 1;

    /* renamed from: a, reason: collision with root package name */
    public final v f9291a;

    /* renamed from: b, reason: collision with root package name */
    public final d<?> f9292b;

    /* renamed from: c, reason: collision with root package name */
    public Collection<Long> f9293c;

    /* renamed from: d, reason: collision with root package name */
    public c f9294d;

    /* renamed from: e, reason: collision with root package name */
    public final a f9295e;

    /* renamed from: f, reason: collision with root package name */
    public final f f9296f;

    public w(v vVar, d<?> dVar, a aVar, f fVar) {
        this.f9291a = vVar;
        this.f9292b = dVar;
        this.f9295e = aVar;
        this.f9296f = fVar;
        this.f9293c = dVar.O();
    }

    public final int b() {
        int i10 = this.f9295e.f9205e;
        v vVar = this.f9291a;
        Calendar calendar = vVar.f9282a;
        int i11 = calendar.get(7);
        if (i10 <= 0) {
            i10 = calendar.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        if (i12 < 0) {
            return i12 + vVar.f9285d;
        }
        return i12;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i10) {
        if (i10 >= b()) {
            int b9 = b();
            v vVar = this.f9291a;
            if (i10 <= (b9 + vVar.f9286e) - 1) {
                int b10 = (i10 - b()) + 1;
                Calendar c10 = e0.c(vVar.f9282a);
                c10.set(5, b10);
                return Long.valueOf(c10.getTimeInMillis());
            }
            return null;
        }
        return null;
    }

    public final void d(TextView textView, long j10, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String format;
        b bVar;
        boolean z14;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z15 = true;
        if (e0.d().getTimeInMillis() == j10) {
            z10 = true;
        } else {
            z10 = false;
        }
        d<?> dVar = this.f9292b;
        Iterator<u0.c<Long, Long>> it = dVar.m().iterator();
        while (true) {
            if (it.hasNext()) {
                Long l10 = it.next().f31955a;
                if (l10 != null && l10.longValue() == j10) {
                    z11 = true;
                    break;
                }
            } else {
                z11 = false;
                break;
            }
        }
        Iterator<u0.c<Long, Long>> it2 = dVar.m().iterator();
        while (true) {
            if (it2.hasNext()) {
                Long l11 = it2.next().f31956b;
                if (l11 != null && l11.longValue() == j10) {
                    z12 = true;
                    break;
                }
            } else {
                z12 = false;
                break;
            }
        }
        Calendar d5 = e0.d();
        Calendar e10 = e0.e(null);
        e10.setTimeInMillis(j10);
        if (d5.get(1) == e10.get(1)) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            format = e0.b("MMMMEEEEd", Locale.getDefault()).format(new Date(j10));
        } else {
            format = e0.b("yMMMMEEEEd", Locale.getDefault()).format(new Date(j10));
        }
        if (z10) {
            format = String.format(context.getString(R.string.mtrl_picker_today_description), format);
        }
        if (z11) {
            format = String.format(context.getString(R.string.mtrl_picker_start_date_description), format);
        } else if (z12) {
            format = String.format(context.getString(R.string.mtrl_picker_end_date_description), format);
        }
        textView.setContentDescription(format);
        if (this.f9295e.f9203c.K(j10)) {
            textView.setEnabled(true);
            Iterator<Long> it3 = dVar.O().iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (e0.a(j10) == e0.a(it3.next().longValue())) {
                        z14 = true;
                        break;
                    }
                } else {
                    z14 = false;
                    break;
                }
            }
            textView.setSelected(z14);
            if (z14) {
                bVar = this.f9294d.f9223b;
            } else {
                if (e0.d().getTimeInMillis() != j10) {
                    z15 = false;
                }
                if (z15) {
                    bVar = this.f9294d.f9224c;
                } else {
                    bVar = this.f9294d.f9222a;
                }
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f9294d.f9228g;
        }
        if (this.f9296f != null && i10 != -1) {
            int i11 = this.f9291a.f9284c;
            bVar.b(textView);
            textView.setCompoundDrawables(null, null, null, null);
            textView.setContentDescription(format);
            return;
        }
        bVar.b(textView);
    }

    public final void e(MaterialCalendarGridView materialCalendarGridView, long j10) {
        v e10 = v.e(j10);
        v vVar = this.f9291a;
        if (e10.equals(vVar)) {
            Calendar c10 = e0.c(vVar.f9282a);
            c10.setTimeInMillis(j10);
            int i10 = c10.get(5);
            d((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.getAdapter().b() + (i10 - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j10, i10);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f9290p;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10 / this.f9291a.f9285d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    @Override // android.widget.Adapter
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View getView(int i10, View view, @NonNull ViewGroup viewGroup) {
        int i11;
        Long item;
        Context context = viewGroup.getContext();
        if (this.f9294d == null) {
            this.f9294d = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int b9 = i10 - b();
        if (b9 >= 0) {
            v vVar = this.f9291a;
            if (b9 < vVar.f9286e) {
                i11 = b9 + 1;
                textView.setTag(vVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                item = getItem(i10);
                if (item != null) {
                    d(textView, item.longValue(), i11);
                }
                return textView;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        i11 = -1;
        item = getItem(i10);
        if (item != null) {
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
