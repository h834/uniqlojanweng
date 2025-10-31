package androidx.appcompat.view.menu;

import android.view.MenuItem;
import androidx.appcompat.view.menu.b;

/* compiled from: CascadingMenuPopup.java */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.d f2195a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MenuItem f2196b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f2197c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b.c f2198d;

    public c(b.c cVar, b.d dVar, h hVar, f fVar) {
        this.f2198d = cVar;
        this.f2195a = dVar;
        this.f2196b = hVar;
        this.f2197c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.d dVar = this.f2195a;
        if (dVar != null) {
            b.c cVar = this.f2198d;
            b.this.I = true;
            dVar.f2193b.c(false);
            b.this.I = false;
        }
        MenuItem menuItem = this.f2196b;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.f2197c.q(menuItem, null, 4);
        }
    }
}
