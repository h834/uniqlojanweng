package ui;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.journeyapps.barcodescanner.a;

/* compiled from: RotationListener.java */
/* loaded from: classes2.dex */
public final class p extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f32627a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Context context) {
        super(context, 3);
        this.f32627a = qVar;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i10) {
        int rotation;
        q qVar = this.f32627a;
        WindowManager windowManager = qVar.f32629b;
        o oVar = qVar.f32631d;
        if (windowManager != null && oVar != null && (rotation = windowManager.getDefaultDisplay().getRotation()) != qVar.f32628a) {
            qVar.f32628a = rotation;
            a.c cVar = (a.c) oVar;
            com.journeyapps.barcodescanner.a.this.f10529c.postDelayed(new androidx.activity.n(cVar, 14), 250L);
        }
    }
}
