package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import n0.a;

/* compiled from: ActionMenuPresenter.java */
/* loaded from: classes.dex */
public final class c extends androidx.appcompat.view.menu.a {
    public e A;
    public a B;
    public RunnableC0026c C;
    public b D;
    public final f E;

    /* renamed from: q, reason: collision with root package name */
    public d f2526q;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f2527r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2528s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2529t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f2530v;

    /* renamed from: w, reason: collision with root package name */
    public int f2531w;

    /* renamed from: x, reason: collision with root package name */
    public int f2532x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2533y;

    /* renamed from: z, reason: collision with root package name */
    public final SparseBooleanArray f2534z;

    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false);
            if (!((mVar.A.f2260x & 32) == 32)) {
                View view2 = c.this.f2526q;
                this.f2269f = view2 == null ? (View) c.this.f2172p : view2;
            }
            f fVar = c.this.E;
            this.f2271i = fVar;
            n.d dVar = this.f2272j;
            if (dVar != null) {
                dVar.e(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            c.this.B = null;
            super.c();
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0026c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final e f2537a;

        public RunnableC0026c(e eVar) {
            this.f2537a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a aVar;
            c cVar = c.this;
            androidx.appcompat.view.menu.f fVar = cVar.f2167c;
            if (fVar != null && (aVar = fVar.f2218e) != null) {
                aVar.b(fVar);
            }
            View view = (View) cVar.f2172p;
            if (view != null && view.getWindowToken() != null) {
                e eVar = this.f2537a;
                boolean z10 = true;
                if (!eVar.b()) {
                    if (eVar.f2269f == null) {
                        z10 = false;
                    } else {
                        eVar.d(0, 0, false, false);
                    }
                }
                if (z10) {
                    cVar.A = eVar;
                }
            }
            cVar.C = null;
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class d extends AppCompatImageView implements ActionMenuView.a {

        /* compiled from: ActionMenuPresenter.java */
        /* loaded from: classes.dex */
        public class a extends k0 {
            public a(View view) {
                super(view);
            }

            @Override // androidx.appcompat.widget.k0
            public final n.f b() {
                e eVar = c.this.A;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // androidx.appcompat.widget.k0
            public final boolean c() {
                c.this.l();
                return true;
            }

            @Override // androidx.appcompat.widget.k0
            public final boolean d() {
                c cVar = c.this;
                if (cVar.C != null) {
                    return false;
                }
                cVar.b();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            c1.a(this, getContentDescription());
            setOnTouchListener(new a(this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean b() {
            return false;
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.l();
            return true;
        }

        @Override // android.widget.ImageView
        public final boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                a.b.f(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.f fVar, d dVar) {
            super(context, fVar, dVar, true);
            this.f2270g = 8388613;
            f fVar2 = c.this.E;
            this.f2271i = fVar2;
            n.d dVar2 = this.f2272j;
            if (dVar2 != null) {
                dVar2.e(fVar2);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            c cVar = c.this;
            androidx.appcompat.view.menu.f fVar = cVar.f2167c;
            if (fVar != null) {
                fVar.c(true);
            }
            cVar.A = null;
            super.c();
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class f implements j.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            if (fVar instanceof androidx.appcompat.view.menu.m) {
                fVar.k().c(false);
            }
            j.a aVar = c.this.f2169e;
            if (aVar != null) {
                aVar.c(fVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(@NonNull androidx.appcompat.view.menu.f fVar) {
            c cVar = c.this;
            if (fVar == cVar.f2167c) {
                return false;
            }
            ((androidx.appcompat.view.menu.m) fVar).A.getClass();
            cVar.getClass();
            j.a aVar = cVar.f2169e;
            if (aVar == null) {
                return false;
            }
            return aVar.d(fVar);
        }
    }

    public c(Context context) {
        super(context);
        this.f2534z = new SparseBooleanArray();
        this.E = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.appcompat.view.menu.k$a] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View a(androidx.appcompat.view.menu.h hVar, View view, ViewGroup viewGroup) {
        ActionMenuItemView actionMenuItemView;
        View actionView = hVar.getActionView();
        int i10 = 0;
        if (actionView == null || hVar.e()) {
            if (view instanceof k.a) {
                actionMenuItemView = (k.a) view;
            } else {
                actionMenuItemView = (k.a) this.f2168d.inflate(this.f2171i, viewGroup, false);
            }
            actionMenuItemView.c(hVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f2172p);
            if (this.D == null) {
                this.D = new b();
            }
            actionMenuItemView2.setPopupCallback(this.D);
            actionView = actionMenuItemView;
        }
        if (hVar.C) {
            i10 = 8;
        }
        actionView.setVisibility(i10);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    public final boolean b() {
        Object obj;
        RunnableC0026c runnableC0026c = this.C;
        if (runnableC0026c != null && (obj = this.f2172p) != null) {
            ((View) obj).removeCallbacks(runnableC0026c);
            this.C = null;
            return true;
        }
        e eVar = this.A;
        if (eVar != null) {
            if (eVar.b()) {
                eVar.f2272j.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
        b();
        a aVar = this.B;
        if (aVar != null && aVar.b()) {
            aVar.f2272j.dismiss();
        }
        j.a aVar2 = this.f2169e;
        if (aVar2 != null) {
            aVar2.c(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        int i10;
        ArrayList<androidx.appcompat.view.menu.h> arrayList;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        c cVar = this;
        androidx.appcompat.view.menu.f fVar = cVar.f2167c;
        if (fVar != null) {
            arrayList = fVar.l();
            i10 = arrayList.size();
        } else {
            i10 = 0;
            arrayList = null;
        }
        int i12 = cVar.f2532x;
        int i13 = cVar.f2531w;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f2172p;
        int i14 = 0;
        boolean z18 = false;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i11 = 2;
            z10 = true;
            if (i14 >= i10) {
                break;
            }
            androidx.appcompat.view.menu.h hVar = arrayList.get(i14);
            int i17 = hVar.f2261y;
            if ((i17 & 2) == 2) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                i15++;
            } else {
                if ((i17 & 1) == 1) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i16++;
                } else {
                    z18 = true;
                }
            }
            if (cVar.f2533y && hVar.C) {
                i12 = 0;
            }
            i14++;
        }
        if (cVar.f2529t && (z18 || i16 + i15 > i12)) {
            i12--;
        }
        int i18 = i12 - i15;
        SparseBooleanArray sparseBooleanArray = cVar.f2534z;
        sparseBooleanArray.clear();
        int i19 = 0;
        int i20 = 0;
        while (i19 < i10) {
            androidx.appcompat.view.menu.h hVar2 = arrayList.get(i19);
            int i21 = hVar2.f2261y;
            if ((i21 & 2) == i11) {
                z11 = z10;
            } else {
                z11 = false;
            }
            int i22 = hVar2.f2240b;
            if (z11) {
                View a10 = cVar.a(hVar2, null, viewGroup);
                a10.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a10.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i20 == 0) {
                    i20 = measuredWidth;
                }
                if (i22 != 0) {
                    sparseBooleanArray.put(i22, z10);
                }
                hVar2.f(z10);
            } else {
                if ((i21 & 1) == z10) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                if (z12) {
                    boolean z19 = sparseBooleanArray.get(i22);
                    if ((i18 > 0 || z19) && i13 > 0) {
                        z13 = z10;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        View a11 = cVar.a(hVar2, null, viewGroup);
                        a11.measure(makeMeasureSpec, makeMeasureSpec);
                        int measuredWidth2 = a11.getMeasuredWidth();
                        i13 -= measuredWidth2;
                        if (i20 == 0) {
                            i20 = measuredWidth2;
                        }
                        if (i13 + i20 > 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z13 &= z15;
                    }
                    if (z13 && i22 != 0) {
                        sparseBooleanArray.put(i22, true);
                    } else if (z19) {
                        sparseBooleanArray.put(i22, false);
                        for (int i23 = 0; i23 < i19; i23++) {
                            androidx.appcompat.view.menu.h hVar3 = arrayList.get(i23);
                            if (hVar3.f2240b == i22) {
                                if ((hVar3.f2260x & 32) == 32) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    i18++;
                                }
                                hVar3.f(false);
                            }
                        }
                    }
                    if (z13) {
                        i18--;
                    }
                    hVar2.f(z13);
                } else {
                    hVar2.f(false);
                    i19++;
                    i11 = 2;
                    cVar = this;
                    z10 = true;
                }
            }
            i19++;
            i11 = 2;
            cVar = this;
            z10 = true;
        }
        return z10;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void g(@NonNull Context context, androidx.appcompat.view.menu.f fVar) {
        this.f2166b = context;
        LayoutInflater.from(context);
        this.f2167c = fVar;
        Resources resources = context.getResources();
        if (!this.u) {
            this.f2529t = true;
        }
        int i10 = 2;
        this.f2530v = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i11 <= 600 && ((i11 <= 960 || i12 <= 720) && (i11 <= 720 || i12 <= 960))) {
            if (i11 < 500 && ((i11 <= 640 || i12 <= 480) && (i11 <= 480 || i12 <= 640))) {
                if (i11 >= 360) {
                    i10 = 3;
                }
            } else {
                i10 = 4;
            }
        } else {
            i10 = 5;
        }
        this.f2532x = i10;
        int i13 = this.f2530v;
        if (this.f2529t) {
            if (this.f2526q == null) {
                d dVar = new d(this.f2165a);
                this.f2526q = dVar;
                if (this.f2528s) {
                    dVar.setImageDrawable(this.f2527r);
                    this.f2527r = null;
                    this.f2528s = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2526q.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i13 -= this.f2526q.getMeasuredWidth();
        } else {
            this.f2526q = null;
        }
        this.f2531w = i13;
        float f10 = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public final void h() {
        int i10;
        boolean z10;
        boolean z11;
        androidx.appcompat.view.menu.h hVar;
        ViewGroup viewGroup = (ViewGroup) this.f2172p;
        ArrayList<androidx.appcompat.view.menu.h> arrayList = null;
        boolean z12 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.f fVar = this.f2167c;
            if (fVar != null) {
                fVar.i();
                ArrayList<androidx.appcompat.view.menu.h> l10 = this.f2167c.l();
                int size = l10.size();
                i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    androidx.appcompat.view.menu.h hVar2 = l10.get(i11);
                    if ((hVar2.f2260x & 32) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        View childAt = viewGroup.getChildAt(i10);
                        if (childAt instanceof k.a) {
                            hVar = ((k.a) childAt).getItemData();
                        } else {
                            hVar = null;
                        }
                        View a10 = a(hVar2, childAt, viewGroup);
                        if (hVar2 != hVar) {
                            a10.setPressed(false);
                            a10.jumpDrawablesToCurrentState();
                        }
                        if (a10 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a10.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a10);
                            }
                            ((ViewGroup) this.f2172p).addView(a10, i10);
                        }
                        i10++;
                    }
                }
            } else {
                i10 = 0;
            }
            while (i10 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i10) == this.f2526q) {
                    z10 = false;
                } else {
                    viewGroup.removeViewAt(i10);
                    z10 = true;
                }
                if (!z10) {
                    i10++;
                }
            }
        }
        ((View) this.f2172p).requestLayout();
        androidx.appcompat.view.menu.f fVar2 = this.f2167c;
        if (fVar2 != null) {
            fVar2.i();
            ArrayList<androidx.appcompat.view.menu.h> arrayList2 = fVar2.f2221i;
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                v0.b bVar = arrayList2.get(i12).A;
            }
        }
        androidx.appcompat.view.menu.f fVar3 = this.f2167c;
        if (fVar3 != null) {
            fVar3.i();
            arrayList = fVar3.f2222j;
        }
        if (this.f2529t && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z12 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z12 = true;
            }
        }
        if (z12) {
            if (this.f2526q == null) {
                this.f2526q = new d(this.f2165a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f2526q.getParent();
            if (viewGroup3 != this.f2172p) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f2526q);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f2172p;
                d dVar = this.f2526q;
                actionMenuView.getClass();
                ActionMenuView.c cVar = new ActionMenuView.c();
                ((LinearLayout.LayoutParams) cVar).gravity = 16;
                cVar.f2338a = true;
                actionMenuView.addView(dVar, cVar);
            }
        } else {
            d dVar2 = this.f2526q;
            if (dVar2 != null) {
                Object parent = dVar2.getParent();
                Object obj = this.f2172p;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f2526q);
                }
            }
        }
        ((ActionMenuView) this.f2172p).setOverflowReserved(this.f2529t);
    }

    public final boolean i() {
        e eVar = this.A;
        if (eVar != null && eVar.b()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    @Override // androidx.appcompat.view.menu.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(androidx.appcompat.view.menu.m mVar) {
        View view;
        boolean z10;
        boolean z11 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (true) {
            androidx.appcompat.view.menu.f fVar = mVar2.f2294z;
            if (fVar == this.f2167c) {
                break;
            }
            mVar2 = (androidx.appcompat.view.menu.m) fVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.f2172p;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                view = viewGroup.getChildAt(i10);
                if ((view instanceof k.a) && ((k.a) view).getItemData() == mVar2.A) {
                    break;
                }
            }
        }
        view = 0;
        if (view == 0) {
            return false;
        }
        mVar.A.getClass();
        int size = mVar.size();
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                MenuItem item = mVar.getItem(i11);
                if (item.isVisible() && item.getIcon() != null) {
                    z10 = true;
                    break;
                }
                i11++;
            } else {
                z10 = false;
                break;
            }
        }
        a aVar = new a(this.f2166b, mVar, view);
        this.B = aVar;
        aVar.h = z10;
        n.d dVar = aVar.f2272j;
        if (dVar != null) {
            dVar.o(z10);
        }
        a aVar2 = this.B;
        if (!aVar2.b()) {
            if (aVar2.f2269f != null) {
                aVar2.d(0, 0, false, false);
            }
            if (!z11) {
                j.a aVar3 = this.f2169e;
                if (aVar3 != null) {
                    aVar3.d(mVar);
                }
                return true;
            }
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
        z11 = true;
        if (!z11) {
        }
    }

    public final boolean l() {
        androidx.appcompat.view.menu.f fVar;
        if (this.f2529t && !i() && (fVar = this.f2167c) != null && this.f2172p != null && this.C == null) {
            fVar.i();
            if (!fVar.f2222j.isEmpty()) {
                RunnableC0026c runnableC0026c = new RunnableC0026c(new e(this.f2166b, this.f2167c, this.f2526q));
                this.C = runnableC0026c;
                ((View) this.f2172p).post(runnableC0026c);
                return true;
            }
            return false;
        }
        return false;
    }
}
