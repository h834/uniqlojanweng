package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.appcompat.view.menu.j;
import com.uniqlo.sg.catalogue.R;

/* compiled from: BaseMenuPresenter.java */
/* loaded from: classes.dex */
public abstract class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2165a;

    /* renamed from: b, reason: collision with root package name */
    public Context f2166b;

    /* renamed from: c, reason: collision with root package name */
    public f f2167c;

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f2168d;

    /* renamed from: e, reason: collision with root package name */
    public j.a f2169e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2170f = R.layout.abc_action_menu_layout;

    /* renamed from: i, reason: collision with root package name */
    public final int f2171i = R.layout.abc_action_menu_item_layout;

    /* renamed from: p, reason: collision with root package name */
    public k f2172p;

    public a(Context context) {
        this.f2165a = context;
        this.f2168d = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(j.a aVar) {
        this.f2169e = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean f(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k(h hVar) {
        return false;
    }
}
