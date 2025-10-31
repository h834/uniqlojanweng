package m;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import m.a;

/* compiled from: SupportActionModeWrapper.java */
/* loaded from: classes.dex */
public final class e extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f22963a;

    /* renamed from: b, reason: collision with root package name */
    public final m.a f22964b;

    /* compiled from: SupportActionModeWrapper.java */
    /* loaded from: classes.dex */
    public static class a implements a.InterfaceC0305a {

        /* renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f22965a;

        /* renamed from: b, reason: collision with root package name */
        public final Context f22966b;

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f22967c = new ArrayList<>();

        /* renamed from: d, reason: collision with root package name */
        public final w.h<Menu, Menu> f22968d = new w.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f22966b = context;
            this.f22965a = callback;
        }

        @Override // m.a.InterfaceC0305a
        public final void a(m.a aVar) {
            this.f22965a.onDestroyActionMode(e(aVar));
        }

        @Override // m.a.InterfaceC0305a
        public final boolean b(m.a aVar, androidx.appcompat.view.menu.f fVar) {
            e e10 = e(aVar);
            w.h<Menu, Menu> hVar = this.f22968d;
            Menu orDefault = hVar.getOrDefault(fVar, null);
            if (orDefault == null) {
                orDefault = new n.e(this.f22966b, fVar);
                hVar.put(fVar, orDefault);
            }
            return this.f22965a.onCreateActionMode(e10, orDefault);
        }

        @Override // m.a.InterfaceC0305a
        public final boolean c(m.a aVar, MenuItem menuItem) {
            return this.f22965a.onActionItemClicked(e(aVar), new n.c(this.f22966b, (p0.b) menuItem));
        }

        @Override // m.a.InterfaceC0305a
        public final boolean d(m.a aVar, androidx.appcompat.view.menu.f fVar) {
            e e10 = e(aVar);
            w.h<Menu, Menu> hVar = this.f22968d;
            Menu orDefault = hVar.getOrDefault(fVar, null);
            if (orDefault == null) {
                orDefault = new n.e(this.f22966b, fVar);
                hVar.put(fVar, orDefault);
            }
            return this.f22965a.onPrepareActionMode(e10, orDefault);
        }

        public final e e(m.a aVar) {
            ArrayList<e> arrayList = this.f22967c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = arrayList.get(i10);
                if (eVar != null && eVar.f22964b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f22966b, aVar);
            arrayList.add(eVar2);
            return eVar2;
        }
    }

    public e(Context context, m.a aVar) {
        this.f22963a = context;
        this.f22964b = aVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f22964b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f22964b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new n.e(this.f22963a, this.f22964b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f22964b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f22964b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f22964b.f22949a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f22964b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f22964b.f22950b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f22964b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f22964b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f22964b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f22964b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f22964b.f22949a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f22964b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f22964b.p(z10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i10) {
        this.f22964b.l(i10);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i10) {
        this.f22964b.n(i10);
    }
}
