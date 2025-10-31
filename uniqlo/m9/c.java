package m9;

import android.view.View;

/* compiled from: OnFocusChangeListener.java */
/* loaded from: classes.dex */
public final class c implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final a f23144a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23145b;

    /* compiled from: OnFocusChangeListener.java */
    /* loaded from: classes.dex */
    public interface a {
        void b(int i10, boolean z10);
    }

    public c(a aVar, int i10) {
        this.f23144a = aVar;
        this.f23145b = i10;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f23144a.b(this.f23145b, z10);
    }
}
