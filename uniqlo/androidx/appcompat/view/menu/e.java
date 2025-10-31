package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* compiled from: MenuAdapter.java */
/* loaded from: classes.dex */
public final class e extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final f f2207a;

    /* renamed from: b, reason: collision with root package name */
    public int f2208b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2209c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2210d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f2211e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2212f;

    public e(f fVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f2210d = z10;
        this.f2211e = layoutInflater;
        this.f2207a = fVar;
        this.f2212f = i10;
        b();
    }

    public final void b() {
        f fVar = this.f2207a;
        h hVar = fVar.f2233v;
        if (hVar != null) {
            fVar.i();
            ArrayList<h> arrayList = fVar.f2222j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10) == hVar) {
                    this.f2208b = i10;
                    return;
                }
            }
        }
        this.f2208b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final h getItem(int i10) {
        ArrayList<h> l10;
        boolean z10 = this.f2210d;
        f fVar = this.f2207a;
        if (z10) {
            fVar.i();
            l10 = fVar.f2222j;
        } else {
            l10 = fVar.l();
        }
        int i11 = this.f2208b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return l10.get(i10);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList<h> l10;
        boolean z10 = this.f2210d;
        f fVar = this.f2207a;
        if (z10) {
            fVar.i();
            l10 = fVar.f2222j;
        } else {
            l10 = fVar.l();
        }
        if (this.f2208b < 0) {
            return l10.size();
        }
        return l10.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        boolean z10 = false;
        if (view == null) {
            view = this.f2211e.inflate(this.f2212f, viewGroup, false);
        }
        int i12 = getItem(i10).f2240b;
        int i13 = i10 - 1;
        if (i13 >= 0) {
            i11 = getItem(i13).f2240b;
        } else {
            i11 = i12;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f2207a.m() && i12 != i11) {
            z10 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        k.a aVar = (k.a) view;
        if (this.f2209c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        b();
        super.notifyDataSetChanged();
    }
}
