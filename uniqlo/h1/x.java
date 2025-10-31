package h1;

import android.view.View;
import android.view.ViewStub;
import androidx.annotation.NonNull;

/* compiled from: ViewStubProxy.java */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public ViewStub f15100a;

    /* renamed from: b, reason: collision with root package name */
    public v f15101b;

    /* renamed from: c, reason: collision with root package name */
    public ViewStub.OnInflateListener f15102c;

    /* renamed from: d, reason: collision with root package name */
    public v f15103d;

    /* compiled from: ViewStubProxy.java */
    /* loaded from: classes.dex */
    public class a implements ViewStub.OnInflateListener {
        public a() {
        }

        @Override // android.view.ViewStub.OnInflateListener
        public final void onInflate(ViewStub viewStub, View view) {
            x xVar = x.this;
            xVar.getClass();
            xVar.f15101b = g.a(xVar.f15103d.f15087r, view, viewStub.getLayoutResource());
            xVar.f15100a = null;
            ViewStub.OnInflateListener onInflateListener = xVar.f15102c;
            if (onInflateListener != null) {
                onInflateListener.onInflate(viewStub, view);
                xVar.f15102c = null;
            }
            xVar.f15103d.Z();
            xVar.f15103d.C();
        }
    }

    public x(@NonNull ViewStub viewStub) {
        a aVar = new a();
        this.f15100a = viewStub;
        viewStub.setOnInflateListener(aVar);
    }
}
