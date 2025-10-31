package y4;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import y4.w;

/* compiled from: TransitionSet.java */
/* loaded from: classes.dex */
public class b0 extends w {
    public int J;
    public ArrayList<w> H = new ArrayList<>();
    public boolean I = true;
    public boolean K = false;
    public int L = 0;

    /* compiled from: TransitionSet.java */
    /* loaded from: classes.dex */
    public class a extends z {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f36522a;

        public a(w wVar) {
            this.f36522a = wVar;
        }

        @Override // y4.w.d
        public final void c(@NonNull w wVar) {
            this.f36522a.B();
            wVar.y(this);
        }
    }

    /* compiled from: TransitionSet.java */
    /* loaded from: classes.dex */
    public static class b extends z {

        /* renamed from: a, reason: collision with root package name */
        public final b0 f36523a;

        public b(b0 b0Var) {
            this.f36523a = b0Var;
        }

        @Override // y4.w.d
        public final void c(@NonNull w wVar) {
            b0 b0Var = this.f36523a;
            int i10 = b0Var.J - 1;
            b0Var.J = i10;
            if (i10 == 0) {
                b0Var.K = false;
                b0Var.o();
            }
            wVar.y(this);
        }

        @Override // y4.z, y4.w.d
        public final void d(@NonNull w wVar) {
            b0 b0Var = this.f36523a;
            if (!b0Var.K) {
                b0Var.J();
                b0Var.K = true;
            }
        }
    }

    @Override // y4.w
    public final void A(ViewGroup viewGroup) {
        super.A(viewGroup);
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.H.get(i10).A(viewGroup);
        }
    }

    @Override // y4.w
    public final void B() {
        if (this.H.isEmpty()) {
            J();
            o();
            return;
        }
        b bVar = new b(this);
        Iterator<w> it = this.H.iterator();
        while (it.hasNext()) {
            it.next().b(bVar);
        }
        this.J = this.H.size();
        if (!this.I) {
            for (int i10 = 1; i10 < this.H.size(); i10++) {
                this.H.get(i10 - 1).b(new a(this.H.get(i10)));
            }
            w wVar = this.H.get(0);
            if (wVar != null) {
                wVar.B();
                return;
            }
            return;
        }
        Iterator<w> it2 = this.H.iterator();
        while (it2.hasNext()) {
            it2.next().B();
        }
    }

    @Override // y4.w
    @NonNull
    public final void D(long j10) {
        ArrayList<w> arrayList;
        this.f36630c = j10;
        if (j10 >= 0 && (arrayList = this.H) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.H.get(i10).D(j10);
            }
        }
    }

    @Override // y4.w
    public final void E(w.c cVar) {
        this.C = cVar;
        this.L |= 8;
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.H.get(i10).E(cVar);
        }
    }

    @Override // y4.w
    @NonNull
    public final void F(TimeInterpolator timeInterpolator) {
        this.L |= 1;
        ArrayList<w> arrayList = this.H;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.H.get(i10).F(timeInterpolator);
            }
        }
        this.f36631d = timeInterpolator;
    }

    @Override // y4.w
    public final void G(t tVar) {
        super.G(tVar);
        this.L |= 4;
        if (this.H != null) {
            for (int i10 = 0; i10 < this.H.size(); i10++) {
                this.H.get(i10).G(tVar);
            }
        }
    }

    @Override // y4.w
    public final void H() {
        this.L |= 2;
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.H.get(i10).H();
        }
    }

    @Override // y4.w
    @NonNull
    public final void I(long j10) {
        this.f36629b = j10;
    }

    @Override // y4.w
    public final String K(String str) {
        String K = super.K(str);
        for (int i10 = 0; i10 < this.H.size(); i10++) {
            StringBuilder m4 = a2.p.m(K, "\n");
            m4.append(this.H.get(i10).K(str + "  "));
            K = m4.toString();
        }
        return K;
    }

    @NonNull
    public final void L(@NonNull w wVar) {
        this.H.add(wVar);
        wVar.f36638s = this;
        long j10 = this.f36630c;
        if (j10 >= 0) {
            wVar.D(j10);
        }
        if ((this.L & 1) != 0) {
            wVar.F(this.f36631d);
        }
        if ((this.L & 2) != 0) {
            wVar.H();
        }
        if ((this.L & 4) != 0) {
            wVar.G(this.D);
        }
        if ((this.L & 8) != 0) {
            wVar.E(this.C);
        }
    }

    @Override // y4.w
    @NonNull
    public final void b(@NonNull w.d dVar) {
        super.b(dVar);
    }

    @Override // y4.w
    @NonNull
    public final void c(@NonNull View view) {
        for (int i10 = 0; i10 < this.H.size(); i10++) {
            this.H.get(i10).c(view);
        }
        this.f36633f.add(view);
    }

    @Override // y4.w
    public final void cancel() {
        super.cancel();
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.H.get(i10).cancel();
        }
    }

    @Override // y4.w
    public final void e(@NonNull c0 c0Var) {
        View view = c0Var.f36535b;
        if (v(view)) {
            Iterator<w> it = this.H.iterator();
            while (it.hasNext()) {
                w next = it.next();
                if (next.v(view)) {
                    next.e(c0Var);
                    c0Var.f36536c.add(next);
                }
            }
        }
    }

    @Override // y4.w
    public final void g(c0 c0Var) {
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.H.get(i10).g(c0Var);
        }
    }

    @Override // y4.w
    public final void i(@NonNull c0 c0Var) {
        View view = c0Var.f36535b;
        if (v(view)) {
            Iterator<w> it = this.H.iterator();
            while (it.hasNext()) {
                w next = it.next();
                if (next.v(view)) {
                    next.i(c0Var);
                    c0Var.f36536c.add(next);
                }
            }
        }
    }

    @Override // y4.w
    /* renamed from: l */
    public final w clone() {
        b0 b0Var = (b0) super.clone();
        b0Var.H = new ArrayList<>();
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            w clone = this.H.get(i10).clone();
            b0Var.H.add(clone);
            clone.f36638s = b0Var;
        }
        return b0Var;
    }

    @Override // y4.w
    public final void n(ViewGroup viewGroup, d0 d0Var, d0 d0Var2, ArrayList<c0> arrayList, ArrayList<c0> arrayList2) {
        long j10 = this.f36629b;
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            w wVar = this.H.get(i10);
            if (j10 > 0 && (this.I || i10 == 0)) {
                long j11 = wVar.f36629b;
                if (j11 > 0) {
                    wVar.I(j11 + j10);
                } else {
                    wVar.I(j10);
                }
            }
            wVar.n(viewGroup, d0Var, d0Var2, arrayList, arrayList2);
        }
    }

    @Override // y4.w
    public final void x(View view) {
        super.x(view);
        int size = this.H.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.H.get(i10).x(view);
        }
    }

    @Override // y4.w
    @NonNull
    public final void y(@NonNull w.d dVar) {
        super.y(dVar);
    }

    @Override // y4.w
    @NonNull
    public final void z(@NonNull View view) {
        for (int i10 = 0; i10 < this.H.size(); i10++) {
            this.H.get(i10).z(view);
        }
        this.f36633f.remove(view);
    }
}
