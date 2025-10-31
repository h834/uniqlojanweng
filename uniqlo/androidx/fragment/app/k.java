package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f3477a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3478b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Rect f3479c;

    public k(z0 z0Var, View view, Rect rect) {
        this.f3477a = z0Var;
        this.f3478b = view;
        this.f3479c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3477a.getClass();
        z0.g(this.f3478b, this.f3479c);
    }
}
