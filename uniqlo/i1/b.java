package i1;

import android.view.View;
import android.widget.AdapterView;
import ij.v0;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import vt.a;
import yj.k;
import yj.l;

/* compiled from: AdapterViewBindingAdapter.java */
/* loaded from: classes.dex */
public final class b implements AdapterView.OnItemSelectedListener {

    /* renamed from: a, reason: collision with root package name */
    public final a f16745a;

    /* renamed from: b, reason: collision with root package name */
    public final h1.h f16746b = null;

    public b(mj.f fVar) {
        this.f16745a = fVar;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        boolean z10;
        a aVar = this.f16745a;
        if (aVar != null) {
            v0 v0Var = (v0) ((mj.f) aVar).f23231a;
            l loadingItemViewModel = v0Var.L;
            k kVar = v0Var.K;
            if (kVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                kVar.getClass();
                Intrinsics.checkNotNullParameter(loadingItemViewModel, "loadingItemViewModel");
                a.C0488a c0488a = vt.a.f33658a;
                c0488a.a("item: " + loadingItemViewModel.f37588d, new Object[0]);
                c0488a.a("item position: " + i10, new Object[0]);
                if (loadingItemViewModel.f37589e) {
                    loadingItemViewModel.f37589e = false;
                } else {
                    loadingItemViewModel.f37591i.s(true);
                    dr.f fVar = dr.f.f12276a;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    fVar.getClass();
                    kr.b bVar = sr.a.f31336b;
                    Objects.requireNonNull(timeUnit, "unit is null");
                    Objects.requireNonNull(bVar, "scheduler is null");
                    dr.d dVar = new dr.d(fVar, timeUnit, bVar);
                    Intrinsics.checkNotNullExpressionValue(dVar, "delay(...)");
                    or.a.a(or.c.j(dVar, null, new yj.j(loadingItemViewModel), 1), kVar.f29715i);
                }
            }
        }
        h1.h hVar = this.f16746b;
        if (hVar != null) {
            hVar.a();
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
        h1.h hVar = this.f16746b;
        if (hVar != null) {
            hVar.a();
        }
    }
}
