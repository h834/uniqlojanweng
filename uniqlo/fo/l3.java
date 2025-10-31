package fo;

import android.widget.TextView;
import ij.rc;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class l3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rc f14155a;

    public l3(TextView textView, rc rcVar) {
        this.f14155a = rcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rc rcVar = this.f14155a;
        rcVar.H.setMaxWidth(rcVar.G.getMeasuredWidth() - (rcVar.C.getMeasuredWidth() + (rcVar.D.getMeasuredWidth() + rcVar.E.getMeasuredWidth())));
    }
}
