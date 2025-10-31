package m9;

import android.view.View;

/* compiled from: OnClickListener.java */
/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final a f23142a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23143b;

    /* compiled from: OnClickListener.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(View view, int i10);
    }

    public b(a aVar, int i10) {
        this.f23142a = aVar;
        this.f23143b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f23142a.a(view, this.f23143b);
    }
}
