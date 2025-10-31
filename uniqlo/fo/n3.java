package fo;

import android.widget.TextView;
import ij.tc;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class n3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tc f14173a;

    public n3(TextView textView, tc tcVar) {
        this.f14173a = tcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc tcVar = this.f14173a;
        tcVar.H.setMaxWidth(tcVar.G.getMeasuredWidth() - tcVar.E.getMeasuredWidth());
    }
}
