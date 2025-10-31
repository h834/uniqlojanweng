package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;

/* compiled from: ListMenuPresenter.java */
/* loaded from: classes.dex */
public final class d implements j, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Context f2199a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f2200b;

    /* renamed from: c, reason: collision with root package name */
    public f f2201c;

    /* renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f2202d;

    /* renamed from: e, reason: collision with root package name */
    public j.a f2203e;

    /* renamed from: f, reason: collision with root package name */
    public a f2204f;

    /* compiled from: ListMenuPresenter.java */
    /* loaded from: classes.dex */
    public class a extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        public int f2205a = -1;

        public a() {
            b();
        }

        public final void b() {
            f fVar = d.this.f2201c;
            h hVar = fVar.f2233v;
            if (hVar != null) {
                fVar.i();
                ArrayList<h> arrayList = fVar.f2222j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayList.get(i10) == hVar) {
                        this.f2205a = i10;
                        return;
                    }
                }
            }
            this.f2205a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final h getItem(int i10) {
            d dVar = d.this;
            f fVar = dVar.f2201c;
            fVar.i();
            ArrayList<h> arrayList = fVar.f2222j;
            dVar.getClass();
            int i11 = i10 + 0;
            int i12 = this.f2205a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return arrayList.get(i11);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            d dVar = d.this;
            f fVar = dVar.f2201c;
            fVar.i();
            int size = fVar.f2222j.size();
            dVar.getClass();
            int i10 = size + 0;
            if (this.f2205a < 0) {
                return i10;
            }
            return i10 - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = d.this.f2200b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((k.a) view).c(getItem(i10));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            b();
            super.notifyDataSetChanged();
        }
    }

    public d(Context context) {
        this.f2199a = context;
        this.f2200b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(f fVar, boolean z10) {
        j.a aVar = this.f2203e;
        if (aVar != null) {
            aVar.c(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(j.a aVar) {
        this.f2203e = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean f(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void g(Context context, f fVar) {
        if (this.f2199a != null) {
            this.f2199a = context;
            if (this.f2200b == null) {
                this.f2200b = LayoutInflater.from(context);
            }
        }
        this.f2201c = fVar;
        a aVar = this.f2204f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h() {
        a aVar = this.f2204f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        g gVar = new g(mVar);
        Context context = mVar.f2214a;
        b.a aVar = new b.a(context);
        d dVar = new d(aVar.getContext());
        gVar.f2238c = dVar;
        dVar.f2203e = gVar;
        mVar.b(dVar, context);
        d dVar2 = gVar.f2238c;
        if (dVar2.f2204f == null) {
            dVar2.f2204f = new a();
        }
        a aVar2 = dVar2.f2204f;
        AlertController.b bVar = aVar.f2134a;
        bVar.f2124p = aVar2;
        bVar.f2125q = gVar;
        View view = mVar.f2227o;
        if (view != null) {
            bVar.f2114e = view;
        } else {
            bVar.f2112c = mVar.f2226n;
            aVar.setTitle(mVar.f2225m);
        }
        bVar.f2123o = gVar;
        androidx.appcompat.app.b create = aVar.create();
        gVar.f2237b = create;
        create.setOnDismissListener(gVar);
        WindowManager.LayoutParams attributes = gVar.f2237b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        gVar.f2237b.show();
        j.a aVar3 = this.f2203e;
        if (aVar3 != null) {
            aVar3.d(mVar);
            return true;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k(h hVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f2201c.q(this.f2204f.getItem(i10), this, 0);
    }
}
