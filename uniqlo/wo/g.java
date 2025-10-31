package wo;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import ij.lk;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f34856a;

    public g(ConstraintLayout constraintLayout, i iVar) {
        this.f34856a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f34856a;
        int size = iVar.C0.f14955d.size();
        if (size != 1 && size != 2) {
            if (size == 3) {
                lk lkVar = iVar.A0;
                if (lkVar != null) {
                    int dimensionPixelOffset = iVar.x().getDimensionPixelOffset(R.dimen.l_spacing) + lkVar.D.getHeight();
                    lk lkVar2 = iVar.A0;
                    if (lkVar2 != null) {
                        int dimensionPixelOffset2 = iVar.x().getDimensionPixelOffset(R.dimen.m_spacing) + lkVar2.C.getHeight();
                        lk lkVar3 = iVar.A0;
                        if (lkVar3 != null) {
                            lkVar3.F.setPadding(0, dimensionPixelOffset, 0, dimensionPixelOffset2);
                            return;
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            return;
        }
        int dimensionPixelOffset3 = iVar.x().getDimensionPixelOffset(R.dimen.l_spacing);
        int dimensionPixelOffset4 = iVar.x().getDimensionPixelOffset(R.dimen.m_spacing);
        lk lkVar4 = iVar.A0;
        if (lkVar4 != null) {
            lkVar4.F.setPadding(0, dimensionPixelOffset3, 0, dimensionPixelOffset4);
        } else {
            Intrinsics.k("binding");
            throw null;
        }
    }
}
