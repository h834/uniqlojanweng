package qo;

import android.view.View;
import android.widget.AdapterView;
import ij.kx;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterTaxonomySectionCell.kt */
/* loaded from: classes2.dex */
public final class y0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f28790a;

    public y0(g1 g1Var) {
        this.f28790a = g1Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        int i11;
        g1 g1Var = this.f28790a;
        if (g1Var.f28670n) {
            g1Var.f28670n = false;
            kx kxVar = g1Var.f28668l;
            if (kxVar != null) {
                if (i10 != 0) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                kxVar.I.setVisibility(i11);
                if (i10 == 0) {
                    kx kxVar2 = g1Var.f28668l;
                    if (kxVar2 != null) {
                        kxVar2.J.setSelection(0);
                    } else {
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                }
                g1Var.f28666j.z(em.c.CATEGORY, (Integer) g1Var.f28676t.get(i10));
                return;
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
