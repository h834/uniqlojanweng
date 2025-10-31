package wc;

import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.d;

/* compiled from: FloatingActionButtonImpl.java */
/* loaded from: classes2.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f34158a;

    public b(d dVar) {
        this.f34158a = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        d dVar = this.f34158a;
        float rotation = dVar.f9352v.getRotation();
        if (dVar.f9346o != rotation) {
            dVar.f9346o = rotation;
            dVar.p();
            return true;
        }
        return true;
    }
}
