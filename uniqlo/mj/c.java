package mj;

import android.view.View;

/* compiled from: OnClickListener.java */
/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final a f23226a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23227b;

    /* compiled from: OnClickListener.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(View view, int i10);
    }

    public c(a aVar, int i10) {
        this.f23226a = aVar;
        this.f23227b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f23226a.a(view, this.f23227b);
    }
}
