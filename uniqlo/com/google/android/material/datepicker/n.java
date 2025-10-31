package com.google.android.material.datepicker;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: MaterialCalendar.java */
/* loaded from: classes2.dex */
public final class n extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f9262a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f9263b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f9264c;

    public n(j jVar, y yVar, MaterialButton materialButton) {
        this.f9264c = jVar;
        this.f9262a = yVar;
        this.f9263b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(int i10, @NonNull RecyclerView recyclerView) {
        if (i10 == 0) {
            recyclerView.announceForAccessibility(this.f9263b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void b(@NonNull RecyclerView recyclerView, int i10, int i11) {
        int a12;
        j jVar = this.f9264c;
        if (i10 < 0) {
            a12 = ((LinearLayoutManager) jVar.f9252o0.getLayoutManager()).Z0();
        } else {
            a12 = ((LinearLayoutManager) jVar.f9252o0.getLayoutManager()).a1();
        }
        y yVar = this.f9262a;
        Calendar c10 = e0.c(yVar.f9299d.f9201a.f9282a);
        c10.add(2, a12);
        jVar.f9248k0 = new v(c10);
        Calendar c11 = e0.c(yVar.f9299d.f9201a.f9282a);
        c11.add(2, a12);
        c11.set(5, 1);
        Calendar c12 = e0.c(c11);
        c12.get(2);
        c12.get(1);
        c12.getMaximum(7);
        c12.getActualMaximum(5);
        c12.getTimeInMillis();
        this.f9263b.setText(e0.b("yMMMM", Locale.getDefault()).format(new Date(c12.getTimeInMillis())));
    }
}
