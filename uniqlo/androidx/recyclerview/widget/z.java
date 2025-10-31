package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.util.ArrayList;

/* compiled from: RecyclerView.java */
/* loaded from: classes.dex */
public final class z implements a.InterfaceC0056a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f5836a;

    public z(RecyclerView recyclerView) {
        this.f5836a = recyclerView;
    }

    public final void a(a.b bVar) {
        int i10 = bVar.f5655a;
        RecyclerView recyclerView = this.f5836a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 == 8) {
                        recyclerView.u.j0(bVar.f5656b, bVar.f5658d);
                        return;
                    }
                    return;
                }
                recyclerView.u.m0(recyclerView, bVar.f5656b, bVar.f5658d);
                return;
            }
            recyclerView.u.k0(bVar.f5656b, bVar.f5658d);
            return;
        }
        recyclerView.u.h0(bVar.f5656b, bVar.f5658d);
    }

    public final RecyclerView.d0 b(int i10) {
        RecyclerView recyclerView = this.f5836a;
        int h = recyclerView.f5474e.h();
        int i11 = 0;
        RecyclerView.d0 d0Var = null;
        while (true) {
            if (i11 >= h) {
                break;
            }
            RecyclerView.d0 M = RecyclerView.M(recyclerView.f5474e.g(i11));
            if (M != null && !M.j() && M.f5533c == i10) {
                if (recyclerView.f5474e.j(M.f5531a)) {
                    d0Var = M;
                } else {
                    d0Var = M;
                    break;
                }
            }
            i11++;
        }
        if (d0Var == null || recyclerView.f5474e.j(d0Var.f5531a)) {
            return null;
        }
        return d0Var;
    }

    public final void c(Object obj, int i10, int i11) {
        int i12;
        int i13;
        RecyclerView recyclerView = this.f5836a;
        int h = recyclerView.f5474e.h();
        int i14 = i11 + i10;
        for (int i15 = 0; i15 < h; i15++) {
            View g4 = recyclerView.f5474e.g(i15);
            RecyclerView.d0 M = RecyclerView.M(g4);
            if (M != null && !M.p() && (i13 = M.f5533c) >= i10 && i13 < i14) {
                M.b(2);
                M.a(obj);
                ((RecyclerView.o) g4.getLayoutParams()).f5584c = true;
            }
        }
        RecyclerView.u uVar = recyclerView.f5468b;
        ArrayList<RecyclerView.d0> arrayList = uVar.f5594c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                RecyclerView.d0 d0Var = arrayList.get(size);
                if (d0Var != null && (i12 = d0Var.f5533c) >= i10 && i12 < i14) {
                    d0Var.b(2);
                    uVar.f(size);
                }
            } else {
                recyclerView.f5495t0 = true;
                return;
            }
        }
    }

    public final void d(int i10, int i11) {
        RecyclerView recyclerView = this.f5836a;
        int h = recyclerView.f5474e.h();
        for (int i12 = 0; i12 < h; i12++) {
            RecyclerView.d0 M = RecyclerView.M(recyclerView.f5474e.g(i12));
            if (M != null && !M.p() && M.f5533c >= i10) {
                M.m(i11, false);
                recyclerView.f5487p0.f5513f = true;
            }
        }
        ArrayList<RecyclerView.d0> arrayList = recyclerView.f5468b.f5594c;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.d0 d0Var = arrayList.get(i13);
            if (d0Var != null && d0Var.f5533c >= i10) {
                d0Var.m(i11, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f5493s0 = true;
    }

    public final void e(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        RecyclerView recyclerView = this.f5836a;
        int h = recyclerView.f5474e.h();
        int i19 = -1;
        if (i10 < i11) {
            i13 = i10;
            i12 = i11;
            i14 = -1;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i20 = 0; i20 < h; i20++) {
            RecyclerView.d0 M = RecyclerView.M(recyclerView.f5474e.g(i20));
            if (M != null && (i18 = M.f5533c) >= i13 && i18 <= i12) {
                if (i18 == i10) {
                    M.m(i11 - i10, false);
                } else {
                    M.m(i14, false);
                }
                recyclerView.f5487p0.f5513f = true;
            }
        }
        RecyclerView.u uVar = recyclerView.f5468b;
        uVar.getClass();
        if (i10 < i11) {
            i16 = i10;
            i15 = i11;
        } else {
            i15 = i10;
            i16 = i11;
            i19 = 1;
        }
        ArrayList<RecyclerView.d0> arrayList = uVar.f5594c;
        int size = arrayList.size();
        for (int i21 = 0; i21 < size; i21++) {
            RecyclerView.d0 d0Var = arrayList.get(i21);
            if (d0Var != null && (i17 = d0Var.f5533c) >= i16 && i17 <= i15) {
                if (i17 == i10) {
                    d0Var.m(i11 - i10, false);
                } else {
                    d0Var.m(i19, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f5493s0 = true;
    }
}
