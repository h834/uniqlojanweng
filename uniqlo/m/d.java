package m;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import m.a;

/* compiled from: StandaloneActionMode.java */
/* loaded from: classes.dex */
public final class d extends a implements f.a {

    /* renamed from: c, reason: collision with root package name */
    public final Context f22957c;

    /* renamed from: d, reason: collision with root package name */
    public final ActionBarContextView f22958d;

    /* renamed from: e, reason: collision with root package name */
    public final a.InterfaceC0305a f22959e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference<View> f22960f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f22961i;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.appcompat.view.menu.f f22962p;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0305a interfaceC0305a) {
        this.f22957c = context;
        this.f22958d = actionBarContextView;
        this.f22959e = interfaceC0305a;
        androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(actionBarContextView.getContext());
        fVar.f2224l = 1;
        this.f22962p = fVar;
        fVar.f2218e = this;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
        return this.f22959e.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(@NonNull androidx.appcompat.view.menu.f fVar) {
        i();
        androidx.appcompat.widget.c cVar = this.f22958d.f2494d;
        if (cVar != null) {
            cVar.l();
        }
    }

    @Override // m.a
    public final void c() {
        if (this.f22961i) {
            return;
        }
        this.f22961i = true;
        this.f22959e.a(this);
    }

    @Override // m.a
    public final View d() {
        WeakReference<View> weakReference = this.f22960f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // m.a
    public final androidx.appcompat.view.menu.f e() {
        return this.f22962p;
    }

    @Override // m.a
    public final MenuInflater f() {
        return new f(this.f22958d.getContext());
    }

    @Override // m.a
    public final CharSequence g() {
        return this.f22958d.getSubtitle();
    }

    @Override // m.a
    public final CharSequence h() {
        return this.f22958d.getTitle();
    }

    @Override // m.a
    public final void i() {
        this.f22959e.d(this, this.f22962p);
    }

    @Override // m.a
    public final boolean j() {
        return this.f22958d.A;
    }

    @Override // m.a
    public final void k(View view) {
        WeakReference<View> weakReference;
        this.f22958d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference<>(view);
        } else {
            weakReference = null;
        }
        this.f22960f = weakReference;
    }

    @Override // m.a
    public final void l(int i10) {
        m(this.f22957c.getString(i10));
    }

    @Override // m.a
    public final void m(CharSequence charSequence) {
        this.f22958d.setSubtitle(charSequence);
    }

    @Override // m.a
    public final void n(int i10) {
        o(this.f22957c.getString(i10));
    }

    @Override // m.a
    public final void o(CharSequence charSequence) {
        this.f22958d.setTitle(charSequence);
    }

    @Override // m.a
    public final void p(boolean z10) {
        this.f22950b = z10;
        this.f22958d.setTitleOptional(z10);
    }
}
