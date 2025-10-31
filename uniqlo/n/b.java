package n;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import w.h;

/* compiled from: BaseMenuWrapper.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f23801a;

    /* renamed from: b, reason: collision with root package name */
    public h<p0.b, MenuItem> f23802b;

    /* renamed from: c, reason: collision with root package name */
    public h<p0.c, SubMenu> f23803c;

    public b(Context context) {
        this.f23801a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (menuItem instanceof p0.b) {
            p0.b bVar = (p0.b) menuItem;
            if (this.f23802b == null) {
                this.f23802b = new h<>();
            }
            MenuItem orDefault = this.f23802b.getOrDefault(bVar, null);
            if (orDefault == null) {
                c cVar = new c(this.f23801a, bVar);
                this.f23802b.put(bVar, cVar);
                return cVar;
            }
            return orDefault;
        }
        return menuItem;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (subMenu instanceof p0.c) {
            p0.c cVar = (p0.c) subMenu;
            if (this.f23803c == null) {
                this.f23803c = new h<>();
            }
            SubMenu orDefault = this.f23803c.getOrDefault(cVar, null);
            if (orDefault == null) {
                g gVar = new g(this.f23801a, cVar);
                this.f23803c.put(cVar, gVar);
                return gVar;
            }
            return orDefault;
        }
        return subMenu;
    }
}
