package qo;

import android.view.View;
import android.widget.AdapterView;
import ij.kx;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterTaxonomySectionCell.kt */
/* loaded from: classes2.dex */
public final class z0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f28794a;

    public z0(g1 g1Var) {
        this.f28794a = g1Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        boolean z10;
        g1 g1Var = this.f28794a;
        if (g1Var.f28670n) {
            g1Var.f28670n = false;
            if (i10 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            g1Var.A(z10);
            if (i10 == 0) {
                kx kxVar = g1Var.f28668l;
                if (kxVar != null) {
                    kxVar.D.setSelection(0);
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            }
            g1Var.f28666j.z(em.c.GENDER, (Integer) g1Var.f28673q.get(i10));
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
