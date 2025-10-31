package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* compiled from: MaterialCalendar.java */
/* loaded from: classes2.dex */
public final class l extends RecyclerView.m {

    /* renamed from: a, reason: collision with root package name */
    public final Calendar f9258a = e0.e(null);

    /* renamed from: b, reason: collision with root package name */
    public final Calendar f9259b = e0.e(null);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f9260c;

    public l(j jVar) {
        this.f9260c = jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void e(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        Long l10;
        int i10;
        int width;
        if ((recyclerView.getAdapter() instanceof g0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            g0 g0Var = (g0) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            j jVar = this.f9260c;
            for (u0.c<Long, Long> cVar : jVar.f9245h0.m()) {
                Long l11 = cVar.f31955a;
                if (l11 != null && (l10 = cVar.f31956b) != null) {
                    long longValue = l11.longValue();
                    Calendar calendar = this.f9258a;
                    calendar.setTimeInMillis(longValue);
                    long longValue2 = l10.longValue();
                    Calendar calendar2 = this.f9259b;
                    calendar2.setTimeInMillis(longValue2);
                    int i11 = calendar.get(1) - g0Var.f9239d.f9246i0.f9201a.f9284c;
                    int i12 = calendar2.get(1) - g0Var.f9239d.f9246i0.f9201a.f9284c;
                    View B = gridLayoutManager.B(i11);
                    View B2 = gridLayoutManager.B(i12);
                    int i13 = gridLayoutManager.N;
                    int i14 = i11 / i13;
                    int i15 = i12 / i13;
                    for (int i16 = i14; i16 <= i15; i16++) {
                        View B3 = gridLayoutManager.B(gridLayoutManager.N * i16);
                        if (B3 != null) {
                            int top = B3.getTop() + jVar.f9250m0.f9225d.f9216a.top;
                            int bottom = B3.getBottom() - jVar.f9250m0.f9225d.f9216a.bottom;
                            if (i16 == i14 && B != null) {
                                i10 = (B.getWidth() / 2) + B.getLeft();
                            } else {
                                i10 = 0;
                            }
                            if (i16 == i15 && B2 != null) {
                                width = (B2.getWidth() / 2) + B2.getLeft();
                            } else {
                                width = recyclerView.getWidth();
                            }
                            canvas.drawRect(i10, top, width, bottom, jVar.f9250m0.h);
                        }
                    }
                }
            }
        }
    }
}
