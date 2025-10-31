package zo;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import zo.a;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39194a;

    public k(ConstraintLayout constraintLayout, a aVar) {
        this.f39194a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.C0552a c0552a = a.E0;
        a aVar = this.f39194a;
        aVar.D0().E.setPadding(0, aVar.x().getDimensionPixelOffset(R.dimen.m_spacing) + aVar.D0().H.getHeight(), 0, aVar.x().getDimensionPixelOffset(R.dimen.m_spacing) + aVar.D0().G.getHeight());
    }
}
