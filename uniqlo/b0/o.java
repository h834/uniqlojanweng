package b0;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: WidgetGroup.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: f, reason: collision with root package name */
    public static int f6368f;

    /* renamed from: b, reason: collision with root package name */
    public final int f6370b;

    /* renamed from: c, reason: collision with root package name */
    public int f6371c;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<a0.g> f6369a = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<a> f6372d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f6373e = -1;

    /* compiled from: WidgetGroup.java */
    /* loaded from: classes.dex */
    public class a {
        public a(a0.g gVar, y.d dVar) {
            new WeakReference(gVar);
            a0.e eVar = gVar.K;
            dVar.getClass();
            y.d.n(eVar);
            y.d.n(gVar.L);
            y.d.n(gVar.M);
            y.d.n(gVar.N);
            y.d.n(gVar.O);
        }
    }

    public o(int i10) {
        this.f6370b = -1;
        int i11 = f6368f;
        f6368f = i11 + 1;
        this.f6370b = i11;
        this.f6371c = i10;
    }

    public final void a(ArrayList<o> arrayList) {
        int size = this.f6369a.size();
        if (this.f6373e != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                o oVar = arrayList.get(i10);
                if (this.f6373e == oVar.f6370b) {
                    c(this.f6371c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(y.d dVar, int i10) {
        int n10;
        int n11;
        ArrayList<a0.g> arrayList = this.f6369a;
        if (arrayList.size() == 0) {
            return 0;
        }
        a0.h hVar = (a0.h) arrayList.get(0).W;
        dVar.t();
        hVar.c(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).c(dVar, false);
        }
        if (i10 == 0 && hVar.B0 > 0) {
            a0.c.a(hVar, dVar, arrayList, 0);
        }
        if (i10 == 1 && hVar.C0 > 0) {
            a0.c.a(hVar, dVar, arrayList, 1);
        }
        try {
            dVar.p();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f6372d = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f6372d.add(new a(arrayList.get(i12), dVar));
        }
        if (i10 == 0) {
            n10 = y.d.n(hVar.K);
            n11 = y.d.n(hVar.M);
            dVar.t();
        } else {
            n10 = y.d.n(hVar.L);
            n11 = y.d.n(hVar.N);
            dVar.t();
        }
        return n11 - n10;
    }

    public final void c(int i10, o oVar) {
        Iterator<a0.g> it = this.f6369a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            int i11 = oVar.f6370b;
            if (hasNext) {
                a0.g next = it.next();
                ArrayList<a0.g> arrayList = oVar.f6369a;
                if (!arrayList.contains(next)) {
                    arrayList.add(next);
                }
                if (i10 == 0) {
                    next.f63q0 = i11;
                } else {
                    next.f65r0 = i11;
                }
            } else {
                this.f6373e = i11;
                return;
            }
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f6371c;
        if (i10 == 0) {
            str = "Horizontal";
        } else if (i10 == 1) {
            str = "Vertical";
        } else if (i10 == 2) {
            str = "Both";
        } else {
            str = "Unknown";
        }
        sb2.append(str);
        sb2.append(" [");
        String k10 = a0.f.k(sb2, this.f6370b, "] <");
        Iterator<a0.g> it = this.f6369a.iterator();
        while (it.hasNext()) {
            a0.g next = it.next();
            StringBuilder m4 = a2.p.m(k10, " ");
            m4.append(next.f51k0);
            k10 = m4.toString();
        }
        return a0.f.h(k10, " >");
    }
}
