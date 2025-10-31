package b0;

import a0.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* compiled from: BasicMeasure.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<a0.g> f6327a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public final a f6328b = new a();

    /* renamed from: c, reason: collision with root package name */
    public final a0.h f6329c;

    /* compiled from: BasicMeasure.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public g.b f6330a;

        /* renamed from: b, reason: collision with root package name */
        public g.b f6331b;

        /* renamed from: c, reason: collision with root package name */
        public int f6332c;

        /* renamed from: d, reason: collision with root package name */
        public int f6333d;

        /* renamed from: e, reason: collision with root package name */
        public int f6334e;

        /* renamed from: f, reason: collision with root package name */
        public int f6335f;

        /* renamed from: g, reason: collision with root package name */
        public int f6336g;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f6337i;

        /* renamed from: j, reason: collision with root package name */
        public int f6338j;
    }

    /* compiled from: BasicMeasure.java */
    /* renamed from: b0.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0069b {
    }

    public b(a0.h hVar) {
        this.f6329c = hVar;
    }

    public final boolean a(int i10, a0.g gVar, InterfaceC0069b interfaceC0069b) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        g.b[] bVarArr = gVar.V;
        g.b bVar = bVarArr[0];
        a aVar = this.f6328b;
        aVar.f6330a = bVar;
        boolean z14 = true;
        aVar.f6331b = bVarArr[1];
        aVar.f6332c = gVar.r();
        aVar.f6333d = gVar.l();
        aVar.f6337i = false;
        aVar.f6338j = i10;
        g.b bVar2 = aVar.f6330a;
        g.b bVar3 = g.b.MATCH_CONSTRAINT;
        if (bVar2 == bVar3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (aVar.f6331b == bVar3) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && gVar.Z > 0.0f) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z11 && gVar.Z > 0.0f) {
            z13 = true;
        } else {
            z13 = false;
        }
        int[] iArr = gVar.u;
        if (z12 && iArr[0] == 4) {
            aVar.f6330a = g.b.FIXED;
        }
        if (z13 && iArr[1] == 4) {
            aVar.f6331b = g.b.FIXED;
        }
        ((ConstraintLayout.c) interfaceC0069b).b(gVar, aVar);
        gVar.O(aVar.f6334e);
        gVar.L(aVar.f6335f);
        gVar.F = aVar.h;
        int i11 = aVar.f6336g;
        gVar.f40d0 = i11;
        if (i11 <= 0) {
            z14 = false;
        }
        gVar.F = z14;
        aVar.f6338j = 0;
        return aVar.f6337i;
    }

    public final void b(a0.h hVar, int i10, int i11, int i12) {
        int i13 = hVar.e0;
        int i14 = hVar.f43f0;
        hVar.e0 = 0;
        hVar.f43f0 = 0;
        hVar.O(i11);
        hVar.L(i12);
        if (i13 < 0) {
            hVar.e0 = 0;
        } else {
            hVar.e0 = i13;
        }
        if (i14 < 0) {
            hVar.f43f0 = 0;
        } else {
            hVar.f43f0 = i14;
        }
        a0.h hVar2 = this.f6329c;
        hVar2.f77v0 = i10;
        hVar2.R();
    }

    public final void c(a0.h hVar) {
        ArrayList<a0.g> arrayList = this.f6327a;
        arrayList.clear();
        int size = hVar.f119s0.size();
        for (int i10 = 0; i10 < size; i10++) {
            a0.g gVar = hVar.f119s0.get(i10);
            g.b[] bVarArr = gVar.V;
            g.b bVar = bVarArr[0];
            g.b bVar2 = g.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 || bVarArr[1] == bVar2) {
                arrayList.add(gVar);
            }
        }
        hVar.f76u0.f6342b = true;
    }
}
