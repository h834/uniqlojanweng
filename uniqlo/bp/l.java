package bp;

import android.widget.TextView;
import ij.hi;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hi f6923a;

    public l(TextView textView, hi hiVar) {
        this.f6923a = hiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.f6923a;
        hiVar.I.setMaxWidth(hiVar.H.getMeasuredWidth() - (hiVar.K.getMeasuredWidth() + (hiVar.G.getMeasuredWidth() + (hiVar.C.getMeasuredWidth() + (hiVar.D.getMeasuredWidth() + hiVar.E.getMeasuredWidth())))));
    }
}
