package androidx.appcompat.widget;

import android.view.View;
import android.view.Window;

/* compiled from: ToolbarWidgetWrapper.java */
/* loaded from: classes.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final n.a f2505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f2506b;

    public a1(b1 b1Var) {
        this.f2506b = b1Var;
        this.f2505a = new n.a(b1Var.f2508a.getContext(), b1Var.f2515i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b1 b1Var = this.f2506b;
        Window.Callback callback = b1Var.f2518l;
        if (callback != null && b1Var.f2519m) {
            callback.onMenuItemSelected(0, this.f2505a);
        }
    }
}
