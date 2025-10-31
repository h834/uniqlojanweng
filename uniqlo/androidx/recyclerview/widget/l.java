package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class l extends c0 {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f5719s;
    public final ArrayList<RecyclerView.d0> h = new ArrayList<>();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.d0> f5720i = new ArrayList<>();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList<b> f5721j = new ArrayList<>();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList<a> f5722k = new ArrayList<>();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList<ArrayList<RecyclerView.d0>> f5723l = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<ArrayList<b>> f5724m = new ArrayList<>();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList<ArrayList<a>> f5725n = new ArrayList<>();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList<RecyclerView.d0> f5726o = new ArrayList<>();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList<RecyclerView.d0> f5727p = new ArrayList<>();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList<RecyclerView.d0> f5728q = new ArrayList<>();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList<RecyclerView.d0> f5729r = new ArrayList<>();

    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public RecyclerView.d0 f5730a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.d0 f5731b;

        /* renamed from: c, reason: collision with root package name */
        public final int f5732c;

        /* renamed from: d, reason: collision with root package name */
        public final int f5733d;

        /* renamed from: e, reason: collision with root package name */
        public final int f5734e;

        /* renamed from: f, reason: collision with root package name */
        public final int f5735f;

        public a(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, int i10, int i11, int i12, int i13) {
            this.f5730a = d0Var;
            this.f5731b = d0Var2;
            this.f5732c = i10;
            this.f5733d = i11;
            this.f5734e = i12;
            this.f5735f = i13;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f5730a);
            sb2.append(", newHolder=");
            sb2.append(this.f5731b);
            sb2.append(", fromX=");
            sb2.append(this.f5732c);
            sb2.append(", fromY=");
            sb2.append(this.f5733d);
            sb2.append(", toX=");
            sb2.append(this.f5734e);
            sb2.append(", toY=");
            return androidx.activity.b.g(sb2, this.f5735f, '}');
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final RecyclerView.d0 f5736a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5737b;

        /* renamed from: c, reason: collision with root package name */
        public final int f5738c;

        /* renamed from: d, reason: collision with root package name */
        public final int f5739d;

        /* renamed from: e, reason: collision with root package name */
        public final int f5740e;

        public b(RecyclerView.d0 d0Var, int i10, int i11, int i12, int i13) {
            this.f5736a = d0Var;
            this.f5737b = i10;
            this.f5738c = i11;
            this.f5739d = i12;
            this.f5740e = i13;
        }
    }

    public static void h(ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((RecyclerView.d0) arrayList.get(size)).f5531a.animate().cancel();
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void d(RecyclerView.d0 d0Var) {
        View view = d0Var.f5531a;
        view.animate().cancel();
        ArrayList<b> arrayList = this.f5721j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f5736a == d0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(d0Var);
                arrayList.remove(size);
            }
        }
        j(d0Var, this.f5722k);
        if (this.h.remove(d0Var)) {
            view.setAlpha(1.0f);
            c(d0Var);
        }
        if (this.f5720i.remove(d0Var)) {
            view.setAlpha(1.0f);
            c(d0Var);
        }
        ArrayList<ArrayList<a>> arrayList2 = this.f5725n;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList<a> arrayList3 = arrayList2.get(size2);
            j(d0Var, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<b>> arrayList4 = this.f5724m;
        int size3 = arrayList4.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList<b> arrayList5 = arrayList4.get(size3);
            int size4 = arrayList5.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (arrayList5.get(size4).f5736a == d0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(d0Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.d0>> arrayList6 = this.f5723l;
        int size5 = arrayList6.size();
        while (true) {
            size5--;
            if (size5 >= 0) {
                ArrayList<RecyclerView.d0> arrayList7 = arrayList6.get(size5);
                if (arrayList7.remove(d0Var)) {
                    view.setAlpha(1.0f);
                    c(d0Var);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(size5);
                    }
                }
            } else {
                this.f5728q.remove(d0Var);
                this.f5726o.remove(d0Var);
                this.f5729r.remove(d0Var);
                this.f5727p.remove(d0Var);
                i();
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void e() {
        ArrayList<b> arrayList = this.f5721j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = arrayList.get(size);
            View view = bVar.f5736a.f5531a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(bVar.f5736a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.d0> arrayList2 = this.h;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            c(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.d0> arrayList3 = this.f5720i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.d0 d0Var = arrayList3.get(size3);
            d0Var.f5531a.setAlpha(1.0f);
            c(d0Var);
            arrayList3.remove(size3);
        }
        ArrayList<a> arrayList4 = this.f5722k;
        int size4 = arrayList4.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            a aVar = arrayList4.get(size4);
            RecyclerView.d0 d0Var2 = aVar.f5730a;
            if (d0Var2 != null) {
                k(aVar, d0Var2);
            }
            RecyclerView.d0 d0Var3 = aVar.f5731b;
            if (d0Var3 != null) {
                k(aVar, d0Var3);
            }
        }
        arrayList4.clear();
        if (!f()) {
            return;
        }
        ArrayList<ArrayList<b>> arrayList5 = this.f5724m;
        int size5 = arrayList5.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            ArrayList<b> arrayList6 = arrayList5.get(size5);
            int size6 = arrayList6.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    b bVar2 = arrayList6.get(size6);
                    View view2 = bVar2.f5736a.f5531a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(bVar2.f5736a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.d0>> arrayList7 = this.f5723l;
        int size7 = arrayList7.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            ArrayList<RecyclerView.d0> arrayList8 = arrayList7.get(size7);
            int size8 = arrayList8.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    RecyclerView.d0 d0Var4 = arrayList8.get(size8);
                    d0Var4.f5531a.setAlpha(1.0f);
                    c(d0Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
        }
        ArrayList<ArrayList<a>> arrayList9 = this.f5725n;
        int size9 = arrayList9.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                break;
            }
            ArrayList<a> arrayList10 = arrayList9.get(size9);
            int size10 = arrayList10.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    a aVar2 = arrayList10.get(size10);
                    RecyclerView.d0 d0Var5 = aVar2.f5730a;
                    if (d0Var5 != null) {
                        k(aVar2, d0Var5);
                    }
                    RecyclerView.d0 d0Var6 = aVar2.f5731b;
                    if (d0Var6 != null) {
                        k(aVar2, d0Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
        }
        h(this.f5728q);
        h(this.f5727p);
        h(this.f5726o);
        h(this.f5729r);
        ArrayList<RecyclerView.k.a> arrayList11 = this.f5554b;
        int size11 = arrayList11.size();
        for (int i10 = 0; i10 < size11; i10++) {
            arrayList11.get(i10).a();
        }
        arrayList11.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean f() {
        if (this.f5720i.isEmpty() && this.f5722k.isEmpty() && this.f5721j.isEmpty() && this.h.isEmpty() && this.f5727p.isEmpty() && this.f5728q.isEmpty() && this.f5726o.isEmpty() && this.f5729r.isEmpty() && this.f5724m.isEmpty() && this.f5723l.isEmpty() && this.f5725n.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.c0
    public final boolean g(RecyclerView.d0 d0Var, int i10, int i11, int i12, int i13) {
        View view = d0Var.f5531a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) d0Var.f5531a.getTranslationY());
        l(d0Var);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            c(d0Var);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f5721j.add(new b(d0Var, translationX, translationY, i12, i13));
        return true;
    }

    public final void i() {
        if (!f()) {
            ArrayList<RecyclerView.k.a> arrayList = this.f5554b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).a();
            }
            arrayList.clear();
        }
    }

    public final void j(RecyclerView.d0 d0Var, ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                a aVar = (a) arrayList.get(size);
                if (k(aVar, d0Var) && aVar.f5730a == null && aVar.f5731b == null) {
                    arrayList.remove(aVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean k(a aVar, RecyclerView.d0 d0Var) {
        if (aVar.f5731b == d0Var) {
            aVar.f5731b = null;
        } else if (aVar.f5730a == d0Var) {
            aVar.f5730a = null;
        } else {
            return false;
        }
        d0Var.f5531a.setAlpha(1.0f);
        View view = d0Var.f5531a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(d0Var);
        return true;
    }

    public final void l(RecyclerView.d0 d0Var) {
        if (f5719s == null) {
            f5719s = new ValueAnimator().getInterpolator();
        }
        d0Var.f5531a.animate().setInterpolator(f5719s);
        d(d0Var);
    }
}
