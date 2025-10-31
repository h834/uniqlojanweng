package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ChildHelper.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final b f5668a;

    /* renamed from: b, reason: collision with root package name */
    public final a f5669b = new a();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f5670c = new ArrayList();

    /* compiled from: ChildHelper.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public long f5671a = 0;

        /* renamed from: b, reason: collision with root package name */
        public a f5672b;

        public final void a(int i10) {
            if (i10 >= 64) {
                a aVar = this.f5672b;
                if (aVar != null) {
                    aVar.a(i10 - 64);
                    return;
                }
                return;
            }
            this.f5671a &= ~(1 << i10);
        }

        public final int b(int i10) {
            a aVar = this.f5672b;
            if (aVar == null) {
                if (i10 >= 64) {
                    return Long.bitCount(this.f5671a);
                }
                return Long.bitCount(this.f5671a & ((1 << i10) - 1));
            }
            if (i10 < 64) {
                return Long.bitCount(this.f5671a & ((1 << i10) - 1));
            }
            return Long.bitCount(this.f5671a) + aVar.b(i10 - 64);
        }

        public final void c() {
            if (this.f5672b == null) {
                this.f5672b = new a();
            }
        }

        public final boolean d(int i10) {
            if (i10 >= 64) {
                c();
                return this.f5672b.d(i10 - 64);
            }
            if ((this.f5671a & (1 << i10)) != 0) {
                return true;
            }
            return false;
        }

        public final void e(int i10, boolean z10) {
            boolean z11;
            if (i10 >= 64) {
                c();
                this.f5672b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f5671a;
            if ((Long.MIN_VALUE & j10) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            long j11 = (1 << i10) - 1;
            this.f5671a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f5672b != null) {
                c();
                this.f5672b.e(0, z11);
            }
        }

        public final boolean f(int i10) {
            boolean z10;
            if (i10 >= 64) {
                c();
                return this.f5672b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f5671a;
            if ((j11 & j10) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            long j12 = j11 & (~j10);
            this.f5671a = j12;
            long j13 = j10 - 1;
            this.f5671a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f5672b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f5672b.f(0);
            }
            return z10;
        }

        public final void g() {
            this.f5671a = 0L;
            a aVar = this.f5672b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public final void h(int i10) {
            if (i10 >= 64) {
                c();
                this.f5672b.h(i10 - 64);
            } else {
                this.f5671a |= 1 << i10;
            }
        }

        public final String toString() {
            if (this.f5672b == null) {
                return Long.toBinaryString(this.f5671a);
            }
            return this.f5672b.toString() + "xx" + Long.toBinaryString(this.f5671a);
        }
    }

    /* compiled from: ChildHelper.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    public c(y yVar) {
        this.f5668a = yVar;
    }

    public final void a(int i10, View view, boolean z10) {
        int f10;
        b bVar = this.f5668a;
        if (i10 < 0) {
            f10 = ((y) bVar).a();
        } else {
            f10 = f(i10);
        }
        this.f5669b.e(f10, z10);
        if (z10) {
            i(view);
        }
        RecyclerView recyclerView = ((y) bVar).f5835a;
        recyclerView.addView(view, f10);
        RecyclerView.d0 M = RecyclerView.M(view);
        RecyclerView.f fVar = recyclerView.f5494t;
        if (fVar != null && M != null) {
            fVar.x(M);
        }
        ArrayList arrayList = recyclerView.K;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((RecyclerView.p) recyclerView.K.get(size)).b(view);
                } else {
                    return;
                }
            }
        }
    }

    public final void b(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int f10;
        b bVar = this.f5668a;
        if (i10 < 0) {
            f10 = ((y) bVar).a();
        } else {
            f10 = f(i10);
        }
        this.f5669b.e(f10, z10);
        if (z10) {
            i(view);
        }
        y yVar = (y) bVar;
        yVar.getClass();
        RecyclerView.d0 M = RecyclerView.M(view);
        RecyclerView recyclerView = yVar.f5835a;
        if (M != null) {
            if (!M.l() && !M.p()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + M + recyclerView.A());
            }
            M.f5539j &= -257;
        }
        recyclerView.attachViewToParent(view, f10, layoutParams);
    }

    public final void c(int i10) {
        RecyclerView.d0 M;
        int f10 = f(i10);
        this.f5669b.f(f10);
        y yVar = (y) this.f5668a;
        View childAt = yVar.f5835a.getChildAt(f10);
        RecyclerView recyclerView = yVar.f5835a;
        if (childAt != null && (M = RecyclerView.M(childAt)) != null) {
            if (M.l() && !M.p()) {
                throw new IllegalArgumentException("called detach on an already detached child " + M + recyclerView.A());
            }
            M.b(256);
        }
        recyclerView.detachViewFromParent(f10);
    }

    public final View d(int i10) {
        return ((y) this.f5668a).f5835a.getChildAt(f(i10));
    }

    public final int e() {
        return ((y) this.f5668a).a() - this.f5670c.size();
    }

    public final int f(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int a10 = ((y) this.f5668a).a();
        int i11 = i10;
        while (i11 < a10) {
            a aVar = this.f5669b;
            int b9 = i10 - (i11 - aVar.b(i11));
            if (b9 == 0) {
                while (aVar.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += b9;
        }
        return -1;
    }

    public final View g(int i10) {
        return ((y) this.f5668a).f5835a.getChildAt(i10);
    }

    public final int h() {
        return ((y) this.f5668a).a();
    }

    public final void i(View view) {
        this.f5670c.add(view);
        y yVar = (y) this.f5668a;
        yVar.getClass();
        RecyclerView.d0 M = RecyclerView.M(view);
        if (M != null) {
            int i10 = M.f5546q;
            View view2 = M.f5531a;
            if (i10 != -1) {
                M.f5545p = i10;
            } else {
                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                M.f5545p = e0.d.c(view2);
            }
            RecyclerView recyclerView = yVar.f5835a;
            if (recyclerView.P()) {
                M.f5546q = 4;
                recyclerView.C0.add(M);
            } else {
                WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
                e0.d.s(view2, 4);
            }
        }
    }

    public final boolean j(View view) {
        return this.f5670c.contains(view);
    }

    public final void k(int i10) {
        int f10 = f(i10);
        y yVar = (y) this.f5668a;
        View childAt = yVar.f5835a.getChildAt(f10);
        if (childAt == null) {
            return;
        }
        if (this.f5669b.f(f10)) {
            l(childAt);
        }
        yVar.b(f10);
    }

    public final void l(View view) {
        if (this.f5670c.remove(view)) {
            y yVar = (y) this.f5668a;
            yVar.getClass();
            RecyclerView.d0 M = RecyclerView.M(view);
            if (M != null) {
                int i10 = M.f5545p;
                RecyclerView recyclerView = yVar.f5835a;
                if (recyclerView.P()) {
                    M.f5546q = i10;
                    recyclerView.C0.add(M);
                } else {
                    WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                    e0.d.s(M.f5531a, i10);
                }
                M.f5545p = 0;
            }
        }
    }

    public final String toString() {
        return this.f5669b.toString() + ", hidden list:" + this.f5670c.size();
    }
}
