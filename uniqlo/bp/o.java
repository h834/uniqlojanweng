package bp;

import android.widget.TextView;
import ij.ji;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji f6942a;

    public o(TextView textView, ji jiVar) {
        this.f6942a = jiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ji jiVar = this.f6942a;
        jiVar.I.setMaxWidth(jiVar.H.getMeasuredWidth() - (jiVar.K.getMeasuredWidth() + (jiVar.G.getMeasuredWidth() + (jiVar.C.getMeasuredWidth() + (jiVar.D.getMeasuredWidth() + jiVar.E.getMeasuredWidth())))));
    }
}
