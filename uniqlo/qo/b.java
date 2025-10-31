package qo;

import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.lj;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28636a;

    public b(RecyclerView recyclerView, a aVar) {
        this.f28636a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f28636a;
        lj ljVar = aVar.E0;
        if (ljVar != null) {
            int dimensionPixelOffset = aVar.x().getDimensionPixelOffset(R.dimen.m_spacing) + ljVar.H.getHeight();
            lj ljVar2 = aVar.E0;
            if (ljVar2 != null) {
                int height = ljVar2.C.getHeight();
                lj ljVar3 = aVar.E0;
                if (ljVar3 != null) {
                    ljVar3.J.setPadding(0, dimensionPixelOffset, 0, height);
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
}
