package mj;

import android.view.View;

/* compiled from: OnFocusChangeListener.java */
/* loaded from: classes2.dex */
public final class e implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final a f23229a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23230b;

    /* compiled from: OnFocusChangeListener.java */
    /* loaded from: classes2.dex */
    public interface a {
        void b(int i10, boolean z10);
    }

    public e(a aVar, int i10) {
        this.f23229a = aVar;
        this.f23230b = i10;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f23229a.b(this.f23230b, z10);
    }
}
