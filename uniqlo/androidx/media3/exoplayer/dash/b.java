package androidx.media3.exoplayer.dash;

import ag.x;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.media3.common.i;
import androidx.media3.common.u;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.dash.a;
import androidx.media3.exoplayer.dash.d;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.h;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.source.p;
import androidx.media3.exoplayer.source.q;
import d2.y;
import e2.i;
import h2.i1;
import i2.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l2.e;
import l2.f;
import l2.g;
import t2.o;
import t2.s;
import u2.h;

/* compiled from: DashMediaPeriod.java */
/* loaded from: classes.dex */
public final class b implements h, q.a<u2.h<androidx.media3.exoplayer.dash.a>>, h.b<androidx.media3.exoplayer.dash.a> {
    public static final Pattern G = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern H = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public t2.c C;
    public l2.c D;
    public int E;
    public List<f> F;

    /* renamed from: a, reason: collision with root package name */
    public final int f4527a;

    /* renamed from: b, reason: collision with root package name */
    public final a.InterfaceC0042a f4528b;

    /* renamed from: c, reason: collision with root package name */
    public final i f4529c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f4530d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f4531e;

    /* renamed from: f, reason: collision with root package name */
    public final k2.b f4532f;

    /* renamed from: i, reason: collision with root package name */
    public final long f4533i;

    /* renamed from: p, reason: collision with root package name */
    public final x2.h f4534p;

    /* renamed from: q, reason: collision with root package name */
    public final x2.b f4535q;

    /* renamed from: r, reason: collision with root package name */
    public final s f4536r;

    /* renamed from: s, reason: collision with root package name */
    public final a[] f4537s;

    /* renamed from: t, reason: collision with root package name */
    public final rg.b f4538t;
    public final d u;

    /* renamed from: w, reason: collision with root package name */
    public final j.a f4540w;

    /* renamed from: x, reason: collision with root package name */
    public final b.a f4541x;

    /* renamed from: y, reason: collision with root package name */
    public final i0 f4542y;

    /* renamed from: z, reason: collision with root package name */
    public h.a f4543z;
    public u2.h<androidx.media3.exoplayer.dash.a>[] A = new u2.h[0];
    public k2.f[] B = new k2.f[0];

    /* renamed from: v, reason: collision with root package name */
    public final IdentityHashMap<u2.h<androidx.media3.exoplayer.dash.a>, d.c> f4539v = new IdentityHashMap<>();

    /* compiled from: DashMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f4544a;

        /* renamed from: b, reason: collision with root package name */
        public final int f4545b;

        /* renamed from: c, reason: collision with root package name */
        public final int f4546c;

        /* renamed from: d, reason: collision with root package name */
        public final int f4547d;

        /* renamed from: e, reason: collision with root package name */
        public final int f4548e;

        /* renamed from: f, reason: collision with root package name */
        public final int f4549f;

        /* renamed from: g, reason: collision with root package name */
        public final int f4550g;

        public a(int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15) {
            this.f4545b = i10;
            this.f4544a = iArr;
            this.f4546c = i11;
            this.f4548e = i12;
            this.f4549f = i13;
            this.f4550g = i14;
            this.f4547d = i15;
        }
    }

    public b(int i10, l2.c cVar, k2.b bVar, int i11, a.InterfaceC0042a interfaceC0042a, i iVar, androidx.media3.exoplayer.drm.c cVar2, b.a aVar, androidx.media3.exoplayer.upstream.b bVar2, j.a aVar2, long j10, x2.h hVar, x2.b bVar3, rg.b bVar4, DashMediaSource.c cVar3, i0 i0Var) {
        String f10;
        int i12;
        int i13;
        boolean[] zArr;
        boolean z10;
        androidx.media3.common.i[] iVarArr;
        e eVar;
        e eVar2;
        androidx.media3.exoplayer.drm.c cVar4 = cVar2;
        this.f4527a = i10;
        this.D = cVar;
        this.f4532f = bVar;
        this.E = i11;
        this.f4528b = interfaceC0042a;
        this.f4529c = iVar;
        this.f4530d = cVar4;
        this.f4541x = aVar;
        this.f4531e = bVar2;
        this.f4540w = aVar2;
        this.f4533i = j10;
        this.f4534p = hVar;
        this.f4535q = bVar3;
        this.f4538t = bVar4;
        this.f4542y = i0Var;
        this.u = new d(cVar, cVar3, bVar3);
        int i14 = 0;
        u2.h<androidx.media3.exoplayer.dash.a>[] hVarArr = this.A;
        bVar4.getClass();
        this.C = new t2.c(hVarArr);
        g b9 = cVar.b(i11);
        List<f> list = b9.f22093d;
        this.F = list;
        List<l2.a> list2 = b9.f22092c;
        int size = list2.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i15 = 0; i15 < size; i15++) {
            sparseIntArray.put(list2.get(i15).f22048a, i15);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i15));
            arrayList.add(arrayList2);
            sparseArray.put(i15, arrayList2);
        }
        int i16 = 0;
        while (i14 < size) {
            l2.a aVar3 = list2.get(i14);
            List<e> list3 = aVar3.f22052e;
            while (true) {
                if (i16 >= list3.size()) {
                    eVar = null;
                    break;
                }
                eVar = list3.get(i16);
                if ("http://dashif.org/guidelines/trickmode".equals(eVar.f22083a)) {
                    break;
                } else {
                    i16++;
                }
            }
            List<e> list4 = aVar3.f22053f;
            if (eVar == null) {
                int i17 = 0;
                while (true) {
                    if (i17 >= list4.size()) {
                        eVar = null;
                        break;
                    }
                    eVar = list4.get(i17);
                    if ("http://dashif.org/guidelines/trickmode".equals(eVar.f22083a)) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            int i18 = (eVar == null || (i18 = sparseIntArray.get(Integer.parseInt(eVar.f22084b), -1)) == -1) ? i14 : i18;
            if (i18 == i14) {
                int i19 = 0;
                while (true) {
                    if (i19 >= list4.size()) {
                        eVar2 = null;
                        break;
                    }
                    e eVar3 = list4.get(i19);
                    if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(eVar3.f22083a)) {
                        eVar2 = eVar3;
                        break;
                    }
                    i19++;
                }
                if (eVar2 != null) {
                    int i20 = y.f11361a;
                    for (String str : eVar2.f22084b.split(",", -1)) {
                        int i21 = sparseIntArray.get(Integer.parseInt(str), -1);
                        if (i21 != -1) {
                            i18 = Math.min(i18, i21);
                        }
                    }
                }
            }
            if (i18 != i14) {
                List list5 = (List) sparseArray.get(i14);
                List list6 = (List) sparseArray.get(i18);
                list6.addAll(list5);
                sparseArray.put(i14, list6);
                arrayList.remove(list5);
            }
            i14++;
            i16 = 0;
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2];
        for (int i22 = 0; i22 < size2; i22++) {
            int[] d5 = ae.a.d((Collection) arrayList.get(i22));
            iArr[i22] = d5;
            Arrays.sort(d5);
        }
        boolean[] zArr2 = new boolean[size2];
        androidx.media3.common.i[][] iVarArr2 = new androidx.media3.common.i[size2];
        int i23 = 0;
        for (int i24 = 0; i24 < size2; i24++) {
            int[] iArr2 = iArr[i24];
            int length = iArr2.length;
            int i25 = 0;
            while (true) {
                if (i25 >= length) {
                    z10 = false;
                    break;
                }
                List<l2.j> list7 = list2.get(iArr2[i25]).f22050c;
                for (int i26 = 0; i26 < list7.size(); i26++) {
                    if (!list7.get(i26).f22106d.isEmpty()) {
                        z10 = true;
                        break;
                    }
                }
                i25++;
            }
            if (z10) {
                zArr2[i24] = true;
                i23++;
            }
            int[] iArr3 = iArr[i24];
            int length2 = iArr3.length;
            int i27 = 0;
            while (true) {
                if (i27 >= length2) {
                    iVarArr = new androidx.media3.common.i[0];
                    break;
                }
                int i28 = iArr3[i27];
                l2.a aVar4 = list2.get(i28);
                List<e> list8 = list2.get(i28).f22051d;
                int i29 = 0;
                int[] iArr4 = iArr3;
                while (i29 < list8.size()) {
                    e eVar4 = list8.get(i29);
                    int i30 = length2;
                    List<e> list9 = list8;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(eVar4.f22083a)) {
                        i.a aVar5 = new i.a();
                        aVar5.f3988k = "application/cea-608";
                        aVar5.f3979a = a0.f.k(new StringBuilder(), aVar4.f22048a, ":cea608");
                        iVarArr = k(eVar4, G, new androidx.media3.common.i(aVar5));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(eVar4.f22083a)) {
                        i.a aVar6 = new i.a();
                        aVar6.f3988k = "application/cea-708";
                        aVar6.f3979a = a0.f.k(new StringBuilder(), aVar4.f22048a, ":cea708");
                        iVarArr = k(eVar4, H, new androidx.media3.common.i(aVar6));
                        break;
                    }
                    i29++;
                    length2 = i30;
                    list8 = list9;
                }
                i27++;
                iArr3 = iArr4;
            }
            iVarArr2[i24] = iVarArr;
            if (iVarArr.length != 0) {
                i23++;
            }
        }
        int size3 = list.size() + i23 + size2;
        u[] uVarArr = new u[size3];
        a[] aVarArr = new a[size3];
        int i31 = 0;
        int i32 = 0;
        while (i31 < size2) {
            int[] iArr5 = iArr[i31];
            ArrayList arrayList3 = new ArrayList();
            int length3 = iArr5.length;
            int i33 = size2;
            int i34 = 0;
            while (i34 < length3) {
                arrayList3.addAll(list2.get(iArr5[i34]).f22050c);
                i34++;
                iArr = iArr;
            }
            int[][] iArr6 = iArr;
            int size4 = arrayList3.size();
            androidx.media3.common.i[] iVarArr3 = new androidx.media3.common.i[size4];
            int i35 = 0;
            while (i35 < size4) {
                int i36 = size4;
                androidx.media3.common.i iVar2 = ((l2.j) arrayList3.get(i35)).f22103a;
                iVarArr3[i35] = iVar2.b(cVar4.d(iVar2));
                i35++;
                size4 = i36;
                arrayList3 = arrayList3;
            }
            l2.a aVar7 = list2.get(iArr5[0]);
            int i37 = aVar7.f22048a;
            if (i37 != -1) {
                f10 = Integer.toString(i37);
            } else {
                f10 = x.f("unset:", i31);
            }
            int i38 = i32 + 1;
            if (zArr2[i31]) {
                i12 = i38;
                i38++;
            } else {
                i12 = -1;
            }
            List<l2.a> list10 = list2;
            if (iVarArr2[i31].length != 0) {
                int i39 = i38;
                i38++;
                i13 = i39;
            } else {
                i13 = -1;
            }
            uVarArr[i32] = new u(f10, iVarArr3);
            aVarArr[i32] = new a(aVar7.f22049b, 0, iArr5, i32, i12, i13, -1);
            int i40 = -1;
            int i41 = i12;
            if (i41 != -1) {
                String h = a0.f.h(f10, ":emsg");
                i.a aVar8 = new i.a();
                aVar8.f3979a = h;
                aVar8.f3988k = "application/x-emsg";
                zArr = zArr2;
                uVarArr[i41] = new u(h, new androidx.media3.common.i(aVar8));
                aVarArr[i41] = new a(5, 1, iArr5, i32, -1, -1, -1);
                i40 = -1;
            } else {
                zArr = zArr2;
            }
            if (i13 != i40) {
                uVarArr[i13] = new u(a0.f.h(f10, ":cc"), iVarArr2[i31]);
                aVarArr[i13] = new a(3, 1, iArr5, i32, -1, -1, -1);
            }
            i31++;
            size2 = i33;
            cVar4 = cVar2;
            i32 = i38;
            iArr = iArr6;
            list2 = list10;
            zArr2 = zArr;
        }
        int i42 = 0;
        while (i42 < list.size()) {
            f fVar = list.get(i42);
            i.a aVar9 = new i.a();
            aVar9.f3979a = fVar.a();
            aVar9.f3988k = "application/x-emsg";
            uVarArr[i32] = new u(fVar.a() + ":" + i42, new androidx.media3.common.i(aVar9));
            aVarArr[i32] = new a(5, 2, new int[0], -1, -1, -1, i42);
            i42++;
            i32++;
        }
        Pair create = Pair.create(new s(uVarArr), aVarArr);
        this.f4536r = (s) create.first;
        this.f4537s = (a[]) create.second;
    }

    public static androidx.media3.common.i[] k(e eVar, Pattern pattern, androidx.media3.common.i iVar) {
        String str = eVar.f22084b;
        if (str == null) {
            return new androidx.media3.common.i[]{iVar};
        }
        int i10 = y.f11361a;
        String[] split = str.split(";", -1);
        androidx.media3.common.i[] iVarArr = new androidx.media3.common.i[split.length];
        for (int i11 = 0; i11 < split.length; i11++) {
            Matcher matcher = pattern.matcher(split[i11]);
            if (!matcher.matches()) {
                return new androidx.media3.common.i[]{iVar};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            i.a aVar = new i.a(iVar);
            aVar.f3979a = iVar.f3962a + ":" + parseInt;
            aVar.C = parseInt;
            aVar.f3981c = matcher.group(2);
            iVarArr[i11] = new androidx.media3.common.i(aVar);
        }
        return iVarArr;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        return this.C.a();
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public final void c(u2.h<androidx.media3.exoplayer.dash.a> hVar) {
        this.f4543z.c(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        for (u2.h<androidx.media3.exoplayer.dash.a> hVar : this.A) {
            if (hVar.f32001a == 2) {
                return hVar.f32005e.d(j10, i1Var);
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        return this.C.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.C.f();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        return this.C.g();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        this.C.h(j10);
    }

    public final int i(int[] iArr, int i10) {
        int i11 = iArr[i10];
        if (i11 == -1) {
            return -1;
        }
        a[] aVarArr = this.f4537s;
        int i12 = aVarArr[i11].f4548e;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 == i12 && aVarArr[i14].f4546c == 0) {
                return i13;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.h
    public final long j(w2.i[] iVarArr, boolean[] zArr, o[] oVarArr, boolean[] zArr2, long j10) {
        int i10;
        boolean z10;
        int[] iArr;
        int i11;
        int[] iArr2;
        boolean z11;
        int i12;
        u uVar;
        Object[] objArr;
        u uVar2;
        int i13;
        d.c cVar;
        w2.i[] iVarArr2 = iVarArr;
        int[] iArr3 = new int[iVarArr2.length];
        int i14 = 0;
        while (true) {
            i10 = -1;
            if (i14 >= iVarArr2.length) {
                break;
            }
            w2.i iVar = iVarArr2[i14];
            if (iVar != null) {
                iArr3[i14] = this.f4536r.b(iVar.c());
            } else {
                iArr3[i14] = -1;
            }
            i14++;
        }
        for (int i15 = 0; i15 < iVarArr2.length; i15++) {
            if (iVarArr2[i15] == null || !zArr[i15]) {
                o oVar = oVarArr[i15];
                if (oVar instanceof u2.h) {
                    ((u2.h) oVar).B(this);
                } else if (oVar instanceof h.a) {
                    h.a aVar = (h.a) oVar;
                    u2.h hVar = u2.h.this;
                    boolean[] zArr3 = hVar.f32004d;
                    int i16 = aVar.f32020c;
                    ac.g.i(zArr3[i16]);
                    hVar.f32004d[i16] = false;
                }
                oVarArr[i15] = null;
            }
        }
        int i17 = 0;
        while (true) {
            z10 = true;
            boolean z12 = true;
            if (i17 >= iVarArr2.length) {
                break;
            }
            o oVar2 = oVarArr[i17];
            if ((oVar2 instanceof t2.h) || (oVar2 instanceof h.a)) {
                int i18 = i(iArr3, i17);
                if (i18 == -1) {
                    z12 = oVarArr[i17] instanceof t2.h;
                } else {
                    o oVar3 = oVarArr[i17];
                    if (!(oVar3 instanceof h.a) || ((h.a) oVar3).f32018a != oVarArr[i18]) {
                        z12 = false;
                    }
                }
                if (!z12) {
                    o oVar4 = oVarArr[i17];
                    if (oVar4 instanceof h.a) {
                        h.a aVar2 = (h.a) oVar4;
                        u2.h hVar2 = u2.h.this;
                        boolean[] zArr4 = hVar2.f32004d;
                        int i19 = aVar2.f32020c;
                        ac.g.i(zArr4[i19]);
                        hVar2.f32004d[i19] = false;
                    }
                    oVarArr[i17] = null;
                }
            }
            i17++;
        }
        o[] oVarArr2 = oVarArr;
        int i20 = 0;
        while (i20 < iVarArr2.length) {
            w2.i iVar2 = iVarArr2[i20];
            if (iVar2 == null) {
                i11 = i20;
                iArr2 = iArr3;
            } else {
                o oVar5 = oVarArr2[i20];
                if (oVar5 == null) {
                    zArr2[i20] = z10;
                    a aVar3 = this.f4537s[iArr3[i20]];
                    int i21 = aVar3.f4546c;
                    if (i21 == 0) {
                        int i22 = aVar3.f4549f;
                        if (i22 != i10) {
                            z11 = z10 ? 1 : 0;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            uVar = this.f4536r.a(i22);
                            i12 = z10 ? 1 : 0;
                        } else {
                            i12 = 0;
                            uVar = null;
                        }
                        int i23 = aVar3.f4550g;
                        if (i23 != i10) {
                            objArr = z10 ? 1 : 0;
                        } else {
                            objArr = false;
                        }
                        if (objArr != false) {
                            uVar2 = this.f4536r.a(i23);
                            i12 += uVar2.f4240a;
                        } else {
                            uVar2 = null;
                        }
                        androidx.media3.common.i[] iVarArr3 = new androidx.media3.common.i[i12];
                        int[] iArr4 = new int[i12];
                        if (z11) {
                            iVarArr3[0] = uVar.f4243d[0];
                            iArr4[0] = 5;
                            i13 = z10 ? 1 : 0;
                        } else {
                            i13 = 0;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (objArr != false) {
                            for (int i24 = 0; i24 < uVar2.f4240a; i24++) {
                                androidx.media3.common.i iVar3 = uVar2.f4243d[i24];
                                iVarArr3[i13] = iVar3;
                                iArr4[i13] = 3;
                                arrayList.add(iVar3);
                                i13 += z10 ? 1 : 0;
                            }
                        }
                        if (this.D.f22061d && z11) {
                            d dVar = this.u;
                            cVar = new d.c(dVar.f4571a);
                        } else {
                            cVar = null;
                        }
                        iArr2 = iArr3;
                        i11 = i20;
                        d.c cVar2 = cVar;
                        u2.h<androidx.media3.exoplayer.dash.a> hVar3 = new u2.h<>(aVar3.f4545b, iArr4, iVarArr3, this.f4528b.a(this.f4534p, this.D, this.f4532f, this.E, aVar3.f4544a, iVar2, aVar3.f4545b, this.f4533i, z11, arrayList, cVar, this.f4529c, this.f4542y), this, this.f4535q, j10, this.f4530d, this.f4541x, this.f4531e, this.f4540w);
                        synchronized (this) {
                            this.f4539v.put(hVar3, cVar2);
                        }
                        oVarArr[i11] = hVar3;
                        oVarArr2 = oVarArr;
                    } else {
                        i11 = i20;
                        iArr2 = iArr3;
                        if (i21 == 2) {
                            oVarArr2[i11] = new k2.f(this.F.get(aVar3.f4547d), iVar2.c().f4243d[0], this.D.f22061d);
                        }
                    }
                } else {
                    i11 = i20;
                    iArr2 = iArr3;
                    if (oVar5 instanceof u2.h) {
                        ((androidx.media3.exoplayer.dash.a) ((u2.h) oVar5).f32005e).b(iVar2);
                    }
                }
            }
            i20 = i11 + 1;
            iVarArr2 = iVarArr;
            iArr3 = iArr2;
            z10 = true;
            i10 = -1;
        }
        int[] iArr5 = iArr3;
        int i25 = 0;
        while (i25 < iVarArr.length) {
            if (oVarArr2[i25] == null && iVarArr[i25] != null) {
                a aVar4 = this.f4537s[iArr5[i25]];
                if (aVar4.f4546c == 1) {
                    iArr = iArr5;
                    int i26 = i(iArr, i25);
                    if (i26 == -1) {
                        oVarArr2[i25] = new t2.h();
                    } else {
                        u2.h hVar4 = (u2.h) oVarArr2[i26];
                        int i27 = aVar4.f4545b;
                        int i28 = 0;
                        while (true) {
                            p[] pVarArr = hVar4.f32013v;
                            if (i28 < pVarArr.length) {
                                if (hVar4.f32002b[i28] == i27) {
                                    boolean[] zArr5 = hVar4.f32004d;
                                    ac.g.i(!zArr5[i28]);
                                    zArr5[i28] = true;
                                    pVarArr[i28].x(j10, true);
                                    oVarArr2[i25] = new h.a(hVar4, pVarArr[i28], i28);
                                    break;
                                }
                                i28++;
                            } else {
                                throw new IllegalStateException();
                            }
                        }
                    }
                    i25++;
                    iArr5 = iArr;
                } else {
                    iArr = iArr5;
                }
            } else {
                iArr = iArr5;
            }
            i25++;
            iArr5 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (o oVar6 : oVarArr2) {
            if (oVar6 instanceof u2.h) {
                arrayList2.add((u2.h) oVar6);
            } else if (oVar6 instanceof k2.f) {
                arrayList3.add((k2.f) oVar6);
            }
        }
        u2.h<androidx.media3.exoplayer.dash.a>[] hVarArr = new u2.h[arrayList2.size()];
        this.A = hVarArr;
        arrayList2.toArray(hVarArr);
        k2.f[] fVarArr = new k2.f[arrayList3.size()];
        this.B = fVarArr;
        arrayList3.toArray(fVarArr);
        rg.b bVar = this.f4538t;
        u2.h<androidx.media3.exoplayer.dash.a>[] hVarArr2 = this.A;
        bVar.getClass();
        this.C = new t2.c(hVarArr2);
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
        this.f4534p.c();
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long n(long j10) {
        for (u2.h<androidx.media3.exoplayer.dash.a> hVar : this.A) {
            hVar.C(j10);
        }
        for (k2.f fVar : this.B) {
            fVar.a(j10);
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void q(h.a aVar, long j10) {
        this.f4543z = aVar;
        aVar.b(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final s r() {
        return this.f4536r;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
        for (u2.h<androidx.media3.exoplayer.dash.a> hVar : this.A) {
            hVar.u(j10, z10);
        }
    }
}
