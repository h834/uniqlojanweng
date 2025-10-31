package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ViewInfoStore.java */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final w.h<RecyclerView.d0, a> f5691a = new w.h<>();

    /* renamed from: b, reason: collision with root package name */
    public final w.e<RecyclerView.d0> f5692b = new w.e<>();

    /* compiled from: ViewInfoStore.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d, reason: collision with root package name */
        public static final u0.e f5693d = new u0.e(20);

        /* renamed from: a, reason: collision with root package name */
        public int f5694a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.k.c f5695b;

        /* renamed from: c, reason: collision with root package name */
        public RecyclerView.k.c f5696c;

        public static a a() {
            a aVar = (a) f5693d.b();
            if (aVar == null) {
                return new a();
            }
            return aVar;
        }
    }

    public final void a(RecyclerView.d0 d0Var, RecyclerView.k.c cVar) {
        w.h<RecyclerView.d0, a> hVar = this.f5691a;
        a orDefault = hVar.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            hVar.put(d0Var, orDefault);
        }
        orDefault.f5696c = cVar;
        orDefault.f5694a |= 8;
    }

    public final RecyclerView.k.c b(RecyclerView.d0 d0Var, int i10) {
        a o10;
        RecyclerView.k.c cVar;
        w.h<RecyclerView.d0, a> hVar = this.f5691a;
        int g4 = hVar.g(d0Var);
        if (g4 >= 0 && (o10 = hVar.o(g4)) != null) {
            int i11 = o10.f5694a;
            if ((i11 & i10) != 0) {
                int i12 = i11 & (~i10);
                o10.f5694a = i12;
                if (i10 == 4) {
                    cVar = o10.f5695b;
                } else if (i10 == 8) {
                    cVar = o10.f5696c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i12 & 12) == 0) {
                    hVar.m(g4);
                    o10.f5694a = 0;
                    o10.f5695b = null;
                    o10.f5696c = null;
                    a.f5693d.a(o10);
                }
                return cVar;
            }
        }
        return null;
    }

    public final void c(RecyclerView.d0 d0Var) {
        a orDefault = this.f5691a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f5694a &= -2;
    }

    public final void d(RecyclerView.d0 d0Var) {
        w.e<RecyclerView.d0> eVar = this.f5692b;
        int j10 = eVar.j() - 1;
        while (true) {
            if (j10 < 0) {
                break;
            }
            if (d0Var == eVar.k(j10)) {
                Object[] objArr = eVar.f33677c;
                Object obj = objArr[j10];
                Object obj2 = w.e.f33674e;
                if (obj != obj2) {
                    objArr[j10] = obj2;
                    eVar.f33675a = true;
                }
            } else {
                j10--;
            }
        }
        a remove = this.f5691a.remove(d0Var);
        if (remove != null) {
            remove.f5694a = 0;
            remove.f5695b = null;
            remove.f5696c = null;
            a.f5693d.a(remove);
        }
    }
}
