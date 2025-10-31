package i;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b1;
import i.a;
import i.g;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ToolbarActionBar.java */
/* loaded from: classes.dex */
public final class s extends i.a {

    /* renamed from: a, reason: collision with root package name */
    public final b1 f16689a;

    /* renamed from: b, reason: collision with root package name */
    public final Window.Callback f16690b;

    /* renamed from: c, reason: collision with root package name */
    public final e f16691c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16692d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16693e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16694f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList<a.b> f16695g = new ArrayList<>();
    public final a h = new a();

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.view.menu.f fVar;
            s sVar = s.this;
            Window.Callback callback = sVar.f16690b;
            Menu s10 = sVar.s();
            if (s10 instanceof androidx.appcompat.view.menu.f) {
                fVar = (androidx.appcompat.view.menu.f) s10;
            } else {
                fVar = null;
            }
            if (fVar != null) {
                fVar.w();
            }
            try {
                s10.clear();
                if (!callback.onCreatePanelMenu(0, s10) || !callback.onPreparePanel(0, null, s10)) {
                    s10.clear();
                }
            } finally {
                if (fVar != null) {
                    fVar.v();
                }
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    public class b implements Toolbar.h {
        public b() {
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    public final class c implements j.a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f16698a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            if (this.f16698a) {
                return;
            }
            this.f16698a = true;
            s sVar = s.this;
            sVar.f16689a.h();
            sVar.f16690b.onPanelClosed(108, fVar);
            this.f16698a = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(@NonNull androidx.appcompat.view.menu.f fVar) {
            s.this.f16690b.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    public final class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(@NonNull androidx.appcompat.view.menu.f fVar) {
            s sVar = s.this;
            boolean a10 = sVar.f16689a.a();
            Window.Callback callback = sVar.f16690b;
            if (a10) {
                callback.onPanelClosed(108, fVar);
            } else if (callback.onPreparePanel(0, null, fVar)) {
                callback.onMenuOpened(108, fVar);
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    public class e implements g.c {
        public e() {
        }
    }

    public s(@NonNull Toolbar toolbar, CharSequence charSequence, @NonNull g.h hVar) {
        b bVar = new b();
        toolbar.getClass();
        b1 b1Var = new b1(toolbar, false);
        this.f16689a = b1Var;
        hVar.getClass();
        this.f16690b = hVar;
        b1Var.f2518l = hVar;
        toolbar.setOnMenuItemClickListener(bVar);
        b1Var.setWindowTitle(charSequence);
        this.f16691c = new e();
    }

    @Override // i.a
    public final boolean a() {
        return this.f16689a.f();
    }

    @Override // i.a
    public final boolean b() {
        b1 b1Var = this.f16689a;
        if (b1Var.j()) {
            b1Var.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // i.a
    public final void c(boolean z10) {
        if (z10 == this.f16694f) {
            return;
        }
        this.f16694f = z10;
        ArrayList<a.b> arrayList = this.f16695g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // i.a
    public final int d() {
        return this.f16689a.f2509b;
    }

    @Override // i.a
    public final Context e() {
        return this.f16689a.getContext();
    }

    @Override // i.a
    public final boolean f() {
        b1 b1Var = this.f16689a;
        Toolbar toolbar = b1Var.f2508a;
        a aVar = this.h;
        toolbar.removeCallbacks(aVar);
        Toolbar toolbar2 = b1Var.f2508a;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.m(toolbar2, aVar);
        return true;
    }

    @Override // i.a
    public final void h() {
        this.f16689a.f2508a.removeCallbacks(this.h);
    }

    @Override // i.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        int i11;
        Menu s10 = s();
        if (s10 == null) {
            return false;
        }
        if (keyEvent != null) {
            i11 = keyEvent.getDeviceId();
        } else {
            i11 = -1;
        }
        boolean z10 = true;
        if (KeyCharacterMap.load(i11).getKeyboardType() == 1) {
            z10 = false;
        }
        s10.setQwertyMode(z10);
        return s10.performShortcut(i10, keyEvent, 0);
    }

    @Override // i.a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // i.a
    public final boolean k() {
        return this.f16689a.g();
    }

    @Override // i.a
    public final void m(boolean z10) {
        b1 b1Var = this.f16689a;
        b1Var.k((b1Var.f2509b & (-5)) | 4);
    }

    @Override // i.a
    public final void n() {
        b1 b1Var = this.f16689a;
        b1Var.k((b1Var.f2509b & (-3)) | 2);
    }

    @Override // i.a
    public final void p(String str) {
        this.f16689a.setTitle(str);
    }

    @Override // i.a
    public final void q(CharSequence charSequence) {
        this.f16689a.setWindowTitle(charSequence);
    }

    public final Menu s() {
        boolean z10 = this.f16693e;
        b1 b1Var = this.f16689a;
        if (!z10) {
            c cVar = new c();
            d dVar = new d();
            Toolbar toolbar = b1Var.f2508a;
            toolbar.V = cVar;
            toolbar.W = dVar;
            ActionMenuView actionMenuView = toolbar.f2456a;
            if (actionMenuView != null) {
                actionMenuView.C = cVar;
                actionMenuView.D = dVar;
            }
            this.f16693e = true;
        }
        return b1Var.f2508a.getMenu();
    }

    @Override // i.a
    public final void g() {
    }

    @Override // i.a
    public final void l(boolean z10) {
    }

    @Override // i.a
    public final void o(boolean z10) {
    }
}
