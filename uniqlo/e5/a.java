package e5;

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: FragmentStateAdapter.java */
/* loaded from: classes.dex */
public final class a implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f12482a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f12483b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f12484c;

    public a(b bVar, FrameLayout frameLayout, i iVar) {
        this.f12484c = bVar;
        this.f12482a = frameLayout;
        this.f12483b = iVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        FrameLayout frameLayout = this.f12482a;
        if (frameLayout.getParent() != null) {
            frameLayout.removeOnLayoutChangeListener(this);
            this.f12484c.H(this.f12483b);
        }
    }
}
