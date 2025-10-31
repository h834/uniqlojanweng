package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.i0;
import androidx.appcompat.widget.n0;
import androidx.appcompat.widget.o0;
import androidx.appcompat.widget.p;
import com.uniqlo.sg.catalogue.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: CascadingMenuPopup.java */
/* loaded from: classes.dex */
public final class b extends n.d implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public int B;
    public int C;
    public boolean E;
    public j.a F;
    public ViewTreeObserver G;
    public PopupWindow.OnDismissListener H;
    public boolean I;

    /* renamed from: b, reason: collision with root package name */
    public final Context f2173b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2174c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2175d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2176e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2177f;

    /* renamed from: i, reason: collision with root package name */
    public final Handler f2178i;

    /* renamed from: w, reason: collision with root package name */
    public View f2185w;

    /* renamed from: x, reason: collision with root package name */
    public View f2186x;

    /* renamed from: y, reason: collision with root package name */
    public int f2187y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2188z;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f2179p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f2180q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final a f2181r = new a();

    /* renamed from: s, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0024b f2182s = new ViewOnAttachStateChangeListenerC0024b();

    /* renamed from: t, reason: collision with root package name */
    public final c f2183t = new c();
    public int u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f2184v = 0;
    public boolean D = false;

    /* compiled from: CascadingMenuPopup.java */
    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            b bVar = b.this;
            if (bVar.a()) {
                ArrayList arrayList = bVar.f2180q;
                if (arrayList.size() > 0 && !((d) arrayList.get(0)).f2192a.G) {
                    View view = bVar.f2186x;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((d) it.next()).f2192a.b();
                        }
                        return;
                    }
                    bVar.dismiss();
                }
            }
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* loaded from: classes.dex */
    public class c implements n0 {
        public c() {
        }

        @Override // androidx.appcompat.widget.n0
        public final void d(@NonNull f fVar, @NonNull h hVar) {
            b bVar = b.this;
            d dVar = null;
            bVar.f2178i.removeCallbacksAndMessages(null);
            ArrayList arrayList = bVar.f2180q;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    if (fVar == ((d) arrayList.get(i10)).f2193b) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            if (i11 < arrayList.size()) {
                dVar = (d) arrayList.get(i11);
            }
            bVar.f2178i.postAtTime(new androidx.appcompat.view.menu.c(this, dVar, hVar, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.n0
        public final void g(@NonNull f fVar, @NonNull MenuItem menuItem) {
            b.this.f2178i.removeCallbacksAndMessages(fVar);
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final o0 f2192a;

        /* renamed from: b, reason: collision with root package name */
        public final f f2193b;

        /* renamed from: c, reason: collision with root package name */
        public final int f2194c;

        public d(@NonNull o0 o0Var, @NonNull f fVar, int i10) {
            this.f2192a = o0Var;
            this.f2193b = fVar;
            this.f2194c = i10;
        }
    }

    public b(@NonNull Context context, @NonNull View view, int i10, int i11, boolean z10) {
        this.f2173b = context;
        this.f2185w = view;
        this.f2175d = i10;
        this.f2176e = i11;
        this.f2177f = z10;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        this.f2187y = e0.e.d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f2174c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2178i = new Handler();
    }

    @Override // n.f
    public final boolean a() {
        ArrayList arrayList = this.f2180q;
        if (arrayList.size() <= 0 || !((d) arrayList.get(0)).f2192a.a()) {
            return false;
        }
        return true;
    }

    @Override // n.f
    public final void b() {
        boolean z10;
        if (a()) {
            return;
        }
        ArrayList arrayList = this.f2179p;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((f) it.next());
        }
        arrayList.clear();
        View view = this.f2185w;
        this.f2186x = view;
        if (view != null) {
            if (this.G == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.G = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2181r);
            }
            this.f2186x.addOnAttachStateChangeListener(this.f2182s);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(f fVar, boolean z10) {
        int i10;
        ArrayList arrayList = this.f2180q;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                if (fVar == ((d) arrayList.get(i11)).f2193b) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 < 0) {
            return;
        }
        int i12 = i11 + 1;
        if (i12 < arrayList.size()) {
            ((d) arrayList.get(i12)).f2193b.c(false);
        }
        d dVar = (d) arrayList.remove(i11);
        dVar.f2193b.r(this);
        boolean z11 = this.I;
        o0 o0Var = dVar.f2192a;
        if (z11) {
            o0.a.b(o0Var.H, null);
            o0Var.H.setAnimationStyle(0);
        }
        o0Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f2187y = ((d) arrayList.get(size2 - 1)).f2194c;
        } else {
            View view = this.f2185w;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.e.d(view) == 1) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            this.f2187y = i10;
        }
        if (size2 == 0) {
            dismiss();
            j.a aVar = this.F;
            if (aVar != null) {
                aVar.c(fVar, true);
            }
            ViewTreeObserver viewTreeObserver = this.G;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.G.removeGlobalOnLayoutListener(this.f2181r);
                }
                this.G = null;
            }
            this.f2186x.removeOnAttachStateChangeListener(this.f2182s);
            this.H.onDismiss();
            return;
        }
        if (z10) {
            ((d) arrayList.get(0)).f2193b.c(false);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // n.f
    public final void dismiss() {
        ArrayList arrayList = this.f2180q;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            while (true) {
                size--;
                if (size >= 0) {
                    d dVar = dVarArr[size];
                    if (dVar.f2192a.a()) {
                        dVar.f2192a.dismiss();
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(j.a aVar) {
        this.F = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h() {
        Iterator it = this.f2180q.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f2192a.f2637c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((e) adapter).notifyDataSetChanged();
        }
    }

    @Override // n.f
    public final i0 i() {
        ArrayList arrayList = this.f2180q;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) arrayList.get(arrayList.size() - 1)).f2192a.f2637c;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(m mVar) {
        Iterator it = this.f2180q.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (mVar == dVar.f2193b) {
                dVar.f2192a.f2637c.requestFocus();
                return true;
            }
        }
        if (mVar.hasVisibleItems()) {
            l(mVar);
            j.a aVar = this.F;
            if (aVar != null) {
                aVar.d(mVar);
            }
            return true;
        }
        return false;
    }

    @Override // n.d
    public final void l(f fVar) {
        fVar.b(this, this.f2173b);
        if (a()) {
            v(fVar);
        } else {
            this.f2179p.add(fVar);
        }
    }

    @Override // n.d
    public final void n(@NonNull View view) {
        if (this.f2185w != view) {
            this.f2185w = view;
            int i10 = this.u;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            this.f2184v = Gravity.getAbsoluteGravity(i10, e0.e.d(view));
        }
    }

    @Override // n.d
    public final void o(boolean z10) {
        this.D = z10;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f2180q;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                dVar = (d) arrayList.get(i10);
                if (!dVar.f2192a.a()) {
                    break;
                } else {
                    i10++;
                }
            } else {
                dVar = null;
                break;
            }
        }
        if (dVar != null) {
            dVar.f2193b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i10 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // n.d
    public final void p(int i10) {
        if (this.u != i10) {
            this.u = i10;
            View view = this.f2185w;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            this.f2184v = Gravity.getAbsoluteGravity(i10, e0.e.d(view));
        }
    }

    @Override // n.d
    public final void q(int i10) {
        this.f2188z = true;
        this.B = i10;
    }

    @Override // n.d
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.H = onDismissListener;
    }

    @Override // n.d
    public final void s(boolean z10) {
        this.E = z10;
    }

    @Override // n.d
    public final void t(int i10) {
        this.A = true;
        this.C = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(@NonNull f fVar) {
        View view;
        d dVar;
        Rect rect;
        int i10;
        boolean z10;
        int i11;
        int i12;
        MenuItem menuItem;
        e eVar;
        int i13;
        int firstVisiblePosition;
        Context context = this.f2173b;
        LayoutInflater from = LayoutInflater.from(context);
        e eVar2 = new e(fVar, from, this.f2177f, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.D) {
            eVar2.f2209c = true;
        } else if (a()) {
            eVar2.f2209c = n.d.u(fVar);
        }
        int m4 = n.d.m(eVar2, context, this.f2174c);
        o0 o0Var = new o0(context, this.f2175d, this.f2176e);
        o0Var.K = this.f2183t;
        o0Var.f2649x = this;
        p pVar = o0Var.H;
        pVar.setOnDismissListener(this);
        o0Var.f2648w = this.f2185w;
        o0Var.f2646t = this.f2184v;
        o0Var.G = true;
        pVar.setFocusable(true);
        pVar.setInputMethodMode(2);
        o0Var.p(eVar2);
        o0Var.r(m4);
        o0Var.f2646t = this.f2184v;
        ArrayList arrayList = this.f2180q;
        if (arrayList.size() > 0) {
            dVar = (d) arrayList.get(arrayList.size() - 1);
            f fVar2 = dVar.f2193b;
            int size = fVar2.size();
            int i14 = 0;
            while (true) {
                if (i14 < size) {
                    menuItem = fVar2.getItem(i14);
                    if (menuItem.hasSubMenu() && fVar == menuItem.getSubMenu()) {
                        break;
                    } else {
                        i14++;
                    }
                } else {
                    menuItem = null;
                    break;
                }
            }
            if (menuItem != null) {
                i0 i0Var = dVar.f2192a.f2637c;
                ListAdapter adapter = i0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i13 = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    i13 = 0;
                }
                int count = eVar.getCount();
                int i15 = 0;
                while (true) {
                    if (i15 < count) {
                        if (menuItem == eVar.getItem(i15)) {
                            break;
                        } else {
                            i15++;
                        }
                    } else {
                        i15 = -1;
                        break;
                    }
                }
                if (i15 != -1 && (firstVisiblePosition = (i15 + i13) - i0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < i0Var.getChildCount()) {
                    view = i0Var.getChildAt(firstVisiblePosition);
                }
            }
            view = null;
        } else {
            view = null;
            dVar = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = o0.L;
                if (method != null) {
                    try {
                        method.invoke(pVar, Boolean.FALSE);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                o0.b.a(pVar, false);
            }
            o0.a.a(pVar, null);
            i0 i0Var2 = ((d) arrayList.get(arrayList.size() - 1)).f2192a.f2637c;
            int[] iArr = new int[2];
            i0Var2.getLocationOnScreen(iArr);
            Rect rect2 = new Rect();
            this.f2186x.getWindowVisibleDisplayFrame(rect2);
            if (this.f2187y == 1) {
                if (i0Var2.getWidth() + iArr[0] + m4 > rect2.right) {
                    i10 = 0;
                    if (i10 != 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.f2187y = i10;
                    o0Var.f2648w = view;
                    if ((this.f2184v & 5) != 5) {
                        if (z10) {
                            i11 = 0;
                            i12 = m4 + i11;
                        } else {
                            i11 = 0;
                            m4 = view.getWidth();
                            i12 = 0 - m4;
                        }
                    } else {
                        i11 = 0;
                        if (z10) {
                            m4 = view.getWidth();
                            i12 = m4 + i11;
                        }
                        i12 = 0 - m4;
                    }
                    o0Var.f2640f = i12;
                    o0Var.f2645s = true;
                    o0Var.f2644r = true;
                    o0Var.l(i11);
                }
                i10 = 1;
                if (i10 != 1) {
                }
                this.f2187y = i10;
                o0Var.f2648w = view;
                if ((this.f2184v & 5) != 5) {
                }
                o0Var.f2640f = i12;
                o0Var.f2645s = true;
                o0Var.f2644r = true;
                o0Var.l(i11);
            } else {
                if (iArr[0] - m4 >= 0) {
                    i10 = 0;
                    if (i10 != 1) {
                    }
                    this.f2187y = i10;
                    o0Var.f2648w = view;
                    if ((this.f2184v & 5) != 5) {
                    }
                    o0Var.f2640f = i12;
                    o0Var.f2645s = true;
                    o0Var.f2644r = true;
                    o0Var.l(i11);
                }
                i10 = 1;
                if (i10 != 1) {
                }
                this.f2187y = i10;
                o0Var.f2648w = view;
                if ((this.f2184v & 5) != 5) {
                }
                o0Var.f2640f = i12;
                o0Var.f2645s = true;
                o0Var.f2644r = true;
                o0Var.l(i11);
            }
        } else {
            if (this.f2188z) {
                o0Var.f2640f = this.B;
            }
            if (this.A) {
                o0Var.l(this.C);
            }
            Rect rect3 = this.f23814a;
            if (rect3 != null) {
                rect = new Rect(rect3);
            } else {
                rect = null;
            }
            o0Var.F = rect;
        }
        arrayList.add(new d(o0Var, fVar, this.f2187y));
        o0Var.b();
        i0 i0Var3 = o0Var.f2637c;
        i0Var3.setOnKeyListener(this);
        if (dVar == null && this.E && fVar.f2225m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) i0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.f2225m);
            i0Var3.addHeaderView(frameLayout, null, false);
            o0Var.b();
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class ViewOnAttachStateChangeListenerC0024b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0024b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b bVar = b.this;
            ViewTreeObserver viewTreeObserver = bVar.G;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    bVar.G = view.getViewTreeObserver();
                }
                bVar.G.removeGlobalOnLayoutListener(bVar.f2181r);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
